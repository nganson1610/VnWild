package com.example.vnwild.service;

import com.example.vnwild.model.User;

public class AuthorizationService {
    public boolean hasRole(User user, String role) {

        return user != null && user.hasRole(role);
    }
    public  boolean hasPermission(User user,String permission){
        return  user != null && user.hasPermission(permission);
    }
}
