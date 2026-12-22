package com.stangler.roei.web.form;

import com.stangler.roei.model.Incident;
import com.stangler.roei.model.SourceType;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.net.URI;
import java.time.LocalDate;

public class UpdateForm {
    @NotNull
    private LocalDate happenedOn;

    @NotBlank
    @Size(max = 500)
    private String content;

    @NotNull
    private SourceType sourceType = SourceType.OFFICIAL;

    @NotBlank(message = "根拠URLは必須です")
    @Size(max = 1000)
    @Pattern(regexp = "^https?://.+$", message = "URLはhttp://またはhttps://で始まる必要があります")
    private String sourceUrl;

    private Incident.Status newStatus;

    public LocalDate getHappenedOn() { return happenedOn; }
    public void setHappenedOn(LocalDate happenedOn) { this.happenedOn = happenedOn; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public SourceType getSourceType() { return sourceType; }
    public void setSourceType(SourceType sourceType) { this.sourceType = sourceType; }

    public String getSourceUrl() { return sourceUrl; }
    public void setSourceUrl(String sourceUrl) { this.sourceUrl = sourceUrl; }

    public Incident.Status getNewStatus() { return newStatus; }
    public void setNewStatus(Incident.Status newStatus) { this.newStatus = newStatus; }

    @AssertTrue(message = "続報日は未来の日付にできません")
    public boolean isHappenedOnValid() {
        return happenedOn == null || !happenedOn.isAfter(LocalDate.now());
    }

    @AssertTrue(message = "URLにホスト名がありません")
    public boolean isSourceUrlHasHost() {
        if (sourceUrl == null || sourceUrl.isBlank()) {
            return true;
        }
        try {
            URI uri = URI.create(sourceUrl.trim());
            String host = uri.getHost();
            return host != null && !host.isEmpty();
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
