package com.example.vnwild.model;

import java.sql.Timestamp;
import java.util.Set;

public class User {
    private  int id;
    private  String username;
    private  String password;
    private  String fullName;
    private  String email;
    private  Set<String> roles;
    private  Set<String> permissions;
    private  boolean active;
    private Timestamp createdAt;
    public  User(){}

    public User(int id,String username,String fullName,String email){
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.email = email;
    }
    public  int getId(){
        return  this.id;
    }
    public  void  setId(int id){
        this.id = id;
    }
    public  String getUsername(){
        return  this.username;
    }
    public  void  setUsername(String username){
        this.username = username;
    }
    public  String getFullName(){
        return  this.fullName;
    }
    public  void setFullName(String fullName){
        this.fullName = fullName;
    }
    public  String getEmail(){
        return  this.email;
    }
    public  void  setEmail(String email){
        this.email = email;
    }
    public  String getPassword(){
        return  this.password;
    }
    public  void  setPassword(String password){
        this.password = password;
    }

    public  Set<String> getPermissions(){
        return  this.permissions;
    }
    public  void  setPermissions(Set<String> permissions){
        this.permissions = permissions;
    }
    public Set<String> getRoles() {
        return roles;
    }
    public  void  setRoles(Set<String> roles){
        this.roles = roles;
    }
    public  boolean getActive(){
        return  this.active;
    }
    public  void  setActive(boolean isActive){
        this.active = isActive;
    }
    public  Timestamp getCreatedAt(){
        return  this.createdAt;
    }
    public  void  setCreatedAt(Timestamp created){
        this.createdAt = created;
    }
    public boolean hasRole(String role){
        return  this.roles.contains(role);
    }
    public boolean hasPermission(String permission){
        return  this.permissions.contains(permission);
    }
}
