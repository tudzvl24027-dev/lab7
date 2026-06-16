package com.lab7.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lab7.entity.User;

public class AuthFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) {}

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        HttpSession session = request.getSession(false);
        String uri = request.getRequestURI();
        String ctxPath = request.getContextPath();
        String path = uri.substring(ctxPath.length());

        if (path.equals("/login.jsp") || path.equals("/login") || path.equals("/logout") ||
            path.startsWith("/css/") || path.equals("/") || path.equals("/visitors.txt")) {
            chain.doFilter(req, res);
            return;
        }

        User user = (session != null) ? (User) session.getAttribute("user") : null;
        if (user == null) {
            response.sendRedirect(ctxPath + "/login.jsp");
            return;
        }

        if (path.startsWith("/admin/") && !user.isAdmin()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Bạn không có quyền truy cập!");
            return;
        }
        chain.doFilter(req, res);
    }

    @Override
    public void destroy() {}
}