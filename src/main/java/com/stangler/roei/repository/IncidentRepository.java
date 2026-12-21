package com.stangler.roei.repository;

import com.stangler.roei.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

    List<Incident> findByPublishedTrueOrderByAnnouncedOnDesc();

    List<Incident> findByPublishedTrueAndCategoryOrderByAnnouncedOnDesc(Incident.Category category);

    List<Incident> findByPublishedTrueAndCompanyNameContainingIgnoreCaseOrderByAnnouncedOnDesc(String keyword);
}
