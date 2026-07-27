package com.visitorcontrol.infrastructure.persistence.mapper;

import com.visitorcontrol.domain.entity.users.User;
import com.visitorcontrol.domain.entity.users.valueobject.*;
import com.visitorcontrol.infrastructure.persistence.entity.UserJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "name", source = "name.value")
    @Mapping(target = "email", source = "email.value")
    @Mapping(target = "password", source = "password.value")
    @Mapping(target = "phone", source = "phone.value")
    @Mapping(target = "id", source = "id")
    UserJpaEntity toJpaEntity(User user);


    default User toDomainEntity(UserJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        User user = new User(
                Name.Create(entity.getName()),
                Email.Create(entity.getEmail()),
                Password.Create(entity.getPassword()),
                Phone.Create(entity.getPhone())
        );

        user.setId(entity.getId());

        return user;
    }
}