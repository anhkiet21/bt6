<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Tạo Category</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-lg">
                <div class="card-header bg-success text-white text-center">
                    <h4>Thêm Category</h4>
                </div>
                <div class="card-body">

                    <!-- Hiển thị lỗi -->
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger">${error}</div>
                    </c:if>

                    <!-- Form tạo category -->
                    <form action="${pageContext.request.contextPath}/categories/create" 
                          method="post" 
                          enctype="multipart/form-data">

                        <div class="mb-3">
                            <label class="form-label">Tên Category</label>
                            <input type="text" name="categoryname" class="form-control" required 
                                   placeholder="Nhập tên danh mục">
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Icon</label>
                            <input type="file" name="icon" class="form-control" accept="image/*">
                        </div>

                        <div class="d-grid">
                            <button type="submit" class="btn btn-success">Tạo</button>
                        </div>
                    </form>

                </div>
                <div class="card-footer text-center">
                    <a href="${pageContext.request.contextPath}/categories" class="btn btn-link">Quay lại danh sách</a>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
