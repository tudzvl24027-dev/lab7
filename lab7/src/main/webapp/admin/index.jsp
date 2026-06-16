<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <!DOCTYPE html>
        <html>

        <head>
            <meta charset="UTF-8">
            <title>Quản trị - Lab7</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        </head>

        <body>
            <div class="container">
                <div class="header">
                    <span>Khu vực Quản trị viên</span>
                    <div>
                        <span>${sessionScope.user.fullname}</span>
                        <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
                        <a href="${pageContext.request.contextPath}/">Trang chủ</a>
                    </div>
                </div>
                <div class="content">
                    <h2>Danh sách người dùng (Row-level security: admin thấy tất cả, user chỉ thấy mình)</h2>
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Username</th>
                                <th>Họ tên</th>
                                <th>Admin</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="u" items="${users}">
                                <tr>
                                    <td>${u.id}</td>
                                    <td>${u.username}</td>
                                    <td>${u.fullname}</td>
                                    <td>${u.admin ? 'Có' : 'Không'}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </body>

        </html>