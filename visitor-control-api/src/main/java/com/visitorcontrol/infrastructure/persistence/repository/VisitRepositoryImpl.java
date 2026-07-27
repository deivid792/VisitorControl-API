package com.visitorcontrol.infrastructure.persistence.repository;

import com.visitorcontrol.domain.entity.visits.Visit;
import com.visitorcontrol.domain.repository.VisitRepository;
import com.visitorcontrol.infrastructure.persistence.entity.VisitJpaEntity;
import com.visitorcontrol.infrastructure.persistence.mapper.VisitMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class VisitRepositoryImpl implements VisitRepository {

    private final SpringDataVisitRepository springDataRepo;
    private final VisitMapper visitMapper;

    public VisitRepositoryImpl(SpringDataVisitRepository springDataRepo, VisitMapper visitMapper) {
        this.springDataRepo = springDataRepo;
        this.visitMapper = visitMapper;
    }

    @Override
    public void save(Visit visit) {
        VisitJpaEntity jpaEntity = visitMapper.toJpaEntity(visit);
        springDataRepo.save(jpaEntity);
    }

    @Override
    public Optional<Visit> findById(UUID id) {
        return springDataRepo.findById(id)
                .map(visitMapper::toDomainEntity);
    }
}