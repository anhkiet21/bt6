<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Danh sách Video</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<h2>Danh sách Video</h2>

<form action="<c:url value='/videos'/>" method="get">
    <input type="hidden" name="categoryId" value="${categoryId}"/>
    <input type="text" name="keyword" value="${keyword}" placeholder="Tìm kiếm video..."/>
    <button type="submit">Tìm</button>
</form>


<a href="<c:url value='/videos/create?categoryId=${categoryId}'/>">+ Thêm Video</a>
<br/><br/>

<c:if test="${empty videos}">
    <p>Chưa có video nào trong category này.</p>
</c:if>

<c:if test="${not empty videos}">
    <table border="1" cellpadding="8" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th>
                <th>Tên Video</th>
                <th>URL / Link</th>
                <th>Hành động</th>
            </tr>
        </thead>
        <tbody>
        <c:forEach var="v" items="${videos}">
            <tr>
                <td>${v.id}</td>
                <td>${v.name}</td>
                <td>
                    <a href="${v.url}" target="_blank">Xem video</a>
                </td>
                <td>
                    <a href="<c:url value='/videos/update?id=${v.id}'/>">Sửa</a> |
                    <a href="<c:url value='/videos/delete?id=${v.id}'/>"
                       onclick="return confirm('Bạn có chắc muốn xóa video này?');">Xóa</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</c:if>

<br/>
<a href="<c:url value='/categories'/>">Về danh sách Category</a>

</body>
</html>
