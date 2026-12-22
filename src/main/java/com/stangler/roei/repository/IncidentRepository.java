package com.stangler.roei.repository;

import com.stangler.roei.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

    List<Incident> findByPublishedTrueOrderByAnnouncedOnDesc();

    List<Incident> findByPublishedTrueAndCategoryOrderByAnnouncedOnDesc(Incident.Category category);

    @Query("""
        SELECT i FROM Incident i
        WHERE i.published = true
          AND (:category IS NULL OR i.category = :category)
          AND (:q IS NULL OR LOWER(i.companyName) LIKE LOWER(CONCAT('%', :q, '%'))
               OR LOWER(COALESCE(i.serviceName, '')) LIKE LOWER(CONCAT('%', :q, '%')))
        ORDER BY i.announcedOn DESC, i.id DESC
        """)
    List<Incident> search(@Param("q") String q, @Param("category") Incident.Category category);
}
