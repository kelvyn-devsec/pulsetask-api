package kelvyn.dev.pulsetask_api.task.service;


import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kelvyn.dev.pulsetask_api.core.exception.custom.NotFoundException;
import kelvyn.dev.pulsetask_api.task.dto.TaskCreateRequest;
import kelvyn.dev.pulsetask_api.task.dto.TaskResponse;
import kelvyn.dev.pulsetask_api.task.dto.TaskUpdateRequest;
import kelvyn.dev.pulsetask_api.task.model.TaskEntity;
import kelvyn.dev.pulsetask_api.task.repository.TaskRepository;
import kelvyn.dev.pulsetask_api.user.model.UserEntity;
import kelvyn.dev.pulsetask_api.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public TaskResponse getTaskProjectedById(Long taskId) {
        return taskRepository.findProjectedById(taskId).orElseThrow(() -> new NotFoundException("Tarefa não encontrada"));
    }
    
    @Transactional(readOnly = true)
    public Page<TaskResponse> getAllTaskProjected(Pageable pageable) {
        return taskRepository.findAllBy(pageable);
    }

    public TaskEntity getTaskById(Long taskId) {
        return taskRepository.findById(taskId).orElseThrow(() -> new NotFoundException("Tarefa não encontrada"));
    }

    public TaskEntity createTask(TaskCreateRequest request){
        UserEntity user = userRepository.findById(request.userId())
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        TaskEntity task = TaskEntity.builder()
        .title(request.title())
        .description(request.description())
        .user(user)
        .build();

        return taskRepository.save(task);
    }

    public TaskEntity updateTask(Long taskId, TaskUpdateRequest request) {
        TaskEntity task = taskRepository.findById(taskId)
                .orElseThrow(() -> new NotFoundException("Tarefa não encontrada"));

        task.update(request.title(), request.description());

        return taskRepository.save(task);
    }
}
