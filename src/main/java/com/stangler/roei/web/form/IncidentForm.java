package com.stangler.roei.web.form;

import com.stangler.roei.model.Incident;
import com.stangler.roei.model.SourceType;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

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

    @NotBlank
    @Size(max = 1000)
    @Pattern(regexp = "^https?://.+", message = "URLはhttp://またはhttps://で始まる必要があります")
    private String sourceUrl;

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

    @AssertTrue(message = "公表日は未来の日付にできません")
    public boolean isAnnouncedOnValid() {
        return announcedOn == null || !announcedOn.isAfter(LocalDate.now());
    }

    @AssertTrue(message = "情報漏洩の場合、状態を選択してください")
    public boolean isStatusValid() {
        if (category == Incident.Category.LEAK) {
            return status != null;
        }
        return true;
    }

    @AssertTrue(message = "情報漏洩の場合、漏れた情報の種類を入力してください")
    public boolean isLeakedDataTypesValid() {
        if (category == Incident.Category.LEAK) {
            return leakedDataTypes != null && !leakedDataTypes.isBlank();
        }
        return true;
    }

    @AssertTrue(message = "注意喚起の場合、状態は空にしてください")
    public boolean isAlertStatusEmpty() {
        if (category == Incident.Category.ALERT) {
            return status == null;
        }
        return true;
    }

    @AssertTrue(message = "出典が報道の場合、出典名を入力してください")
    public boolean isSourceNameValid() {
        if (sourceType == SourceType.REPORT) {
            return sourceName != null && !sourceName.isBlank();
        }
        return true;
    }

    @AssertTrue(message = "ひとことでは2行まで、120字までです")
    public boolean isSummaryValid() {
        if (summary == null) return true;
        List<String> lines = summary.lines().toList();
        if (lines.size() > 2) return false;
        for (String line : lines) {
            if (line.length() > 120) return false;
        }
        return true;
    }

    @AssertTrue(message = "今やることは空行を除き1〜3行、1行200字までです")
    public boolean isActionsValid() {
        if (actions == null) return true;
        List<String> lines = actions.lines()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
        if (lines.isEmpty() || lines.size() > 3) return false;
        for (String line : lines) {
            if (line.length() > 200) return false;
        }
        return true;
    }

    @AssertTrue(message = "URLにホスト名がありません")
    public boolean isSourceUrlHasHost() {
        if (sourceUrl == null || sourceUrl.isBlank()) return true;
        try {
            java.net.URL url = new java.net.URL(sourceUrl.trim());
            String host = url.getHost();
            return host != null && !host.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }
}
