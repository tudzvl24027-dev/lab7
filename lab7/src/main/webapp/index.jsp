<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <!DOCTYPE html>
        <html>

        <head>
            <meta charset="UTF-8">
            <title>Lab7 - Trang chủ</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        </head>

        <body>
            <div class="container">
                <div class="header">
                    <div>
                        <strong>Lab7 - Bộ đếm khách & Bảo mật</strong>
                    </div>
                    <div>
                        <c:choose>
                            <c:when test="${empty sessionScope.user}">
                                <span>Chào mừng bạn</span>
                                <a href="${pageContext.request.contextPath}/login.jsp">Đăng nhập</a>
                            </c:when>
                            <c:otherwise>
                                <span>Chào mừng ${sessionScope.user.fullname}</span>
                                <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
                                <c:if test="${sessionScope.user.admin}">
                                    <a href="${pageContext.request.contextPath}/admin/home">Quản trị</a>
                                </c:if>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
                <div class="content">
                    <h1>Chào mừng đến với Lab 7</h1>
                    <p>Ứng dụng minh họa bộ đếm visitor, đăng nhập, bộ lọc UTF-8, ghi log, và bảo mật kết hợp database &
                        application.</p>
                    <div class="counter">
                        Số lượng khách thăm web: <strong>${applicationScope.visitors}</strong>
                    </div>
                    <c:if test="${not empty param.message}">
                        <div class="message success">${param.message}</div>
                    </c:if>
                </div>
            </div>
        </body>

        </html>