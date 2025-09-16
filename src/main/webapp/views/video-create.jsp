<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Thêm Video</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<h2>Thêm Video</h2>

<c:if test="${not empty error}">
    <div style="color:red">${error}</div>
</c:if>

<form action="<c:url value='/videos/create'/>" method="post" enctype="multipart/form-data">
    <input type="hidden" name="categoryId" value="${categoryId}"/>

    <div>
        <label>Tên Video:</label>
        <input type="text" name="name" required/>
    </div>

    <div>
        <label>File Video:</label>
        <input type="file" name="videoFile" accept="video/mp4" required/>
    </div>

    <div>
        <button type="submit">Tạo Video</button>
    </div>
</form>

<br/>
<a href="<c:url value='/videos?categoryId=${categoryId}'/>">Quay lại danh sách video</a>

</body>
</html>

