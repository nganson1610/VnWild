package com.example.vnwild.filer;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/users/*")
public class AuthenticationFiler implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req =
                (HttpServletRequest) servletRequest;

        HttpServletResponse resp =
                (HttpServletResponse) servletResponse;

        String contextPath = req.getContextPath();

        String path = req.getRequestURI()
                .substring(contextPath.length());
        // Cho phép truy cập các tài nguyên công khai
        if (isPublicPath(path)) {
            filterChain.doFilter(req, resp);
            return;
        }
        HttpSession session = req.getSession(false);

        if (session == null ||
                session.getAttribute("CURRENT_USER") == null) {

            resp.sendRedirect(contextPath + "/login");
            return;
        }

        filterChain.doFilter(req, resp);

    }
    private boolean isPublicPath(String path) {

        return path.equals("/login")
                || path.equals("/register")
                || path.startsWith("/assets/")
                || path.startsWith("/css/")
                || path.startsWith("/js/")
                || path.startsWith("/images/")
                || path.equals("/favicon.ico");
    }
    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
