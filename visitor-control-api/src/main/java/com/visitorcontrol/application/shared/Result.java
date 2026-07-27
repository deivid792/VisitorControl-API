package com.visitorcontrol.application.shared;

import com.visitorcontrol.domain.shared.Notification;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Result<T> {
    private final boolean isSuccess;
    private final T value;
    private final List<Error> errors;

    private Result(T value) {
        this.isSuccess = true;
        this.value = value;
        this.errors = Collections.emptyList();
    }

    private Result(List<Error> errors) {
        this.isSuccess = false;
        this.value = null;
        this.errors = errors;
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public T getValue() {
        return value;
    }

    public List<Error> getErrors() {
        return errors;
    }

    public static <T> Result<T> success(T value) {
        return new Result<>(value);
    }

    public static <T> Result<T> fail(Error error) {
        return new Result<>(List.of(error));
    }

    public static <T> Result<T> fail(List<Error> errors) {
        return new Result<>(errors);
    }

    public static <T> Result<T> failFromNotifications(List<Notification> notifications) {
        List<Error> mappedErrors = notifications.stream()
                .map(Error::from)
                .collect(Collectors.toList());
        return new Result<>(mappedErrors);
    }


    public static class Simple {
        private final boolean isSuccess;
        private final List<Error> errors;

        private Simple(boolean isSuccess, List<Error> errors) {
            this.isSuccess = isSuccess;
            this.errors = errors;
        }

        public boolean isSuccess() {
            return isSuccess;
        }

        public List<Error> getErrors() {
            return errors;
        }

        public static Simple success() {
            return new Simple(true, Collections.emptyList());
        }

        public static Simple fail(Error error) {
            return new Simple(false, List.of(error));
        }

        public static Simple fail(List<Error> errors) {
            return new Simple(false, errors);
        }

        public static Simple failFromNotifications(List<Notification> notifications) {
            List<Error> mappedErrors = notifications.stream()
                    .map(Error::from)
                    .collect(Collectors.toList());
            return new Simple(false, mappedErrors);
        }
    }
}