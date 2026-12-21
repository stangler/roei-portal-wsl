package com.stangler.roei.web.form;

import com.stangler.roei.model.Incident;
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

    @NotNull
    private LocalDate announcedOn;

    @NotNull
    private Incident.Category category;

    private Incident.Status status;

    @Size(max = 100)
    private String recordCount;

    @Size(max = 1000)
    private String leakedDataTypes;

    @Size(max = 255)
    private String causeType;

    @Size(max = 2000)
    private String actions;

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

    public LocalDate getAnnouncedOn() { return announcedOn; }
    public void setAnnouncedOn(LocalDate announcedOn) { this.announcedOn = announcedOn; }

    public Incident.Category getCategory() { return category; }
    public void setCategory(Incident.Category category) { this.category = category; }

    public Incident.Status getStatus() { return status; }
    public void setStatus(Incident.Status status) { this.status = status; }

    public String getRecordCount() { return recordCount; }
    public void setRecordCount(String recordCount) { this.recordCount = recordCount; }

    public String getLeakedDataTypes() { return leakedDataTypes; }
    public void setLeakedDataTypes(String leakedDataTypes) { this.leakedDataTypes = leakedDataTypes; }

    public String getCauseType() { return causeType; }
    public void setCauseType(String causeType) { this.causeType = causeType; }

    public String getActions() { return actions; }
    public void setActions(String actions) { this.actions = actions; }

    public String getSourceUrl() { return sourceUrl; }
    public void setSourceUrl(String sourceUrl) { this.sourceUrl = sourceUrl; }

    public String getUpdates() { return updates; }
    public void setUpdates(String updates) { this.updates = updates; }

    public boolean isPublished() { return published; }
    public void setPublished(boolean published) { this.published = published; }
}
