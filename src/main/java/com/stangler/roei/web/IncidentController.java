package com.stangler.roei.web;

import com.stangler.roei.model.Incident;
import com.stangler.roei.repository.IncidentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Controller
public class IncidentController {

    private final IncidentRepository repository;

    public IncidentController(IncidentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String index(@RequestParam(required = false) String q,
                        @RequestParam(required = false) Incident.Category category, Model model) {
        List<Incident> incidents;
        if (q != null && !q.isBlank()) {
            incidents = repository.findByPublishedTrueAndCompanyNameContainingIgnoreCaseOrderByAnnouncedOnDesc(q.trim());
        } else if (category != null) {
            incidents = repository.findByPublishedTrueAndCategoryOrderByAnnouncedOnDesc(category);
        } else {
            incidents = repository.findByPublishedTrueOrderByAnnouncedOnDesc();
        }
        model.addAttribute("incidents", incidents);
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("category", category);
        return "incidents/index";
    }

    @GetMapping("/incidents/{id}")
    public String show(@PathVariable Long id, Model model) {
        Incident incident = repository.findById(id)
                .filter(Incident::isPublished)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("incident", incident);
        model.addAttribute("actionLines", splitLines(incident.getActions()));
        model.addAttribute("updateLines", splitLines(incident.getUpdates()));
        return "incidents/show";
    }

    private List<String> splitLines(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        return text.lines().map(String::trim).filter(s -> !s.isEmpty()).toList();
    }
}
