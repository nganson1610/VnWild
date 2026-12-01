package com.example.vnwild.service;

import com.example.vnwild.model.User;
import com.example.vnwild.repository.UserRepository;
import com.example.vnwild.repository.UserRepositoryImpl;
import org.mindrot.jbcrypt.BCrypt;

import java.util.Optional;

public class AuthService {
    private  final UserRepository userRepository;
    public  AuthService(){
        userRepository = new UserRepositoryImpl();
    }

    public Optional<User> login(String username,String password){
        if(username == null || password == null
        || username.isBlank() || password.isBlank()){
            return  Optional.empty();
        }
        User result = userRepository.findByUsername(username);
        if(result == null){
            return  Optional.empty();
        }
        if(!result.getActive()){
            return  Optional.empty();
        }
        if(!BCrypt.checkpw(password,result.getPassword())){
            return  Optional.empty();
        }
        result.setPassword(null);
        return Optional.of(result);
    }
}
