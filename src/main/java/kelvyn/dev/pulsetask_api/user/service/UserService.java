package kelvyn.dev.pulsetask_api.user.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kelvyn.dev.pulsetask_api.user.repository.UserRepository;
import kelvyn.dev.pulsetask_api.core.exception.custom.InvalidInputException;
import kelvyn.dev.pulsetask_api.core.exception.custom.NotFoundException;
import kelvyn.dev.pulsetask_api.user.dto.UserRegisterRequest;
import kelvyn.dev.pulsetask_api.user.dto.UserResponse;
import kelvyn.dev.pulsetask_api.user.dto.UserUpdateRequest;
import kelvyn.dev.pulsetask_api.user.model.UserEntity;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAllBy();
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long userId) {
        return userRepository.findProjectedById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));
    }
    
    public UserEntity createUser(UserRegisterRequest userRegisterRequest) {
        String email = userRegisterRequest.email().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new InvalidInputException("Email já cadastrado");
        }

        UserEntity userEntity = UserEntity.builder()
                .name(userRegisterRequest.name())
                .email(email)
                .password(userRegisterRequest.password())
                .build();

        return userRepository.save(userEntity);
    }

    public UserEntity updateUser(Long userId, UserUpdateRequest request) {
        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        if(request.email() != null){
            if(userRepository.existsByEmail(request.email().trim().toLowerCase())){
                throw new InvalidInputException("Email já cadastrado");
            }
        }

        userEntity.update(request.name(), request.email(), request.password());

        return userRepository.save(userEntity);
    }
}
