package com.lab7.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.lab7.dao.UserDAO;
import com.lab7.entity.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        try {
            User user = userDAO.authenticate(username, password);
            if (user != null) {
                req.getSession().setAttribute("user", user);
                resp.sendRedirect(req.getContextPath() + "/");
            } else {
                req.setAttribute("message", "Sai tên đăng nhập hoặc mật khẩu!");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
            }
        } catch (SQLException | IOException | ServletException e) {
            System.err.println("Lỗi đăng nhập: " + e.getMessage());
            req.setAttribute("message", "Lỗi hệ thống, vui lòng thử lại sau.");
            try {
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
            } catch (ServletException | IOException ex) {
                resp.sendRedirect(req.getContextPath() + "/login.jsp");
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/login.jsp");
    }
}