package com.stangler.roei.web;

import com.stangler.roei.model.Incident;
import com.stangler.roei.repository.IncidentRepository;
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
        model.addAttribute("incident", new Incident());
        model.addAttribute("statuses", Incident.Status.values());
        model.addAttribute("categories", Incident.Category.values());
        return "admin/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("incident", find(id));
        model.addAttribute("statuses", Incident.Status.values());
        model.addAttribute("categories", Incident.Category.values());
        return "admin/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute Incident incident,
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("statuses", Incident.Status.values());
        model.addAttribute("categories", Incident.Category.values());
            return "admin/form";
        }
        repository.save(incident);
        return "redirect:/admin/incidents";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute Incident form,
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            form.setId(id);
            model.addAttribute("statuses", Incident.Status.values());
        model.addAttribute("categories", Incident.Category.values());
            return "admin/form";
        }
        Incident incident = find(id);
        incident.setCompanyName(form.getCompanyName());
        incident.setServiceName(form.getServiceName());
        incident.setAnnouncedOn(form.getAnnouncedOn());
        incident.setCategory(form.getCategory());
        incident.setStatus(form.getStatus());
        incident.setRecordCount(form.getRecordCount());
        incident.setLeakedDataTypes(form.getLeakedDataTypes());
        incident.setCauseType(form.getCauseType());
        incident.setActions(form.getActions());
        incident.setSourceUrl(form.getSourceUrl());
        incident.setUpdates(form.getUpdates());
        incident.setPublished(form.isPublished());
        repository.save(incident);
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
}
