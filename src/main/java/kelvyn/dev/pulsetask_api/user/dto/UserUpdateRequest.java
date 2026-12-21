package kelvyn.dev.pulsetask_api.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(
    @Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres")
    String name,
    
    @Email(message = "O e-mail informado é inválido")
    String email,

    @Size(min = 8, message = "A senha deve ter no mínimo 8 caracteres")
    @Pattern(regexp = "^\\S+$", message = "A senha não pode conter espaços")
    String password
) {
    public UserUpdateRequest{
        name = name == null ? null : name.trim();
        email = email == null ? null : email.trim();
    }
}
