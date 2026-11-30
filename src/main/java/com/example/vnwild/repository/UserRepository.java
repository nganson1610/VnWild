package com.example.vnwild.repository;

import com.example.vnwild.model.User;

import java.util.List;
import java.util.Set;

public interface UserRepository {
    List<User> findAll();
    User findByUsername(String username);
    User findById(int id);
    void  create(User user);
    void  update(User user);
    void  delete(int id);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
