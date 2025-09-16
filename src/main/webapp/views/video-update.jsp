<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Cập nhật Video</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<h2>Cập nhật Video</h2>

<c:if test="${not empty error}">
    <div style="color:red">${error}</div>
</c:if>

<form action="<c:url value='/videos/update'/>" method="post" enctype="multipart/form-data">
    <input type="hidden" name="id" value="${video.id}"/>

    <div>
        <label>Tên Video:</label>
        <input type="text" name="name" value="${video.name}" required/>
    </div>

    <div>
        <label>Video hiện tại:</label>
        <c:if test="${not empty video.url}">
            <video width="320" height="240" controls>
                <source src="<c:url value='/${video.url}'/>" type="video/mp4"/>
                Your browser does not support the video tag.
            </video>
        </c:if>
    </div>

    <div>
        <label>Thay đổi File Video:</label>
        <input type="file" name="videoFile" accept="video/*"/>
    </div>

    <div>
        <button type="submit">Cập nhật Video</button>
    </div>
</form>

<br/>
<a href="<c:url value='/videos?categoryId=${video.category.id}'/>">Quay lại danh sách video</a>

</body>
</html>
