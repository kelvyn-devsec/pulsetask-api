package kelvyn.dev.pulsetask_api.task.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import kelvyn.dev.pulsetask_api.core.dto.PageResponse;
import kelvyn.dev.pulsetask_api.task.dto.TaskCreateRequest;
import kelvyn.dev.pulsetask_api.task.dto.TaskResponse;
import kelvyn.dev.pulsetask_api.task.dto.TaskUpdateRequest;
import kelvyn.dev.pulsetask_api.task.model.TaskEntity;
import kelvyn.dev.pulsetask_api.task.service.TaskService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/task")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping("/{taskId}")
    @ResponseStatus(value = HttpStatus.OK)
    public TaskResponse getTaskById(@PathVariable Long taskId) {
        return taskService.getTaskProjectedById(taskId);
    }

    @GetMapping
    @ResponseStatus(value = HttpStatus.OK)
    public PageResponse<TaskResponse> getAllTasks(Pageable pageable) {
        return PageResponse.from(taskService.getAllTaskProjected(pageable));
    }

    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    public TaskResponse postTask(@Valid @RequestBody TaskCreateRequest entity) {
        TaskEntity task = taskService.createTask(entity);
        return TaskResponse.from(task);
    }
    
    @PatchMapping("/{taskId}")
    @ResponseStatus(value = HttpStatus.OK)
    public TaskResponse updateTask(@PathVariable Long taskId, @Valid @RequestBody TaskUpdateRequest request) {
        TaskEntity task = taskService.updateTask(taskId, request);
        return TaskResponse.from(task);
    }
}
