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

/**
 * 情報漏洩事故1件。
 * 根拠は企業の公式発表のみ。「漏洩確認」と「漏洩のおそれ」を混ぜない。
 */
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

    /** 企業名 */
    @NotBlank
    private String companyName;

    /** サービス名（任意） */
    private String serviceName;

    /** 公表日 */
    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate announcedOn;

    /** 分類 */
    @NotNull
    @Enumerated(EnumType.STRING)
    private Category category = Category.LEAK;

    /** 状態 */
    @NotNull
    @Enumerated(EnumType.STRING)
    private Status status;

    /** 件数（表示用文字列。例: 約1,043万件） */
    private String recordCount;

    /** 漏れた情報の種類（カンマ区切り。例: メールアドレス,氏名） */
    @Column(length = 1000)
    private String leakedDataTypes;

    /** 原因の種類（例: 不正アクセス、委託先への不正アクセス） */
    private String causeType;

    /** 今やること（1行に1つ、最大3つ） */
    @Column(length = 2000)
    private String actions;

    /** 公式発表URL */
    @Column(length = 1000)
    private String sourceUrl;

    /** 続報履歴（1行に「日付 内容 URL」） */
    @Column(length = 4000)
    private String updates;

    /** 公開するかどうか */
    private boolean published = false;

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

    public LocalDate getAnnouncedOn() { return announcedOn; }
    public void setAnnouncedOn(LocalDate announcedOn) { this.announcedOn = announcedOn; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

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

    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
