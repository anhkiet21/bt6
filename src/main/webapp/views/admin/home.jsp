<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Trang quản trị</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-lg">
        <div class="card-body text-center">
            <h3>Xin chào Admin, ${currentUser.username} 👑</h3>
            <p class="mt-3">
                <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-danger">
                    Quản lý User
                </a>
            </p>
            <p>
                <a href="${pageContext.request.contextPath}/categories" class="btn btn-primary">
                    Quản lý Danh mục của bạn  
                </a>
            </p>
        </div>
    </div>
</div>

</body>
</html>
