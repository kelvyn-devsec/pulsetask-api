package kelvyn.dev.pulsetask_api.user.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import kelvyn.dev.pulsetask_api.user.dto.UserRegisterRequest;
import kelvyn.dev.pulsetask_api.user.dto.UserResponse;
import kelvyn.dev.pulsetask_api.user.dto.UserUpdateRequest;
import kelvyn.dev.pulsetask_api.user.model.UserEntity;
import kelvyn.dev.pulsetask_api.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
    
    @GetMapping("/{userId}")
    public UserResponse getUserById(@PathVariable Long userId) {
        UserEntity user = userService.getUserById(userId);

        return UserResponse.from(user);
    }

    @PostMapping
    public UserResponse createUser(@Valid @RequestBody UserRegisterRequest request){
        UserEntity user = userService.createUser(request);
        return UserResponse.from(user);     
    }

    @PatchMapping("/{userId}")
    public UserResponse updateUser(@PathVariable Long userId, @Valid @RequestBody UserUpdateRequest request) {
        UserEntity user = userService.updateUser(userId, request);
        return UserResponse.from(user);
    }
}
