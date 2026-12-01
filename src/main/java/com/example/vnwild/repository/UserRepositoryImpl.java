package com.example.vnwild.repository;

import com.example.vnwild.config.DBContext;
import com.example.vnwild.model.User;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class UserRepositoryImpl implements UserRepository{

    public List<User> findAll() {
        String sql = "select u.id,u.username,u.password,u.full_name,u.email,r.role_name ,u.is_active,u.created_at\n" +
                "from users u\n" +
                "left join user_roles ur\n" +
                "\ton u.id = ur.user_id\n" +
                "left join roles r\n" +
                "\ton r.id = ur.role_id\n" +
                "where u.is_active = true;";
        Map<Integer,User> users = new LinkedHashMap<>();
        try
        {

            Connection conn = DBContext.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                Integer id = rs.getInt("id");
                User user = users.get(id);
                if(user == null){
                    user = mapUser(rs);
                    user.setRoles(new LinkedHashSet<>());
                    users.put(id,user);

                }
                String role = rs.getString("role_name");
                if(role != null){
                    user.getRoles().add(role);
                }
            }
        }
        catch (SQLException ex)
        {
            throw  new RuntimeException("Can not get users");
        }
        return new ArrayList<>(users.values());
    }

    public User findByUsername(String username)  {
        String sql = "select u.id,u.username,u.password,u.full_name,u.email,u.is_active,u.created_at,r.role_name \n" +
                "from users u\n" +
                "left join user_roles ur\n" +
                "\t on u.id = ur.user_id\n" +
                "left join roles r\n" +
                "\t on r.id = ur.role_id\n" +
                "where  u.username = ?;";
        Set<String> roles = new LinkedHashSet<>();
        User user = new User();
        try(Connection conn = DBContext.getConnection();)
        {
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setString(1,username);
            ResultSet rs = statement.executeQuery();

            while (rs.next()){
                user = mapUser(rs);
                String role = rs.getString("role_name");
                if(role != null){
                    roles.add(role);
                }
            }
            user.setRoles(roles);
        }
        catch (SQLException ex){

        }
        return user;
    }

    public User findById(int id) {
        String sql = "select u.id,u.username,u.password,u.full_name,u.email,r.role_name ,u.is_active,u.created_at\n" +
                "from users u\n" +
                "left join user_roles ur\n" +
                "\ton u.id = ur.user_id\n" +
                "left join roles r\n" +
                "\ton r.id = ur.role_id\n" +
                "where u.id = ?;";
        User user =     null;
        Set<String> roles = new LinkedHashSet<>();
        try
        {
            Connection conn = DBContext.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1,id);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                user = mapUser(rs);
                String role = rs.getString("role_name");
                if(role != null){
                    roles.add(role);
                }
            }
            user.setRoles(roles);
        }
        catch (SQLException ex)
        {
            throw  new RuntimeException("Can not get users");
        }
        return  user;
    }

    public void create(User user) {
        String sql = "insert into users(username,password,email,full_name)" +
                "values(?,?,?,?)";
        try(Connection conn = DBContext.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql);

                ){
            statement.setString(1,user.getUsername());
            statement.setString(2,user.getPassword());
            statement.setString(3,user.getEmail());
            statement.setString(4,user.getFullName());
            statement.execute();
        }
        catch (SQLException ex)
        {
            throw  new RuntimeException();
        }
    }

    public void update(User user) {

    }

    public void delete(int id) {

    }

    public boolean existsByUsername(String username)
            throws RuntimeException{
        String sql = "select count(*) from users where username = ?";
        boolean result = false;
        try{
            Connection con = DBContext.getConnection();
            PreparedStatement statement = con.prepareStatement(sql);
            statement.setString(1,username);
            ResultSet rs = statement.executeQuery();
            result = rs.next()&&rs.getInt(1)> 0;
        }
        catch (Exception ex){
                throw  new RuntimeException();
        }
        return result;
    }

    public boolean existsByEmail(String email) {
        String sql = "select count(*) from users where email = ?";
        boolean result = false;
        try{
            Connection con = DBContext.getConnection();
            PreparedStatement statement = con.prepareStatement(sql);
            statement.setString(1,email);
            ResultSet rs = statement.executeQuery();
            result = rs.next()&&rs.getInt(1)> 0;
        }
        catch (Exception ex){
            throw  new RuntimeException();
        }
        return result;
    }
    private User mapUser(ResultSet rs) throws SQLException {

        User user = new User();

        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setActive(rs.getBoolean("is_active"));
        user.setPassword(rs.getString("password"));
        user.setCreatedAt(rs.getTimestamp("created_at"));

        return user;
    }
}
