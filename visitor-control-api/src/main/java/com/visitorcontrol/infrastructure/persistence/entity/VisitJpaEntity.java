package com.visitorcontrol.infrastructure.persistence.entity;

import com.visitorcontrol.domain.entity.visits.enums.VisitCategoryEnum;
import com.visitorcontrol.domain.entity.visits.enums.VisitStatusEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "visits")
@Getter
@Setter
public class VisitJpaEntity {

    @Id
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "visit_date", nullable = false)
    private LocalDate date;

    @Column(name = "visit_time", nullable = false)
    private LocalTime time;

    @Column(name = "reason", nullable = false, length = 255)
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private VisitCategoryEnum category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private VisitStatusEnum status;

    @Column(name = "check_in")
    private LocalDateTime checkIn;

    @Column(name = "check_out")
    private LocalDateTime checkOut;
}