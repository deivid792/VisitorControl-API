package com.visitorcontrol.domain.entity.users.valueobject;

import com.visitorcontrol.domain.shared.Contract;
import com.visitorcontrol.domain.shared.Notifiable;

public final class Phone extends Notifiable {

    private final String value;

    protected Phone(){
        this.value = null;
    }

    private Phone(String value){
        this.value = value;
    }

    public static Phone Create(String value){

        var normalized = (value != null) ? value.trim() : "";

        var contract = new Contract()
                .isNotNullOrWhiteSpace("Phone", normalized)
                .isPhoneNumber(normalized,"Phone");

        var cleanValue = normalized.replaceAll("\\D", "");

        var phone = new Phone(cleanValue);

        if(contract.hasErrors()){
            phone.addRangeNotification(contract.getErrors());
        }

        return phone;
    }

    public String getValue(){return this.value;}
}
