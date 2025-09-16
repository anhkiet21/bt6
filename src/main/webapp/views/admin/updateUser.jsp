<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Cập nhật User</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<h2>Cập nhật User</h2>

<c:if test="${not empty error}">
    <p style="color: red;">${error}</p>
</c:if>

<form action="<c:url value='/admin/updateUser'/>" method="post">
    <input type="hidden" name="id" value="${user.id}"/>

    <table>
        <tr>
            <td><label for="username">Username:</label></td>
            <td><input type="text" id="username" name="username" value="${user.username}" required></td>
        </tr>
        <tr>
            <td><label for="email">Email:</label></td>
            <td><input type="email" id="email" name="email" value="${user.email}" required></td>
        </tr>
        <tr>
            <td><label for="password">Password (để trống nếu không đổi):</label></td>
            <td><input type="password" id="password" name="password"></td>
        </tr>
        <tr>
            <td><label for="role">Role:</label></td>
            <td>
                <select id="role" name="role" required>
                    <option value="USER" <c:if test="${user.role == 'USER'}">selected</c:if>>USER</option>
                    <option value="ADMIN" <c:if test="${user.role == 'ADMIN'}">selected</c:if>>ADMIN</option>
                </select>
            </td>
        </tr>
        <tr>
            <td colspan="2">
                <button type="submit">Cập nhật</button>
                <a href="<c:url value='/admin/users'/>">Quay lại</a>
            </td>
        </tr>
    </table>
</form>

</body>
</html>
