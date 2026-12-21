package com.stangler.roei.repository;

import com.stangler.roei.model.IncidentCorrection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentCorrectionRepository extends JpaRepository<IncidentCorrection, Long> {
    List<IncidentCorrection> findByIncidentIdOrderByCorrectedOnAsc(Long incidentId);
}
