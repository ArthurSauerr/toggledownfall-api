package com.arthur.toggledownfall.service;

import com.arthur.toggledownfall.dto.UserResponseDTO;
import com.arthur.toggledownfall.entity.User;
import com.arthur.toggledownfall.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User newUser){
        String hashedPassword = passwordEncoder.encode(newUser.getPassword());
        newUser.setPassword(hashedPassword);
        return userRepository.save(newUser);
    }

    public List<UserResponseDTO> getAllUsers () {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponseDTO(user.getId(), user.getUsername()))
                .collect(Collectors.toList());
    }

    public Optional<UserResponseDTO> getUserById(Long userId) {
        return userRepository.findById(userId)
                .map(user -> new UserResponseDTO(user.getId(), user.getUsername()));
    }

    public String deleteUser(Long userId){
        userRepository.deleteById(userId);
        return "Usuário deletado";
    }

    public User updateUser(User user) throws Exception {
        Long userId = user.getId();
        Optional<User> userExists = userRepository.findById(userId);
        if(userExists.isPresent()){
           return userRepository.save(user);
        } else {
            throw new EntityNotFoundException();
        }
    }
}
