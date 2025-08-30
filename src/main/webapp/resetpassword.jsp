<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head><title>Đặt lại mật khẩu</title></head>
<body>
    <% String error = request.getParameter("error"); %>
    <% if ("invalid".equals(error)) { %>
        <p style="color:red">Liên kết không hợp lệ hoặc đã hết hạn!</p>
    <% } %>
    <form action="resetpassword" method="post">
        <input type="hidden" name="email" value="${param.email}">
        <input type="hidden" name="token" value="${param.token}">
        <label>Mật khẩu mới:</label><input type="password" name="newPassword" required><br>
        <button type="submit">Đặt lại mật khẩu</button>
    </form>
</body>
</html>