<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Danh sách Category</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<h2>Danh sách Category</h2>

<a href="<c:url value='/categories/create'/>">+ Thêm Category</a>
<br/><br/>

<c:if test="${empty categories}">
    <p>Chưa có category nào.</p>
</c:if>

<c:if test="${not empty categories}">
    <table border="1" cellpadding="8" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th>
                <th>Tên Category</th>
                <th>Icon</th>
                <th>Người tạo</th>
                <th>Hành động</th>
            </tr>
        </thead>
        <tbody>
        <c:forEach var="cat" items="${categories}">
            <tr>
                <td>${cat.id}</td>
                <td>${cat.categoryname}</td>
                <td>
                    <c:if test="${not empty cat.icon}">
                        <img src="<c:url value='/${cat.icon}'/>" alt="icon" width="50" height="50"/>
                    </c:if>
                </td>
                <td>${cat.user.username}</td>
                <td>
				    <a href="<c:url value='/categories/update?id=${cat.id}'/>">Sửa</a> |
				    <a href="<c:url value='/categories/delete?id=${cat.id}'/>"
				       onclick="return confirm('Bạn có chắc muốn xóa category này?');">Xóa</a> |
				    <a href="<c:url value='/videos?categoryId=${cat.id}'/>">Xem Video</a>
				</td>

            </tr>
        </c:forEach>
        </tbody>
    </table>
</c:if>

<br/>
<a href="<c:url value='/user/home'/>">Về trang chủ</a>

</body>
</html>
