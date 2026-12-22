package com.stangler.roei.web;

import com.stangler.roei.model.Incident;
import com.stangler.roei.model.IncidentCorrection;
import com.stangler.roei.repository.IncidentCorrectionRepository;
import com.stangler.roei.repository.IncidentRepository;
import com.stangler.roei.service.IncidentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class IncidentWorkflowTest {

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private IncidentCorrectionRepository correctionRepository;

    @Autowired
    private IncidentService incidentService;

    @Test
    void publishedIncidentCannotBeDeleted() {
        Incident incident = createIncident("Published Corp", Incident.Category.LEAK, Incident.Status.CONFIRMED);
        incident.setPublished(true);
        incident.setFirstPublishedAt(LocalDateTime.now());
        Long id = incidentRepository.save(incident).getId();

        assertFalse(incidentService.canDelete(id));
        assertThrows(IllegalStateException.class, () -> incidentService.delete(id));
    }

    @Test
    void updateWithCorrectionSavesCorrectionRecord() {
        Incident incident = createIncident("Alert Corp", Incident.Category.ALERT, null);
        incident.setPublished(true);
        incident.setFirstPublishedAt(LocalDateTime.now());
        incident = incidentRepository.save(incident);

        Incident updated = createIncident("Alert Corp", Incident.Category.ALERT, null);
        updated.setSummary("更新後の概要");

        incidentService.updateWithCorrection(incident.getId(), updated, "概要を追記", "ひとことで");

        List<IncidentCorrection> corrections = correctionRepository.findByIncidentIdOrderByCorrectedOnAsc(incident.getId());
        assertEquals(1, corrections.size());
        assertEquals("ひとことで", corrections.get(0).getFieldName());
        assertEquals("概要を追記", corrections.get(0).getContent());
    }

    @Test
    void updateWithOnlyCorrectionContentThrowsAndDoesNotSave() {
        Incident incident = createIncident("Alert Corp", Incident.Category.ALERT, null);
        incident.setPublished(true);
        incident.setFirstPublishedAt(LocalDateTime.now());
        incident = incidentRepository.save(incident);
        Long id = incident.getId();

        Incident updated = createIncident("Alert Corp", Incident.Category.ALERT, null);
        updated.setSummary("更新後の概要");

        assertThrows(IllegalArgumentException.class,
            () -> incidentService.updateWithCorrection(id, updated, "概要を追記", ""));

        List<IncidentCorrection> corrections = correctionRepository.findByIncidentIdOrderByCorrectedOnAsc(id);
        assertTrue(corrections.isEmpty());
    }

    @Test
    void prodPropertiesContainRequiredKeys() throws Exception {
        ClassPathResource resource = new ClassPathResource("application-prod.properties");
        String content = resource.getContentAsString(StandardCharsets.UTF_8);
        assertTrue(content.contains("roei.admin.username=${ADMIN_USERNAME}"));
        assertTrue(content.contains("roei.admin.password=${ADMIN_PASSWORD}"));
        assertTrue(content.contains("spring.flyway.enabled=true"));
    }

    private Incident createIncident(String companyName, Incident.Category category, Incident.Status status) {
        Incident incident = new Incident();
        incident.setCompanyName(companyName);
        incident.setSummary("テスト概要");
        incident.setAnnouncedOn(LocalDate.now());
        incident.setCategory(category);
        incident.setStatus(status);
        incident.setTargetPeople("対象者");
        incident.setActions("パスワードを変更する");
        incident.setSourceType(com.stangler.roei.model.SourceType.OFFICIAL);
        incident.setSourceUrl("https://example.com/notice");
        return incident;
    }
}
