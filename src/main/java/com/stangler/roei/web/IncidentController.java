package com.stangler.roei.web;

import com.stangler.roei.model.Incident;
import com.stangler.roei.repository.IncidentRepository;
import com.stangler.roei.service.IncidentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.text.Normalizer;
import java.util.List;

@Controller
public class IncidentController {

    private final IncidentRepository repository;
    private final IncidentService service;

    public IncidentController(IncidentRepository repository, IncidentService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping("/")
    public String index(@RequestParam(required = false) String q,
                        @RequestParam(required = false) Incident.Category category, Model model) {
        String normalizedQ = normalizeSearch(q);
        List<Incident> incidents = repository.search(
                normalizedQ.isBlank() ? null : normalizedQ,
                category);
        model.addAttribute("incidents", incidents);
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("category", category);
        model.addAttribute("emptyMessage", normalizedQ.isBlank() && category == null
                ? "まだ情報漏洩は登録されていません。"
                : "該当する情報は見つかりませんでした。");
        return "incidents/index";
    }

    @GetMapping("/incidents/{id}")
    public String show(@PathVariable Long id, Model model, HttpServletRequest request) {
        try {
            Incident incident = service.findPublished(id);
            model.addAttribute("incident", incident);
            model.addAttribute("actionLines", splitLines(incident.getActions()));
            model.addAttribute("updateLines", service.findUpdates(id));
            model.addAttribute("correctionLines", service.findCorrections(id));
            model.addAttribute("shareUrl", request.getRequestURL().toString());
            model.addAttribute("lastUpdatedDate", service.getLastUpdatedDate(id));
            return "incidents/show";
        } catch (jakarta.persistence.EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    private List<String> splitLines(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        return text.lines().map(String::trim).filter(s -> !s.isEmpty()).toList();
    }

    private String normalizeSearch(String q) {
        if (q == null) {
            return "";
        }
        String trimmed = q.trim();
        if (trimmed.length() > 50) {
            trimmed = trimmed.substring(0, 50);
        }
        String nfkc = Normalizer.normalize(trimmed, Normalizer.Form.NFKC);
        return nfkc.replace("%", "\\%");
    }
}
