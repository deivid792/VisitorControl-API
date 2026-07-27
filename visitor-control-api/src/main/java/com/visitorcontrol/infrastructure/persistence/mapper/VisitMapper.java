package com.visitorcontrol.infrastructure.persistence.mapper;

import com.visitorcontrol.domain.entity.visits.Visit;
import com.visitorcontrol.domain.entity.visits.valueObjects.Reason;
import com.visitorcontrol.infrastructure.persistence.entity.VisitJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VisitMapper {

    @Mapping(target = "reason", source = "reason.value")
    @Mapping(target = "id", source = "id")
    VisitJpaEntity toJpaEntity(Visit visit);


    default Visit toDomainEntity(VisitJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        Visit visit = new Visit(
                entity.getDate(),
                entity.getTime(),
                Reason.create(entity.getReason()),
                entity.getCategory(),
                entity.getStatus(),
                entity.getCheckIn(),
                entity.getCheckOut(),
                entity.getUserId()
        );

        visit.setId(entity.getId());

        return visit;
    }
}