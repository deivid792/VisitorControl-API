package com.visitorcontrol.infrastructure.persistence.repository;

import com.visitorcontrol.infrastructure.persistence.entity.VisitJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SpringDataVisitRepository extends JpaRepository<VisitJpaEntity, UUID> {
}