package com.stangler.roei.web;

import com.stangler.roei.model.Incident;
import com.stangler.roei.repository.IncidentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class IncidentControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private IncidentRepository repository;

    @Test
    void indexPage() throws Exception {
        mvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(view().name("incidents/index"));
    }

    @Test
    void searchPage() throws Exception {
        mvc.perform(get("/").param("q", "test"))
            .andExpect(status().isOk())
            .andExpect(view().name("incidents/index"));
    }

    @Test
    void unpublishedIncidentNotFound() throws Exception {
        Incident i = new Incident();
        i.setCompanyName("Test Corp");
        i.setSummary("test");
        i.setAnnouncedOn(java.time.LocalDate.now());
        i.setTargetPeople("test users");
        i.setActions("do nothing");
        i.setSourceUrl("https://example.com");
        i.setStatus(Incident.Status.CONFIRMED);
        i.setPublished(false);
        repository.save(i);

        mvc.perform(get("/incidents/" + i.getId()))
            .andExpect(status().isNotFound());
    }

    @Test
    void publishedIncidentVisible() throws Exception {
        Incident i = new Incident();
        i.setCompanyName("Test Corp");
        i.setSummary("test");
        i.setAnnouncedOn(java.time.LocalDate.now());
        i.setTargetPeople("test users");
        i.setActions("do nothing");
        i.setSourceUrl("https://example.com");
        i.setStatus(Incident.Status.CONFIRMED);
        i.setPublished(true);
        repository.save(i);

        mvc.perform(get("/incidents/" + i.getId()))
            .andExpect(status().isOk())
            .andExpect(view().name("incidents/show"));
    }
}
