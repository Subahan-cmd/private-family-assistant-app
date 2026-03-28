package com.syed.private_family_assistant_app.domain.health.model;

public enum MetricType {
    WEIGHT("Weight"),
    HEIGHT("Height"),
    BLOOD_PRESSURE_SYSTOLIC("Blood Pressure (Systolic)"),
    BLOOD_PRESSURE_DIASTOLIC("Blood Pressure (Diastolic)"),
    HEART_RATE("Heart Rate"),
    TEMPERATURE("Temperature"),
    BLOOD_GLUCOSE("Blood Glucose"),
    CHOLESTEROL("Cholesterol"),
    BMI("BMI"),
    OXYGEN_SATURATION("Oxygen Saturation"),
    OTHER("Other");

	public final String displayName;

    MetricType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

