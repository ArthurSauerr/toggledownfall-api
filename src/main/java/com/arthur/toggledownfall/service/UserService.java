package com.arthur.toggledownfall.service;

import com.arthur.toggledownfall.entity.User;
import com.arthur.toggledownfall.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User newUser){
        return userRepository.save(newUser);
    }

    public List<User> getAllUsers () {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long userId) {
        return userRepository.findById(userId);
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
