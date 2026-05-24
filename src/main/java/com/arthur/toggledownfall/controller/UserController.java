package com.arthur.toggledownfall.controller;

import com.arthur.toggledownfall.dto.UserResponseDTO;
import com.arthur.toggledownfall.entity.User;
import com.arthur.toggledownfall.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public Optional<UserResponseDTO> getUserById(@PathVariable Long userId){
        return userService.getUserById(userId);
    }

    @PostMapping
    public User createUser(@RequestBody User newUser){
        return userService.createUser(newUser);
    }

    @PutMapping
    public User updateUser(@RequestBody User user) throws Exception {
        return userService.updateUser(user);
    }

    @DeleteMapping("/{userId}")
    public String deleteUserById(@PathVariable Long userId){
        return userService.deleteUser(userId);
    }
}
