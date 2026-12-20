package kelvyn.dev.pulsetask_api.user.service;

import org.springframework.stereotype.Service;
import kelvyn.dev.pulsetask_api.user.repository.UserRepository;
import kelvyn.dev.pulsetask_api.user.dto.UserRegisterRequest;
import kelvyn.dev.pulsetask_api.user.model.UserEntity;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void createUser(UserRegisterRequest userRegisterRequest) {
        UserEntity userEntity = UserEntity.builder()
                .name(userRegisterRequest.name())
                .email(userRegisterRequest.email())
                .password(userRegisterRequest.password())
                .build();

        userRepository.save(userEntity);
    }
}
