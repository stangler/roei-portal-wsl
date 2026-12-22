package com.stangler.roei.web;

import com.stangler.roei.model.Incident;
import com.stangler.roei.repository.IncidentRepository;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class SitemapController {

    private final IncidentRepository repository;

    public SitemapController(IncidentRepository repository) {
        this.repository = repository;
    }

    @GetMapping(value = "/sitemap.xml", produces = MediaType.APPLICATION_XML_VALUE)
    @ResponseBody
    public String sitemap() {
        List<Incident> incidents = repository.findByPublishedTrueOrderByAnnouncedOnDesc();
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\\n");
        sb.append("<urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">\\n");
        sb.append("  <url><loc>/</loc></url>\\n");
        sb.append("  <url><loc>/policy</loc></url>\\n");
        sb.append("  <url><loc>/contact</loc></url>\\n");
        sb.append("  <url><loc>/privacy</loc></url>\\n");
        DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE;
        for (Incident i : incidents) {
            sb.append("  <url><loc>/incidents/").append(i.getId()).append("</loc>");
            sb.append("<lastmod>").append(i.getUpdatedAt() != null ? fmt.format(i.getUpdatedAt().toLocalDate()) : "").append("</lastmod>");
            sb.append("</url>\\n");
        }
        sb.append("</urlset>");
        return sb.toString();
    }

    @GetMapping(value = "/robots.txt", produces = MediaType.TEXT_PLAIN_VALUE)
    @ResponseBody
    public String robots() {
        return "User-agent: *\\nDisallow: /admin/\\nDisallow: /login\\nSitemap: /sitemap.xml\\n";
    }
}
