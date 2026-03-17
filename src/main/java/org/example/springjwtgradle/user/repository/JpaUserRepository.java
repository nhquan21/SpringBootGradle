package org.example.springjwtgradle.user.repository;

import org.example.springjwtgradle.user.application.dto.UserResponse;
import org.example.springjwtgradle.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaUserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);

    Optional<User> findByPublicId(UUID publicId);
}
