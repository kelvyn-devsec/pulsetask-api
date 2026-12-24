package kelvyn.dev.pulsetask_api.user.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import kelvyn.dev.pulsetask_api.user.dto.UserResponse;
import kelvyn.dev.pulsetask_api.user.model.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByEmail(String email);

    List<UserResponse> findAllBy();

    Optional<UserResponse> findProjectedById(Long id);
}
