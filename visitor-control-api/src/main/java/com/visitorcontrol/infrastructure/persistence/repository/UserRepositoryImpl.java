package com.visitorcontrol.infrastructure.persistence.repository;

import com.visitorcontrol.domain.entity.users.User;
import com.visitorcontrol.domain.repository.UserRepository;
import com.visitorcontrol.infrastructure.persistence.entity.UserJpaEntity;
import com.visitorcontrol.infrastructure.persistence.mapper.UserMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final SpringDataUserRepository springDataRepo;
    private final UserMapper userMapper;

    public UserRepositoryImpl(SpringDataUserRepository springDataRepo, UserMapper userMapper) {
        this.springDataRepo = springDataRepo;
        this.userMapper = userMapper;
    }

    @Override
    public void save(User user) {
        UserJpaEntity jpaEntity = userMapper.toJpaEntity(user);

        springDataRepo.save(jpaEntity);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return springDataRepo.findById(id)
                .map(userMapper::toDomainEntity);
    }
}