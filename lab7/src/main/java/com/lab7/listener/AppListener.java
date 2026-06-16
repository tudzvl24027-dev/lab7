package com.lab7.listener;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext app = sce.getServletContext();
        Integer visitors = 100000;
        String path = app.getRealPath("/visitors.txt");
        System.out.println("[AppListener] Đường dẫn visitors.txt: " + path);
        try {
            if (path != null) {
                List<String> lines = Files.readAllLines(Paths.get(path));
                visitors = Integer.valueOf(lines.get(0));
                System.out.println("[AppListener] Đọc thành công, visitors = " + visitors);
            } else {
                System.err.println("[AppListener] Không lấy được real path, dùng mặc định.");
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("[AppListener] Không đọc được file, dùng mặc định: " + e.getMessage());
        }
        app.setAttribute("visitors", visitors);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        ServletContext app = sce.getServletContext();
        Integer visitors = (Integer) app.getAttribute("visitors");
        if (visitors == null) visitors = 0;
        String path = app.getRealPath("/visitors.txt");
        System.out.println("[AppListener] Ghi visitors = " + visitors + " vào " + path);
        try {
            if (path != null) {
                byte[] data = String.valueOf(visitors).getBytes("UTF-8");
                Files.write(Paths.get(path), data, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                System.out.println("[AppListener] Ghi thành công");
            } else {
                System.err.println("[AppListener] Không ghi được, path null");
            }
        } catch (IOException e) {
            System.err.println("[AppListener] Lỗi ghi file: " + e.getMessage());
        }
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        ServletContext app = se.getSession().getServletContext();
        synchronized (app) {
            Integer visitors = (Integer) app.getAttribute("visitors");
            if (visitors != null) {
                visitors++;
                app.setAttribute("visitors", visitors);
                System.out.println("[AppListener] sessionCreated, visitors tăng lên = " + visitors);
            } else {
                System.out.println("[AppListener] visitors null, không tăng");
            }
        }
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
    }
}