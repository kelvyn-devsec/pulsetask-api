package kelvyn.dev.pulsetask_api.task.repository;

import java.util.List;
import java.util.Optional;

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
    List<TaskResponse> findAllBy();

    @Query("""
        select new kelvyn.dev.pulsetask_api.task.dto.TaskResponse(
        t.id, t.title, t.description, t.user.id)
        from TaskEntity t
        where t.id = :id
        """)
    Optional<TaskResponse> findProjectedById(Long id);
}
