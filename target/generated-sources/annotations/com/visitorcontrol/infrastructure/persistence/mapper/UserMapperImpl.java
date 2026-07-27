package com.visitorcontrol.infrastructure.persistence.mapper;

import com.visitorcontrol.domain.entity.users.User;
import com.visitorcontrol.domain.entity.users.valueobject.Email;
import com.visitorcontrol.domain.entity.users.valueobject.Name;
import com.visitorcontrol.domain.entity.users.valueobject.Password;
import com.visitorcontrol.domain.entity.users.valueobject.Phone;
import com.visitorcontrol.infrastructure.persistence.entity.UserJpaEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-26T22:51:30-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.3 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserJpaEntity toJpaEntity(User user) {
        if ( user == null ) {
            return null;
        }

        UserJpaEntity userJpaEntity = new UserJpaEntity();

        userJpaEntity.setName( userNameValue( user ) );
        userJpaEntity.setEmail( userEmailValue( user ) );
        userJpaEntity.setPassword( userPasswordValue( user ) );
        userJpaEntity.setPhone( userPhoneValue( user ) );
        userJpaEntity.setId( user.getId() );

        return userJpaEntity;
    }

    private String userNameValue(User user) {
        if ( user == null ) {
            return null;
        }
        Name name = user.getName();
        if ( name == null ) {
            return null;
        }
        String value = name.getValue();
        if ( value == null ) {
            return null;
        }
        return value;
    }

    private String userEmailValue(User user) {
        if ( user == null ) {
            return null;
        }
        Email email = user.getEmail();
        if ( email == null ) {
            return null;
        }
        String value = email.getValue();
        if ( value == null ) {
            return null;
        }
        return value;
    }

    private String userPasswordValue(User user) {
        if ( user == null ) {
            return null;
        }
        Password password = user.getPassword();
        if ( password == null ) {
            return null;
        }
        String value = password.getValue();
        if ( value == null ) {
            return null;
        }
        return value;
    }

    private String userPhoneValue(User user) {
        if ( user == null ) {
            return null;
        }
        Phone phone = user.getPhone();
        if ( phone == null ) {
            return null;
        }
        String value = phone.getValue();
        if ( value == null ) {
            return null;
        }
        return value;
    }
}
