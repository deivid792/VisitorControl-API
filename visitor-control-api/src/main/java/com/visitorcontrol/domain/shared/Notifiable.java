package com.visitorcontrol.domain.shared;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public abstract class Notifiable {

    private final List<Notification> notifications = new ArrayList<>();

    public boolean hasErrors() {
        return !this.notifications.isEmpty();
    }

    public List<Notification> getErrors(){
        return Collections.unmodifiableList(this.notifications);
    }

    public void addNotification(String Key, String Message){
        if(Message != null && !Message.isBlank()){
            this.notifications.add(new Notification(Key, Message));
        }
    }

    public void addRangeNotification(Collection<Notification> notifications){
        if(notifications!= null){
            this.notifications.addAll(notifications);
        }
    }

    public void clearNotifications() {
        this.notifications.clear();
    }

    @Override
    public String toString(){
        return this.notifications.stream()
                .map(n -> n.key() + ": " + n.message())
                .collect(Collectors.joining("; "));
    }
}
