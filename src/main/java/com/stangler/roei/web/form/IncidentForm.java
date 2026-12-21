package com.stangler.roei.web.form;

import com.stangler.roei.model.Incident;
import com.stangler.roei.model.SourceType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class IncidentForm {
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String companyName;

    @Size(max = 100)
    private String serviceName;

    @NotBlank
    @Size(max = 120)
    private String summary;

    @NotNull
    private LocalDate announcedOn;

    @NotNull
    private Incident.Category category;

    private Incident.Status status;

    @NotBlank
    @Size(max = 500)
    private String targetPeople;

    @Size(max = 100)
    private String recordCount;

    @Size(max = 1000)
    private String leakedDataTypes;

    @Size(max = 500)
    private String notLeakedDataTypes;

    @Size(max = 255)
    private String causeType;

    @NotBlank
    @Size(max = 2000)
    private String actions;

    @NotNull
    private SourceType sourceType = SourceType.OFFICIAL;

    @Size(max = 100)
    private String sourceName;

    @Size(max = 1000)
    @Pattern(regexp = "^(|https?://.+)$", message = "URLはhttp://またはhttps://で始まる必要があります")
    private String sourceUrl;

    @Size(max = 4000)
    private String updates;

    private boolean published;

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

    public Incident.Category getCategory() { return category; }
    public void setCategory(Incident.Category category) { this.category = category; }

    public Incident.Status getStatus() { return status; }
    public void setStatus(Incident.Status status) { this.status = status; }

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
}
