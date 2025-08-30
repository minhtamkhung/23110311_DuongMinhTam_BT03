<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Thêm danh mục</title>
    <style>
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 5px;
        }
        input[type="text"], input[type="file"] {
            width: 100%;
            padding: 8px;
            margin-bottom: 10px;
        }
        button {
            padding: 10px 15px;
            margin-right: 10px;
        }
    </style>
</head>
<body>
    <h1>Thêm danh mục mới</h1>
    <form action="${pageContext.request.contextPath}/category/add" method="post" enctype="multipart/form-data">
        <div class="form-group">
            <label for="name">Tên danh mục:</label>
            <input type="text" id="name" name="name" placeholder="Nhập tên danh mục" required/>
        </div>
        <div class="form-group">
            <label for="icon">Ảnh biểu tượng:</label>
            <input type="file" id="icon" name="icon" accept="image/*"/>
        </div>
        <button type="submit">Thêm</button>
        <button type="reset">Hủy</button>
        <a href="${pageContext.request.contextPath}/category/list">Quay lại</a>
    </form>
</body>
</html>