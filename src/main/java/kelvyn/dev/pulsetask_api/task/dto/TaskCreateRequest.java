package kelvyn.dev.pulsetask_api.task.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TaskCreateRequest(
    @NotBlank(message = "O título da tarefa é obrigatório")
    @Size(min = 3, max = 120, message = "O título deve ter entre 3 e 120 caracteres")
    String title,

    @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres")
    String description,

    @NotNull(message = "O ID do usuário na task é obrigatório")
    Long userId
) {
    public TaskCreateRequest{
        title = title == null ? null : title.trim();
        description = description == null ? null : description.trim();
    }
}
