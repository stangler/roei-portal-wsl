package com.stangler.roei.web.form;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class CorrectionForm {
    @NotNull
    private LocalDate correctedOn;

    @NotBlank
    @Size(max = 100)
    private String fieldName;

    @NotBlank
    @Size(max = 500)
    private String content;

    public LocalDate getCorrectedOn() { return correctedOn; }
    public void setCorrectedOn(LocalDate correctedOn) { this.correctedOn = correctedOn; }

    public String getFieldName() { return fieldName; }
    public void setFieldName(String fieldName) { this.fieldName = fieldName; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    @AssertTrue(message = "訂正日は未来の日付にできません")
    public boolean isCorrectedOnValid() {
        return correctedOn == null || !correctedOn.isAfter(LocalDate.now());
    }
}
