package kelvyn.dev.pulsetask_api.task.dto;

import kelvyn.dev.pulsetask_api.task.model.TaskEntity;

public record TaskResponse(
    Long id,
    String title,
    String description,
    Long userId
) {
    public static TaskResponse from(TaskEntity task) {
        return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getUser().getId()
        );
    }
}
