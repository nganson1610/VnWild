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
        switch (path){
            case "/create":
                showCreateForm(request,response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void  listUsers(HttpServletRequest request,HttpServletResponse response)
            throws  ServletException,IOException{
        List<User> users = userService.getAllUser();
        request.setAttribute("users",users);
        request.getRequestDispatcher("/WEB-INF/views/users/list.jsp").forward(request,response);
    }

    @Override
    protected  void  doPost(HttpServletRequest request,HttpServletResponse response)
    throws ServletException,IOException{
        createUser(request,response);
    }

    private  void  createUser(HttpServletRequest request,HttpServletResponse response)
            throws ServletException,IOException{

        User user = new User();
        user.setUsername(request.getParameter("user_name").trim());
        user.setPassword(request.getParameter("password").trim());
        user.setEmail(request.getParameter("email").trim());
        user.setFullName(request.getParameter("full_name").trim());

        try{
            userService.CreateUser(user);
            response.sendRedirect(request.getContextPath()+ "/users?sucess=created");
        }
        catch (IllegalArgumentException e){
            request.setAttribute("error", e.getMessage());

            request.getRequestDispatcher(
                    "/WEB-INF/views/users/create.jsp"
            ).forward(request, response);
        }
        catch (Exception ex)
        {
            request.setAttribute(
                    "error",
                    "Cannot create user. Please try again."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/users/create.jsp"
            ).forward(request, response);
        }
    }
    private  void  showCreateForm(HttpServletRequest request,HttpServletResponse response)
    throws ServletException,IOException{
        request.getRequestDispatcher("/WEB-INF/views/users/create.jsp").forward(request,response);
    }
}
