<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quên Mật Khẩu</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
</head>
<body>
    <div class="container">
        <form action="forgetpassword" method="post">
            <h2>Quên Mật Khẩu</h2>
            <c:if test="${error != null}">
                <h3 class="alert alert-danger">${error}</h3>
            </c:if>
            <c:if test="${message != null}">
                <h3 class="alert alert-success">${message}</h3>
            </c:if>
            <section>
                <label class="input login-input">
                    <div class="input-group">
                        <span class="input-group-addon"><i class="fa fa-envelope"></i></span>
                        <input type="email" placeholder="Email" name="email" class="form-control" required>
                    </div>
                </label>
            </section>
            <section>
                <button type="submit" class="btn btn-primary">Gửi Link Đặt Lại</button>
                <a href="login.jsp" class="btn btn-link">Quay lại đăng nhập</a>
            </section>
        </form>
    </div>
</body>
</html>