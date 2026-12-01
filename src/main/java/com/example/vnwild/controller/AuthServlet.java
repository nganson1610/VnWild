package com.example.vnwild.controller;

import com.example.vnwild.model.User;
import com.example.vnwild.service.AuthService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/auth/*")
public class AuthServlet extends HttpServlet {
    private AuthService authService;
    @Override
    public  void  init(){
        authService = new AuthService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null || action.isBlank()) {
            action = "login";
        }

        switch (action) {
            case "login":
                showLogin(request, response);
                break;

            case "register":
                showRegister(request, response);
                break;

            default:
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND
                );
        }
        //req.getRequestDispatcher("/WEB-INF/views/users/login.jsp").forward(request,resp);
    }
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if (action == null) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST
            );
            return;
        }

        switch (action) {
            case "login":
                login(request, response);
                break;

            case "register":
               // register(request, response);
                break;

            case "logout":
                logout(request, response);
                break;

            default:
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND
                );
        }
    }
    private void showRegister(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.getRequestDispatcher("/register.jsp")
                .forward(request, response);
    }
//    private void register(
//            HttpServletRequest request,
//            HttpServletResponse response
//    ) throws ServletException, IOException {
//
//        String username = request.getParameter("username");
//        String email = request.getParameter("email");
//        String password = request.getParameter("password");
//        String fullName = request.getParameter("fullName");
//
//        try {
//
//            authService.register(
//                    username,
//                    email,
//                    password,
//                    fullName
//            );
//
//            response.sendRedirect(
//                    request.getContextPath()
//                            + "/auth?action=login&registered=true"
//            );
//
//        } catch (IllegalArgumentException e) {
//
//            request.setAttribute("error", e.getMessage());
//
//            request.getRequestDispatcher("/register.jsp")
//                    .forward(request, response);
//
//        } catch (RuntimeException e) {
//
//            log("Register error", e);
//
//            response.sendError(
//                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
//            );
//        }
//    }
    private void showLogin(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/users/login.jsp")
                .forward(request, response);
    }

    // =========================
    // LOGIN
    // =========================

    private void login(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {

            Optional<User> user = authService.login(username, password);

            // Hủy session cũ để chống Session Fixation.
            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            // Tạo session mới.
            HttpSession session = request.getSession(true);

            session.setAttribute("CURRENT_USER", user);

            // Session timeout: 30 phút.
            session.setMaxInactiveInterval(30 * 60);

            response.sendRedirect(
                    request.getContextPath() + "/users"
            );

        } catch (IllegalArgumentException e) {

            request.setAttribute("error", e.getMessage());

            request.getRequestDispatcher("WEB-INF/views/users//login.jsp")
                    .forward(request, response);

        } catch (RuntimeException e) {

            log("Login error", e);

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );
        }
    }
    private void logout(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        response.sendRedirect(
                request.getContextPath()
                        + "/auth?action=login&logout=true"
        );
    }
}
