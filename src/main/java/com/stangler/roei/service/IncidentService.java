package com.stangler.roei.service;

import com.stangler.roei.model.Incident;
import com.stangler.roei.model.IncidentCorrection;
import com.stangler.roei.model.IncidentUpdate;
import com.stangler.roei.repository.IncidentCorrectionRepository;
import com.stangler.roei.repository.IncidentRepository;
import com.stangler.roei.repository.IncidentUpdateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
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

    @Transactional
    public void publish(Long id) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + id));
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
    public void addUpdate(Long incidentId, IncidentUpdate update) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + incidentId));
        update.setIncident(incident);
        updateRepository.save(update);
    }

    @Transactional
    public void addCorrection(Long incidentId, IncidentCorrection correction) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Not found: " + incidentId));
        correction.setIncident(incident);
        correctionRepository.save(correction);
    }

    @Transactional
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
