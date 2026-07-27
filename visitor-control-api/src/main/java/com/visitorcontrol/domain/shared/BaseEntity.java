package com.visitorcontrol.domain.shared;
import java.util.UUID;

public abstract class BaseEntity extends Notifiable{

    private UUID id;

    protected BaseEntity(){
        this.id = UUID.randomUUID();
    }

    public UUID getId(){
        return id;
    }

    public void setId(UUID id) {this.id = id;}
}
