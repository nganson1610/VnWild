package com.example.vnwild.service;

import com.example.vnwild.model.User;
import com.example.vnwild.repository.UserRepository;
import com.example.vnwild.repository.UserRepositoryImpl;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;

public class UserService {
    private final UserRepository userRepository;
    public  UserService(){
        userRepository = new UserRepositoryImpl();
    }
    public List<User> getAllUser(){
        return  userRepository.findAll();
    }
    public  void  CreateUser(User user) {
        validateUser(user);
        validatePassword(user.getPassword());
        if(userRepository.existsByUsername(user.getUsername())){
            throw  new IllegalArgumentException("Username already exist");
        }
        if(userRepository.existsByEmail(user.getEmail())){
            throw  new IllegalArgumentException("Email already exist");
        }
        String hashedPassword = BCrypt.hashpw(
                user.getPassword(),
                BCrypt.gensalt(12)
        );

        user.setPassword(hashedPassword);
        userRepository.create(user);
    }
    private  void  validatePassword(String password){
        if(password == null || password.length() < 6 || password.length() > 25){
            throw new IllegalArgumentException("Password must contain 6-25 characters");
        }
    }
    private  void  validateUser(User user){
        if(user == null){
            throw  new IllegalArgumentException("User cannot be null");
        }
        if (user.getUsername() == null
                || !user.getUsername().matches(
                "^[a-zA-Z0-9_]{3,50}$")) {

            throw new IllegalArgumentException(
                    "Username must contain 3-50 letters, numbers or underscores"
            );
        }
        if (user.getFullName() == null
                || user.getFullName().isBlank()
                || user.getFullName().length() > 100) {

            throw new IllegalArgumentException(
                    "Full name is required and must not exceed 100 characters"
            );
        }
        if (user.getEmail() == null
                || !user.getEmail().matches(
                "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "Invalid email address"
            );
        }

        if (user.getEmail().length() > 100) {
            throw new IllegalArgumentException(
                    "Email must not exceed 100 characters"
            );
        }
    }
}
