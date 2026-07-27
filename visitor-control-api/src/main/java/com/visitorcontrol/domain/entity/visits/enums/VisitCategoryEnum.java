package com.visitorcontrol.domain.entity.visits.enums;

public enum VisitCategoryEnum {

    BUSINESS("BUSINESS", "Negócios"),
    PERSONAL("PERSONAL", "Pessoal"),
    MAINTENANCE("MAINTENANCE", "Manutenção"),
    INTERVIEW("INTERVIEW", "Entrevista"),
    OTHER("OTHER", "Outro");

    private final String code;
    private final String description;

    VisitCategoryEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static VisitCategoryEnum fromCode(String code) {
        if (code == null) {
            return null;
        }

        for (VisitCategoryEnum category : VisitCategoryEnum.values()) {
            if (category.code.equalsIgnoreCase(code.trim())) {
                return category;
            }
        }

        return null;
    }
}