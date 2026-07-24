package com.visitorcontrol.domain.valueobject;

import com.visitorcontrol.domain.shared.Contract;
import com.visitorcontrol.domain.shared.Notifiable;

public final class Name extends Notifiable {

    private final String value;

    private Name() {
        this.value = null;
    }

    private Name(String value) {
        this.value = value;
    }

    public static Name create(String value) {
        String normalized = (value != null) ? value.trim() : "";

        var contract = new Contract()
                .requires()
                .isNotNullOrWhiteSpace("Name", normalized)
                .minLength(normalized, 2, "Name")
                .maxLength(normalized, 100, "Name");

        var nameInstance = new Name(normalized);

        if (contract.hasErrors()) {
            nameInstance.addRangeNotification(contract.getErrors());
        }

        return nameInstance;
    }

    public String getValue() {
        return value;
    }
}