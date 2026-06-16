<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <!DOCTYPE html>
        <html>

        <head>
            <meta charset="UTF-8">
            <title>Đăng nhập - Lab7</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        </head>

        <body>
            <div class="container" style="max-width: 500px; margin-top: 50px;">
                <div class="header">
                    <span>Đăng nhập</span>
                </div>
                <div class="content">
                    <c:if test="${not empty message}">
                        <div class="message error">${message}</div>
                    </c:if>
                    <form action="${pageContext.request.contextPath}/login" method="post" class="login-form"
                        style="background: none; padding: 0;">
                        <div class="form-group">
                            <label>Tên đăng nhập:</label>
                            <input type="text" name="username" required autofocus>
                        </div>
                        <div class="form-group">
                            <label>Mật khẩu:</label>
                            <input type="password" name="password" required>
                        </div>
                        <button type="submit" class="btn">Đăng nhập</button>
                    </form>
                </div>
            </div>
        </body>

        </html>