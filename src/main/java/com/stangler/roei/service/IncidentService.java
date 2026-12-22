package com.stangler.roei.service;

import com.stangler.roei.model.Incident;
import com.stangler.roei.model.IncidentCorrection;
import com.stangler.roei.model.IncidentUpdate;
import com.stangler.roei.repository.IncidentCorrectionRepository;
import com.stangler.roei.repository.IncidentRepository;
import com.stangler.roei.repository.IncidentUpdateRepository;
import com.stangler.roei.web.form.UpdateForm;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final IncidentUpdateRepository updateRepository;
    private final IncidentCorrectionRepository correctionRepository;

    public IncidentService(IncidentRepository incidentRepository,
                         IncidentUpdateRepository updateRepository,
                         IncidentCorrectionRepository correctionRepository) {
        this.incidentRepository = incidentRepository;
        this.updateRepository = updateRepository;
        this.correctionRepository = correctionRepository;
    }

    @Transactional(readOnly = true)
    public Incident findPublished(Long id) {
        return incidentRepository.findById(id)
                .filter(Incident::isPublished)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<IncidentUpdate> findUpdates(Long incidentId) {
        return updateRepository.findByIncidentIdOrderByHappenedOnAsc(incidentId);
    }

    @Transactional(readOnly = true)
    public List<IncidentCorrection> findCorrections(Long incidentId) {
        return correctionRepository.findByIncidentIdOrderByCorrectedOnAsc(incidentId);
    }

    @Transactional(readOnly = true)
    public LocalDate getLastUpdatedDate(Long incidentId) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + incidentId));
        LocalDate latest = null;

        if (incident.getFirstPublishedAt() != null) {
            latest = incident.getFirstPublishedAt().toLocalDate();
        }

        List<IncidentUpdate> updates = updateRepository.findByIncidentIdOrderByHappenedOnAsc(incidentId);
        for (IncidentUpdate u : updates) {
            if (latest == null || u.getHappenedOn().isAfter(latest)) {
                latest = u.getHappenedOn();
            }
        }

        List<IncidentCorrection> corrections = correctionRepository.findByIncidentIdOrderByCorrectedOnAsc(incidentId);
        for (IncidentCorrection c : corrections) {
            if (latest == null || c.getCorrectedOn().isAfter(latest)) {
                latest = c.getCorrectedOn();
            }
        }

        return latest != null ? latest : LocalDate.now();
    }

    @Transactional(readOnly = true)
    public List<String> validateForPublish(Long id) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + id));
        List<String> errors = new ArrayList<>();
        if (incident.getCategory() == Incident.Category.LEAK) {
            if (incident.getStatus() == null) {
                errors.add("情報漏洩の場合、状態を選択してください");
            }
            if (incident.getLeakedDataTypes() == null || incident.getLeakedDataTypes().isBlank()) {
                errors.add("情報漏洩の場合、漏れた情報の種類を入力してください");
            }
        }
        if (incident.getSummary() == null || incident.getSummary().isBlank()) {
            errors.add("ひとことでを入力してください");
        }
        if (incident.getTargetPeople() == null || incident.getTargetPeople().isBlank()) {
            errors.add("対象になる人を入力してください");
        }
        if (incident.getActions() == null || incident.getActions().isBlank()) {
            errors.add("今やることを入力してください");
        }
        if (incident.getSourceUrl() == null || incident.getSourceUrl().isBlank()) {
            errors.add("出典URLを入力してください");
        }
        return errors;
    }

    @Transactional
    public void publish(Long id) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + id));
        List<String> errors = validateForPublish(id);
        if (!errors.isEmpty()) {
            throw new IllegalStateException(String.join("、", errors));
        }
        if (incident.getFirstPublishedAt() == null) {
            incident.setFirstPublishedAt(LocalDateTime.now());
        }
        incident.setPublished(true);
        incidentRepository.save(incident);
    }

    @Transactional
    public void unpublish(Long id) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + id));
        incident.setPublished(false);
        incidentRepository.save(incident);
    }

    @Transactional
    public void addUpdateWithStatus(Long incidentId, UpdateForm form) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + incidentId));

        IncidentUpdate update = new IncidentUpdate();
        update.setIncident(incident);
        update.setHappenedOn(form.getHappenedOn());
        update.setContent(form.getContent().trim());
        update.setSourceType(form.getSourceType());
        if (form.getSourceUrl() != null) {
            update.setSourceUrl(form.getSourceUrl().trim());
        }
        updateRepository.save(update);

        if (form.getNewStatus() != null) {
            incident.setStatus(form.getNewStatus());
        }
    }

    @Transactional
    public void addCorrection(Long incidentId, LocalDate correctedOn, String fieldName, String content) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + incidentId));
        IncidentCorrection correction = new IncidentCorrection();
        correction.setIncident(incident);
        correction.setCorrectedOn(correctedOn);
        correction.setFieldName(fieldName);
        correction.setContent(content);
        correctionRepository.save(correction);
    }

    @Transactional
    public void updateWithCorrection(Long id, Incident updatedIncident, String correctionContent, String correctionFieldName) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + id));

        incident.setCompanyName(updatedIncident.getCompanyName());
        incident.setServiceName(updatedIncident.getServiceName());
        incident.setSummary(updatedIncident.getSummary());
        incident.setAnnouncedOn(updatedIncident.getAnnouncedOn());
        incident.setCategory(updatedIncident.getCategory());
        incident.setStatus(updatedIncident.getStatus());
        incident.setTargetPeople(updatedIncident.getTargetPeople());
        incident.setRecordCount(updatedIncident.getRecordCount());
        incident.setLeakedDataTypes(updatedIncident.getLeakedDataTypes());
        incident.setNotLeakedDataTypes(updatedIncident.getNotLeakedDataTypes());
        incident.setCauseType(updatedIncident.getCauseType());
        incident.setActions(updatedIncident.getActions());
        incident.setSourceType(updatedIncident.getSourceType());
        incident.setSourceName(updatedIncident.getSourceName());
        incident.setSourceUrl(updatedIncident.getSourceUrl());

        boolean hasContent = correctionContent != null && !correctionContent.isBlank();
        boolean hasField = correctionFieldName != null && !correctionFieldName.isBlank();
        if (hasContent != hasField) {
            throw new IllegalArgumentException("訂正項目と訂正内容は両方入力してください");
        }
        if (hasContent && hasField) {
            IncidentCorrection correction = new IncidentCorrection();
            correction.setIncident(incident);
            correction.setCorrectedOn(LocalDate.now());
            correction.setFieldName(correctionFieldName.trim());
            correction.setContent(correctionContent.trim());
            correctionRepository.save(correction);
        }

        incidentRepository.save(incident);
    }

    @Transactional(readOnly = true)
    public boolean canDelete(Long id) {
        return incidentRepository.findById(id)
                .map(i -> i.getFirstPublishedAt() == null)
                .orElse(false);
    }

    @Transactional
    public void delete(Long id) {
        if (!canDelete(id)) {
            throw new IllegalStateException("公開済みの記事は削除できません");
        }
        incidentRepository.deleteById(id);
    }
}
