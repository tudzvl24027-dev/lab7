package com.lab7.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.lab7.dao.UserDAO;
import com.lab7.entity.User;

@WebServlet("/admin/home")
public class AdminHomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("user");
        if (currentUser != null && currentUser.isAdmin()) {
            try {
                List<User> users = userDAO.getUsersForUser(currentUser);
                req.setAttribute("users", users);
            } catch (SQLException e) {
                System.err.println("Lỗi khi lấy danh sách user: " + e.getMessage());
                req.setAttribute("error", "Không thể tải danh sách người dùng.");
            }
        }
        req.getRequestDispatcher("/admin/index.jsp").forward(req, resp);
    }
}