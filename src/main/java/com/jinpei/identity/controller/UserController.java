package com.jinpei.identity.controller;

import com.jinpei.identity.dto.request.ApiResponse;
import com.jinpei.identity.dto.request.UserCreationRequest;
import com.jinpei.identity.dto.request.UserUpdateRequest;
import com.jinpei.identity.dto.response.UserResponse;
import com.jinpei.identity.entity.User;
import com.jinpei.identity.services.UserService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {

    UserService userService;

    @PostMapping
    ApiResponse<User> createUser(@RequestBody @Valid UserCreationRequest request) {
        ApiResponse<User> response = new ApiResponse<>();

        response.setResult(userService.createUser(request));

        return response;
    }

    @GetMapping
    List<User> getUser() {
        return userService.getUsers();
    }

    @GetMapping("{userId}")
    UserResponse getUser(@PathVariable("userId") String userId) {
        return userService.getUsersById(userId);
    }

    @PutMapping("{userId}")
    UserResponse updateUser(@PathVariable String userId, @RequestBody UserUpdateRequest request) {
        return userService.updateUser(userId, request);
    }

    @DeleteMapping("{userId}")
    String deleteUser(@PathVariable String userId) {
        userService.deleteUser(userId);
        return "User has been deleted";
    }

}
