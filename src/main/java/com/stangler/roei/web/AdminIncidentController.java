package com.stangler.roei.web;

import com.stangler.roei.model.Incident;
import com.stangler.roei.model.SourceType;
import com.stangler.roei.repository.IncidentRepository;
import com.stangler.roei.service.IncidentService;
import com.stangler.roei.web.form.CorrectionForm;
import com.stangler.roei.web.form.IncidentForm;
import com.stangler.roei.web.form.UpdateForm;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Controller
@RequestMapping("/admin/incidents")
public class AdminIncidentController {

    private final IncidentRepository repository;
    private final IncidentService service;

    public AdminIncidentController(IncidentRepository repository, IncidentService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("incidents",
            repository.findAll(Sort.by(Sort.Direction.DESC, "announcedOn")));
        return "admin/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("incidentForm", new IncidentForm());
        model.addAttribute("updateForm", new UpdateForm());
        model.addAttribute("correctionForm", new CorrectionForm());
        model.addAttribute("statuses", Incident.Status.values());
        model.addAttribute("categories", Incident.Category.values());
        model.addAttribute("sourceTypes", SourceType.values());
        return "admin/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Incident incident = find(id);
        model.addAttribute("incidentForm", toForm(incident));
        model.addAttribute("updateForm", new UpdateForm());
        model.addAttribute("correctionForm", new CorrectionForm());
        model.addAttribute("statuses", Incident.Status.values());
        model.addAttribute("categories", Incident.Category.values());
        model.addAttribute("sourceTypes", SourceType.values());
        model.addAttribute("updates", service.findUpdates(id));
        model.addAttribute("corrections", service.findCorrections(id));
        return "admin/form";
    }

    @GetMapping("/{id}/preview")
    public String preview(@PathVariable Long id, Model model) {
        Incident incident = find(id);
        List<String> publishErrors = service.validateForPublish(id);
        model.addAttribute("incident", incident);
        model.addAttribute("actionLines", splitLines(incident.getActions()));
        model.addAttribute("updateLines", service.findUpdates(id));
        model.addAttribute("correctionLines", service.findCorrections(id));
        model.addAttribute("previewMode", true);
        model.addAttribute("publishErrors", publishErrors);
        model.addAttribute("shareUrl", "http://localhost:8080/admin/incidents/" + id + "/preview");
        model.addAttribute("lastUpdatedDate", service.getLastUpdatedDate(id));
        return "incidents/show";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("incidentForm") IncidentForm form,
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            addFormAttributes(model);
            return "admin/form";
        }
        repository.save(fromForm(form, new Incident()));
        return "redirect:/admin/incidents";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("incidentForm") IncidentForm form,
                         BindingResult result,
                         @RequestParam(required = false) String correctionContent,
                         @RequestParam(required = false) String correctionFieldName,
                         @RequestParam(required = false) Boolean typoOnly,
                         Model model) {
        Incident incident = find(id);
        boolean wasPublished = incident.getFirstPublishedAt() != null;

        if (result.hasErrors()) {
            model.addAttribute("correctionFieldName", correctionFieldName);
            model.addAttribute("correctionContent", correctionContent);
            model.addAttribute("typoOnly", Boolean.TRUE.equals(typoOnly));
            addEditAttributes(model, id);
            return "admin/form";
        }

        if (wasPublished) {
            boolean hasField = correctionFieldName != null && !correctionFieldName.isBlank();
            boolean hasContent = correctionContent != null && !correctionContent.isBlank();
            boolean isTypoOnly = Boolean.TRUE.equals(typoOnly);

            if (isTypoOnly) {
                if (hasField || hasContent) {
                    model.addAttribute("correctionError", "「誤字の修正だけ」を選ぶ場合は、訂正項目と訂正内容は空にしてください");
                    model.addAttribute("correctionFieldName", correctionFieldName);
                    model.addAttribute("correctionContent", correctionContent);
                    model.addAttribute("typoOnly", true);
                    addEditAttributes(model, id);
                    return "admin/form";
                }
            } else if (!(hasField && hasContent)) {
                model.addAttribute("correctionError", "公開済みの記事を編集する場合、訂正項目と訂正内容の両方を入力するか、「誤字の修正だけ」を選んでください");
                model.addAttribute("correctionFieldName", correctionFieldName);
                model.addAttribute("correctionContent", correctionContent);
                model.addAttribute("typoOnly", false);
                addEditAttributes(model, id);
                return "admin/form";
            }
        }

        fromForm(form, incident);
        service.updateWithCorrection(id, incident, correctionContent, correctionFieldName);
        return "redirect:/admin/incidents";
    }

    @PostMapping("/{id}/publish")
    public String publish(@PathVariable Long id, Model model) {
        try {
            service.publish(id);
        } catch (IllegalStateException e) {
            model.addAttribute("error", e.getMessage());
            return preview(id, model);
        }
        return "redirect:/admin/incidents";
    }

    @PostMapping("/{id}/unpublish")
    public String unpublish(@PathVariable Long id) {
        service.unpublish(id);
        return "redirect:/admin/incidents";
    }

    @PostMapping("/{id}/updates")
    public String addUpdate(@PathVariable Long id,
                            @Valid @ModelAttribute("updateForm") UpdateForm form,
                            BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("incidentForm", toForm(find(id)));
            addEditAttributes(model, id);
            return "admin/form";
        }
        service.addUpdateWithStatus(id, form);
        return "redirect:/admin/incidents/" + id + "/edit";
    }

    @PostMapping("/{id}/corrections")
    public String addCorrection(@PathVariable Long id,
                                @Valid @ModelAttribute("correctionForm") CorrectionForm form,
                                BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("incidentForm", toForm(find(id)));
            addEditAttributes(model, id);
            return "admin/form";
        }
        service.addCorrection(id, form.getCorrectedOn(), form.getFieldName().trim(), form.getContent().trim());
        return "redirect:/admin/incidents/" + id + "/edit";
    }

    @GetMapping("/{id}/delete")
    public String deleteConfirm(@PathVariable Long id, Model model) {
        Incident incident = find(id);
        if (!service.canDelete(id)) {
            return "redirect:/admin/incidents/" + id + "/edit";
        }
        model.addAttribute("incident", incident);
        return "admin/delete";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/incidents";
    }

    private Incident find(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private void addFormAttributes(Model model) {
        model.addAttribute("statuses", Incident.Status.values());
        model.addAttribute("categories", Incident.Category.values());
        model.addAttribute("sourceTypes", SourceType.values());
        model.addAttribute("updateForm", new UpdateForm());
        model.addAttribute("correctionForm", new CorrectionForm());
    }

    private void addEditAttributes(Model model, Long id) {
        model.addAttribute("statuses", Incident.Status.values());
        model.addAttribute("categories", Incident.Category.values());
        model.addAttribute("sourceTypes", SourceType.values());
        model.addAttribute("updates", service.findUpdates(id));
        model.addAttribute("corrections", service.findCorrections(id));
        model.addAttribute("updateForm", new UpdateForm());
        model.addAttribute("correctionForm", new CorrectionForm());
    }

    private IncidentForm toForm(Incident i) {
        IncidentForm f = new IncidentForm();
        f.setId(i.getId());
        f.setCompanyName(i.getCompanyName());
        f.setServiceName(i.getServiceName());
        f.setSummary(i.getSummary());
        f.setAnnouncedOn(i.getAnnouncedOn());
        f.setCategory(i.getCategory());
        f.setStatus(i.getStatus());
        f.setTargetPeople(i.getTargetPeople());
        f.setRecordCount(i.getRecordCount());
        f.setLeakedDataTypes(i.getLeakedDataTypes());
        f.setNotLeakedDataTypes(i.getNotLeakedDataTypes());
        f.setCauseType(i.getCauseType());
        f.setActions(i.getActions());
        f.setSourceType(i.getSourceType());
        f.setSourceName(i.getSourceName());
        f.setSourceUrl(i.getSourceUrl());
        return f;
    }

    private Incident fromForm(IncidentForm f, Incident i) {
        i.setCompanyName(trim(f.getCompanyName()));
        i.setServiceName(trim(f.getServiceName()));
        i.setSummary(trim(f.getSummary()));
        i.setAnnouncedOn(f.getAnnouncedOn());
        i.setCategory(f.getCategory());
        i.setStatus(f.getStatus());
        i.setTargetPeople(trim(f.getTargetPeople()));
        i.setRecordCount(trim(f.getRecordCount()));
        i.setLeakedDataTypes(trim(f.getLeakedDataTypes()));
        i.setNotLeakedDataTypes(trim(f.getNotLeakedDataTypes()));
        i.setCauseType(trim(f.getCauseType()));
        i.setActions(trim(f.getActions()));
        i.setSourceType(f.getSourceType());
        i.setSourceName(trim(f.getSourceName()));
        i.setSourceUrl(trim(f.getSourceUrl()));
        return i;
    }

    private String trim(String s) {
        return s == null ? null : s.trim();
    }

    private java.util.List<String> splitLines(String text) {
        if (text == null || text.isBlank()) {
            return java.util.List.of();
        }
        return text.lines().map(String::trim).filter(s -> !s.isEmpty()).toList();
    }
}
