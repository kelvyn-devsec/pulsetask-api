package kelvyn.dev.pulsetask_api.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import kelvyn.dev.pulsetask_api.user.model.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByEmail(String email);
}
