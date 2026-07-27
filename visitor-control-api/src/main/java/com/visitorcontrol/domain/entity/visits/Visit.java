package com.visitorcontrol.domain.entity.visits;

import com.visitorcontrol.domain.entity.visits.valueObjects.Reason;
import com.visitorcontrol.domain.entity.visits.enums.VisitCategoryEnum;
import com.visitorcontrol.domain.entity.visits.enums.VisitStatusEnum;
import com.visitorcontrol.domain.shared.BaseEntity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.UUID;

public class Visit extends BaseEntity {

    private  LocalDate date;
    private  LocalTime time;
    private  Reason reason;
    private  VisitCategoryEnum category;
    private  VisitStatusEnum status;
    private  LocalDateTime checkIn;
    private  LocalDateTime checkOut;
    private UUID userId;

    protected Visit() {
        this.date = null;
        this.time = null;
        this.reason = null;
        this.category = null;
        this.status = null;
        this.checkIn = null;
        this.checkOut = null;
    }

    public Visit(LocalDate date, LocalTime time, Reason reason, VisitCategoryEnum category) {
        super();
        this.date = date;
        this.time = time;
        this.reason = reason;
        this.category = category;
        this.status = VisitStatusEnum.PENDING;
        this.checkIn = null;
        this.checkOut = null;
    }

    public Visit(LocalDate date, LocalTime time, Reason reason, VisitCategoryEnum category,
                 VisitStatusEnum status, LocalDateTime checkIn, LocalDateTime checkOut, UUID userId) {
        super();
        this.date = date;
        this.time = time;
        this.reason = reason;
        this.category = category;
        this.status = status != null ? status : VisitStatusEnum.PENDING;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.userId = userId;
    }

    public void updateDetails(LocalDate date, LocalTime time, Reason reason, VisitCategoryEnum category) {
        if (this.status != VisitStatusEnum.PENDING) {
            return;
        }
        this.date = date;
        this.time = time;
        this.reason = reason;
        this.category = category;
    }

    public void approve() {
        this.status = VisitStatusEnum.APPROVED;
    }

    public void reject() {
        this.status = VisitStatusEnum.REJECTED;
    }

    public void performCheckIn(LocalDateTime checkInTime) {
        this.checkIn = checkInTime;
    }

    public void performCheckOut(LocalDateTime checkOutTime) {
        this.checkOut = checkOutTime;
    }

    public UUID getUserId(){
        return this.userId;
    }
    public LocalDate getDate() {
        return this.date;
    }

    public LocalTime getTime() {
        return this.time;
    }

    public Reason getReason() {
        return this.reason;
    }

    public VisitCategoryEnum getCategory() {
        return this.category;
    }

    public VisitStatusEnum getStatus() {
        return this.status;
    }

    public LocalDateTime getCheckIn() {
        return this.checkIn;
    }

    public LocalDateTime getCheckOut() {
        return this.checkOut;
    }




}