<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Cập nhật Category</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<h2>Cập nhật Category</h2>

<c:if test="${not empty error}">
    <p style="color:red;">${error}</p>
</c:if>

<form action="<c:url value='/categories/update'/>" method="post" enctype="multipart/form-data">
    <input type="hidden" name="id" value="${category.id}"/>

    <label for="categoryname">Tên Category:</label><br/>
    <input type="text" id="categoryname" name="categoryname" value="${category.categoryname}" required/><br/><br/>

    <label>Icon hiện tại:</label><br/>
    <c:if test="${not empty category.icon}">
        <img src="<c:url value='/${category.icon}'/>" alt="icon" width="80" height="80"/><br/>
    </c:if>
    <c:if test="${empty category.icon}">
        <p>Chưa có icon</p>
    </c:if>
    <br/>

    <label for="icon">Chọn icon mới (nếu muốn thay đổi):</label><br/>
    <input type="file" id="icon" name="icon" accept="image/*"/><br/><br/>

    <button type="submit">Cập nhật</button>
    <a href="<c:url value='/categories'/>">Quay lại danh sách</a>
</form>

</body>
</html>
