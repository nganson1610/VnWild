package com.example.vnwild.controller;

import com.example.vnwild.model.User;
import com.example.vnwild.service.UserService;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/users/*")
public class UserServlet extends HttpServlet {
    private UserService userService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        userService = new UserService();
    }
    protected void  doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException{
        String path = request.getPathInfo();
        if(path == null  || path.equals("/")){
            listUsers(request,response);
        }
    }

    private void  listUsers(HttpServletRequest request,HttpServletResponse response)
            throws  ServletException,IOException{
        List<User> users = userService.getAllUser();
        request.setAttribute("users",users);
        request.getRequestDispatcher("/WEB-INF/views/users/list.jsp").forward(request,response);
    }
}
