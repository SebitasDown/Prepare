package com.preparation.demo.infrastructure.out.persistence.jpa;

import com.preparation.demo.infrastructure.out.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByUsername(String username);
}
