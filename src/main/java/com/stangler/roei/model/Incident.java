package com.stangler.roei.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Incident {

    public enum Category {
        LEAK("情報漏洩"),
        ALERT("注意喚起");

        private final String label;

        Category(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    public enum Status {
        CONFIRMED("漏洩確認"),
        POSSIBLE("漏洩のおそれ"),
        INVESTIGATING("調査中");

        private final String label;

        Status(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(length = 100)
    private String companyName;

    @Column(length = 100)
    private String serviceName;

    @Column(length = 120)
    private String summary;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate announcedOn;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Category category = Category.LEAK;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(length = 500)
    private String targetPeople;

    @Column(length = 100)
    private String recordCount;

    @Column(length = 1000)
    private String leakedDataTypes;

    @Column(length = 500)
    private String notLeakedDataTypes;

    @Column(length = 255)
    private String causeType;

    @Column(length = 2000)
    private String actions;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SourceType sourceType = SourceType.OFFICIAL;

    @Column(length = 100)
    private String sourceName;

    @Column(length = 1000)
    private String sourceUrl;

    @Column(length = 4000)
    private String updates;

    private boolean published = false;

    private LocalDateTime firstPublishedAt;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public LocalDate getAnnouncedOn() { return announcedOn; }
    public void setAnnouncedOn(LocalDate announcedOn) { this.announcedOn = announcedOn; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getTargetPeople() { return targetPeople; }
    public void setTargetPeople(String targetPeople) { this.targetPeople = targetPeople; }

    public String getRecordCount() { return recordCount; }
    public void setRecordCount(String recordCount) { this.recordCount = recordCount; }

    public String getLeakedDataTypes() { return leakedDataTypes; }
    public void setLeakedDataTypes(String leakedDataTypes) { this.leakedDataTypes = leakedDataTypes; }

    public String getNotLeakedDataTypes() { return notLeakedDataTypes; }
    public void setNotLeakedDataTypes(String notLeakedDataTypes) { this.notLeakedDataTypes = notLeakedDataTypes; }

    public String getCauseType() { return causeType; }
    public void setCauseType(String causeType) { this.causeType = causeType; }

    public String getActions() { return actions; }
    public void setActions(String actions) { this.actions = actions; }

    public SourceType getSourceType() { return sourceType; }
    public void setSourceType(SourceType sourceType) { this.sourceType = sourceType; }

    public String getSourceName() { return sourceName; }
    public void setSourceName(String sourceName) { this.sourceName = sourceName; }

    public String getSourceUrl() { return sourceUrl; }
    public void setSourceUrl(String sourceUrl) { this.sourceUrl = sourceUrl; }

    public String getUpdates() { return updates; }
    public void setUpdates(String updates) { this.updates = updates; }

    public boolean isPublished() { return published; }
    public void setPublished(boolean published) { this.published = published; }

    public LocalDateTime getFirstPublishedAt() { return firstPublishedAt; }
    public void setFirstPublishedAt(LocalDateTime firstPublishedAt) { this.firstPublishedAt = firstPublishedAt; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
