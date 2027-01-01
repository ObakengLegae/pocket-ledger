package com.pocketledger.domain;

public enum Category {
    FOOD("Food & Dining"),
    HOUSING("Housing & Rent"),
    TRANSPORT("Transportation"),
    UTILITIES("Utilities & Bills"),
    ENTERTAINMENT("Entertainment"),
    HEALTH("Health & Wellness"),
    SHOPPING("Shopping"),
    OTHER("Other");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return this.displayName;
    }
}
