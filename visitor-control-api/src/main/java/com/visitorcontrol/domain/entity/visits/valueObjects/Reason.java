package com.visitorcontrol.domain.entity.visits.valueObjects;

import com.visitorcontrol.domain.shared.Contract;
import com.visitorcontrol.domain.shared.Notifiable;

public final class Reason extends Notifiable {

    private final String value;

    private Reason() {
        this.value = null;
    }

    private Reason(String value) {
        this.value = value;
    }

    public static Reason create(String value) {
        String normalized = (value != null) ? value.trim() : "";

        var contract = new Contract()
                .requires()
                .isNotNullOrWhiteSpace("Reason", normalized)
                .minLength(normalized, 5, "Reason")
                .maxLength(normalized, 255, "Reason");

        var reasonInstance = new Reason(normalized);

        if (contract.hasErrors()) {
            reasonInstance.addRangeNotification(contract.getErrors());
        }

        return reasonInstance;
    }

    public String getValue() {
        return value;
    }
}