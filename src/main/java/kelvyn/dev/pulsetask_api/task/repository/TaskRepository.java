package kelvyn.dev.pulsetask_api.task.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import kelvyn.dev.pulsetask_api.task.dto.TaskResponse;
import kelvyn.dev.pulsetask_api.task.model.TaskEntity;

public interface TaskRepository extends JpaRepository<TaskEntity, Long>{
    @Query("""
        select new kelvyn.dev.pulsetask_api.task.dto.TaskResponse(
        t.id, t.title, t.description, t.user.id)
        from TaskEntity t
        """)
    Page<TaskResponse> findAllBy(Pageable pageable);
    
    @Query("""
        select new kelvyn.dev.pulsetask_api.task.dto.TaskResponse(
        t.id, t.title, t.description, t.user.id)
        from TaskEntity t
        where t.id = :id
        """)
    Optional<TaskResponse> findProjectedById(Long id);
}
