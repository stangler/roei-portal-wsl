package com.stangler.roei.model;

public enum SourceType {
    OFFICIAL("公式発表"),
    REPORT("報道");

    private final String label;

    SourceType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
