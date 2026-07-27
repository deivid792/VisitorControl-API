package com.visitorcontrol.domain.repository;

import com.visitorcontrol.domain.entity.visits.Visit;

import java.util.Optional;
import java.util.UUID;

public interface VisitRepository {

    void save(Visit visit);

    Optional<Visit> findById(UUID id);

}