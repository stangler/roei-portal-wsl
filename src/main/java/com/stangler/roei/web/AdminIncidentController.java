package com.stangler.roei.web;

import com.stangler.roei.model.Incident;
import com.stangler.roei.repository.IncidentRepository;
import com.stangler.roei.web.form.IncidentForm;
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
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/admin/incidents")
public class AdminIncidentController {

    private final IncidentRepository repository;

    public AdminIncidentController(IncidentRepository repository) {
        this.repository = repository;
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
        model.addAttribute("statuses", Incident.Status.values());
        model.addAttribute("categories", Incident.Category.values());
        return "admin/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Incident incident = find(id);
        model.addAttribute("incidentForm", toForm(incident));
        model.addAttribute("statuses", Incident.Status.values());
        model.addAttribute("categories", Incident.Category.values());
        return "admin/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("incidentForm") IncidentForm form,
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("statuses", Incident.Status.values());
            model.addAttribute("categories", Incident.Category.values());
            return "admin/form";
        }
        repository.save(fromForm(form, new Incident()));
        return "redirect:/admin/incidents";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("incidentForm") IncidentForm form,
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("statuses", Incident.Status.values());
            model.addAttribute("categories", Incident.Category.values());
            return "admin/form";
        }
        repository.save(fromForm(form, find(id)));
        return "redirect:/admin/incidents";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.delete(find(id));
        return "redirect:/admin/incidents";
    }

    private Incident find(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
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
        f.setUpdates(i.getUpdates());
        f.setPublished(i.isPublished());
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
        i.setUpdates(trim(f.getUpdates()));
        i.setPublished(f.isPublished());
        return i;
    }

    private String trim(String s) {
        return s == null ? null : s.trim();
    }
}
