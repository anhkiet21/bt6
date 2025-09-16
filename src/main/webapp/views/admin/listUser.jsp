<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Danh sách User</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<h2>Quản lý User</h2>

<a href="<c:url value='/admin/createUser'/>">+ Thêm User</a>
<br/><br/>

<c:if test="${not empty error}">
    <p style="color: red;">${error}</p>
</c:if>
<c:if test="${not empty message}">
    <p style="color: green;">${message}</p>
</c:if>

<c:if test="${empty users}">
    <p>Chưa có user nào.</p>
</c:if>

<c:if test="${not empty users}">
    <table border="1" cellpadding="8" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th>
                <th>Username</th>
                <th>Email</th>
                <th>Role</th>
                <th>Hành động</th>
            </tr>
        </thead>
        <tbody>
        <c:forEach var="u" items="${users}">
            <tr>
                <td>${u.id}</td>
                <td>${u.username}</td>
                <td>${u.email}</td>
                <td>${u.role}</td>
                <td>
                    <a href="<c:url value='/admin/updateUser?id=${u.id}'/>">Sửa</a> |
                    <a href="<c:url value='/admin/deleteUser?id=${u.id}'/>"
                       onclick="return confirm('Bạn có chắc muốn xóa user này?');">Xóa</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</c:if>

<br/>
<a href="<c:url value='/admin/home'/>">Về trang chủ Admin</a>

</body>
</html>
