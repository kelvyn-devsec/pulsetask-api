package kelvyn.dev.pulsetask_api.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import kelvyn.dev.pulsetask_api.task.model.TaskEntity;

public interface TaskRepository extends JpaRepository<TaskEntity, Long>{
    
}
