package com.visitorcontrol.domain.entity.users.valueobject;

import com.visitorcontrol.domain.shared.Contract;
import com.visitorcontrol.domain.shared.Notifiable;

public final class Email extends Notifiable {

    private final String value;

    protected Email(){
        this.value = null;
    }

    private Email(String value){
        this.value = value;
    }

    public static Email Create(String value){
        String normalized = (value != null) ? value.trim().toLowerCase() : "";

        var contract = new Contract()
                .requires()
                .isNotNullOrWhiteSpace("Email", normalized)
                .maxLength("Email", 30, normalized)
                .isEmail(normalized,"Email");

        var emailInstance = new Email(normalized);

        if(contract.hasErrors()){
            emailInstance.addRangeNotification(contract.getErrors());
        }

        return emailInstance;
    }

    public String getValue(){
        return value;
    }
}
