package com.lab7.filter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.lab7.entity.User;

public class LoggerFilter implements Filter {
    private static final String LOG_FILE = "logs/access.log";

    @Override
    public void init(FilterConfig filterConfig) {
        try {
            Files.createDirectories(Paths.get("logs"));
        } catch (IOException e) {
            System.err.println("Không thể tạo thư mục logs: " + e.getMessage());
        }
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpReq = (HttpServletRequest) req;
        HttpSession session = httpReq.getSession(false);
        String username = (session != null && session.getAttribute("user") != null)
                ? ((User) session.getAttribute("user")).getUsername() : "anonymous";
        String uri = httpReq.getRequestURI();
        String ip = req.getRemoteAddr();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logEntry = String.format("[%s] User: %s | URI: %s | IP: %s%n", timestamp, username, uri, ip);

        Path logPath = Paths.get(LOG_FILE);
        try {
            Files.write(logPath, logEntry.getBytes("UTF-8"),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Lỗi ghi log: " + e.getMessage());
        }

        chain.doFilter(req, res);
    }

    @Override
    public void destroy() {}
}