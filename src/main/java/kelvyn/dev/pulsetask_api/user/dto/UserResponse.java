package kelvyn.dev.pulsetask_api.user.dto;

import kelvyn.dev.pulsetask_api.user.model.UserEntity;

public record UserResponse(
    Long id,
    String name,
    String email
) {
    public static UserResponse from(UserEntity user) {
        return new UserResponse(
            user.getId(),
            user.getName(),
            user.getEmail()
        );
    }
}
