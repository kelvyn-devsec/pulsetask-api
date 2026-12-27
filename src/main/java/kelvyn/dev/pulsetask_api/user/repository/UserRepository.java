package kelvyn.dev.pulsetask_api.user.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import kelvyn.dev.pulsetask_api.user.dto.UserResponse;
import kelvyn.dev.pulsetask_api.user.model.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    @Query("""
        select new kelvyn.dev.pulsetask_api.user.dto.UserResponse(
        u.name, u.email)
        from UserEntity u
        """)
    Page<UserResponse> findAllBy(Pageable pageable);

    @Query("""
    select new kelvyn.dev.pulsetask_api.user.dto.UserResponse(
    u.name, u.email)
    from UserEntity u
    where u.id = :id    
    """)
    Optional<UserResponse> findUserProjectedById(Long id);

    boolean existsByEmail(String email);
}
