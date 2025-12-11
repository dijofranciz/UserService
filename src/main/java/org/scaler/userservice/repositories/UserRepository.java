package org.scaler.userservice.repositories;

import org.scaler.userservice.models.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Override
    Optional<User> findById(Long userId);

    @EntityGraph(attributePaths = "roles")
    Optional<User> findByEmail(String email);

    User save(User user);
}
