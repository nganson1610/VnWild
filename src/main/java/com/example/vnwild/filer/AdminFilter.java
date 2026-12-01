package com.example.vnwild.filer;

import com.example.vnwild.model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/x")
public class AdminFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest)servletRequest;
        HttpServletResponse res = (HttpServletResponse)servletResponse;
        HttpSession session = ((HttpServletRequest) servletRequest).getSession(false);
        User user = session== null? null: (User)session.getAttribute("CURRENT_USER");
        if(user == null){
            res.sendRedirect(req.getContextPath()+"/login");
            return;
        }
        boolean isAdmin = user.getRoles().contains("ADMIN");
        if(!isAdmin){
            res.sendError(HttpServletResponse.SC_FORBIDDEN,"you do not have permission to manage users");
        }
        filterChain.doFilter(servletRequest,servletResponse);
    }
}
