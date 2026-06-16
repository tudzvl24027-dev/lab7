<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>403 - Từ chối truy cập</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>

    <body>
        <div class="container" style="text-align: center;">
            <div class="header">Lỗi bảo mật</div>
            <div class="content">
                <h1>403 - Truy cập bị từ chối</h1>
                <p>Bạn không có quyền vào khu vực này.</p>
                <a href="${pageContext.request.contextPath}/" class="btn">Về trang chủ</a>
            </div>
        </div>
    </body>

    </html>