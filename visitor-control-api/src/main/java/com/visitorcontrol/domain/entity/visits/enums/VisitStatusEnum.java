package com.visitorcontrol.domain.entity.visits.enums;

public enum VisitStatusEnum {

    PENDING("PENDING", "Pendente"),
    APPROVED("APPROVED", "Aprovada"),
    REJECTED("REJECTED", "Rejeitada");

    private final String code;
    private final String description;

    VisitStatusEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static VisitStatusEnum fromCode(String code) {
        if (code == null) {
            return null;
        }

        for (VisitStatusEnum status : VisitStatusEnum.values()) {
            if (status.code.equalsIgnoreCase(code.trim())) {
                return status;
            }
        }

        return null;
    }
}