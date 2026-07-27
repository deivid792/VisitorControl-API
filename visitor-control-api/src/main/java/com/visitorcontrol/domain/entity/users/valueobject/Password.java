package com.visitorcontrol.domain.entity.users.valueobject;

import com.visitorcontrol.domain.shared.Contract;
import com.visitorcontrol.domain.shared.Notifiable;

public final class Password extends Notifiable {

    private final String value;

    protected Password(){
        this.value = null;
    }

    private Password(String value){
        this.value = value;
    }

    public static Password Create(String value){

        var normalized = (value != null) ? value.trim() : "";

        var contract = new Contract()
                .requires()
                .isNotNullOrWhiteSpace("Password", normalized)
                .minLength("Password", 8, normalized)
                .maxLength("Password", 20, normalized)
                .isStrongPassword(normalized, "Password")
                .hasNoSpaces(normalized, "Password");

        var password = new Password(normalized);

        if(contract.hasErrors()){
            password.addRangeNotification(contract.getErrors());
        }

        return password;

    }

    public String getValue(){return this.value;}
}
