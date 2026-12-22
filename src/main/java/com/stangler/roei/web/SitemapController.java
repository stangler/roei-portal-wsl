package com.stangler.roei.web;

import com.stangler.roei.model.Incident;
import com.stangler.roei.repository.IncidentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class SitemapController {

    private final IncidentRepository repository;
    private final String baseUrl;

    public SitemapController(
            IncidentRepository repository,
            @Value("${roei.site.base-url:https://example.com}") String baseUrl) {
        this.repository = repository;
        this.baseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
    }

    @GetMapping(value = "/sitemap.xml", produces = MediaType.APPLICATION_XML_VALUE)
    @ResponseBody
    public String sitemap() {
        List<Incident> incidents = repository.findByPublishedTrueOrderByAnnouncedOnDesc();
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">\n");
        appendUrl(sb, "/", null);
        appendUrl(sb, "/policy", null);
        appendUrl(sb, "/contact", null);
        appendUrl(sb, "/privacy", null);
        DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE;
        for (Incident i : incidents) {
            String lastmod = i.getUpdatedAt() != null ? fmt.format(i.getUpdatedAt().toLocalDate()) : null;
            appendUrl(sb, "/incidents/" + i.getId(), lastmod);
        }
        sb.append("</urlset>");
        return sb.toString();
    }

    @GetMapping(value = "/robots.txt", produces = MediaType.TEXT_PLAIN_VALUE)
    @ResponseBody
    public String robots() {
        return "User-agent: *\nDisallow: /admin/\nDisallow: /login\nSitemap: " + baseUrl + "/sitemap.xml\n";
    }

    private void appendUrl(StringBuilder sb, String path, String lastmod) {
        sb.append("  <url><loc>").append(baseUrl).append(path).append("</loc>");
        if (lastmod != null && !lastmod.isBlank()) {
            sb.append("<lastmod>").append(lastmod).append("</lastmod>");
        }
        sb.append("</url>\n");
    }
}
