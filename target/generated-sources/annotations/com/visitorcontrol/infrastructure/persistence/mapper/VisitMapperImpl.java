package com.visitorcontrol.infrastructure.persistence.mapper;

import com.visitorcontrol.domain.entity.visits.Visit;
import com.visitorcontrol.domain.entity.visits.valueObjects.Reason;
import com.visitorcontrol.infrastructure.persistence.entity.VisitJpaEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-27T03:01:34-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.3 (Eclipse Adoptium)"
)
@Component
public class VisitMapperImpl implements VisitMapper {

    @Override
    public VisitJpaEntity toJpaEntity(Visit visit) {
        if ( visit == null ) {
            return null;
        }

        VisitJpaEntity visitJpaEntity = new VisitJpaEntity();

        visitJpaEntity.setReason( visitReasonValue( visit ) );
        visitJpaEntity.setId( visit.getId() );
        visitJpaEntity.setUserId( visit.getUserId() );
        visitJpaEntity.setDate( visit.getDate() );
        visitJpaEntity.setTime( visit.getTime() );
        visitJpaEntity.setCategory( visit.getCategory() );
        visitJpaEntity.setStatus( visit.getStatus() );
        visitJpaEntity.setCheckIn( visit.getCheckIn() );
        visitJpaEntity.setCheckOut( visit.getCheckOut() );

        return visitJpaEntity;
    }

    private String visitReasonValue(Visit visit) {
        if ( visit == null ) {
            return null;
        }
        Reason reason = visit.getReason();
        if ( reason == null ) {
            return null;
        }
        String value = reason.getValue();
        if ( value == null ) {
            return null;
        }
        return value;
    }
}
