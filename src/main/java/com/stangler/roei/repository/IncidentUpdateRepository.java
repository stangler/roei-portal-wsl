package com.stangler.roei.repository;

import com.stangler.roei.model.IncidentUpdate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentUpdateRepository extends JpaRepository<IncidentUpdate, Long> {
    List<IncidentUpdate> findByIncidentIdOrderByHappenedOnAsc(Long incidentId);
}
