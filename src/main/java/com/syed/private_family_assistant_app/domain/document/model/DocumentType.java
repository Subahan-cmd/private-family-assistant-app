package com.syed.private_family_assistant_app.domain.document.model;

public enum DocumentType {
    IDENTIFICATION("Identification"),
    INSURANCE("Insurance"),
    MEDICAL_RECORD("Medical Record"),
    FINANCIAL("Financial"),
    LEGAL("Legal"),
    PROPERTY("Property"),
    PRESCRIPTION("Prescription"),
    BILL("Bill"),
    CONTRACT("Contract"),
    OTHER("Other");

	public final String displayName;

    DocumentType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

