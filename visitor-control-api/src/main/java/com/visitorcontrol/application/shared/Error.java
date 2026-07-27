package com.visitorcontrol.application.shared;

import com.visitorcontrol.domain.shared.Notification;

public class Error {
    private final String message;

    public Error(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public static Error valueOf(String message) {
        return new Error(message);
    }

    public static Error from(Notification notification) {
        return new Error(notification.message());
    }
}