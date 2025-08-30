<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<style>
    .topbar {
        background-color: #333;
        overflow: hidden;
        padding: 10px;
    }
    .topbar .list-inline {
        margin: 0;
        padding: 0;
        list-style: none;
    }
    .topbar .list-inline li {
        display: inline-block;
        margin-right: 15px;
    }
    .topbar a {
        color: white;
        text-decoration: none;
    }
    .topbar a:hover {
        color: #ddd;
    }
</style>
<div class="topbar">
    <c:choose>
        <c:when test="${sessionScope.account == null}">
            <ul class="list-inline right-topbar pull-right">
                <li>
                    <a href="${pageContext.request.contextPath}/login">Đăng nhập</a> | 
                    <a href="${pageContext.request.contextPath}/register">Đăng ký</a>
                </li>
                <li><i class="search fa fa-search search-button"></i></li>
            </ul>
        </c:when>
        <c:otherwise>
            <ul class="list-inline right-topbar pull-right">
                <li>
                    <a href="${pageContext.request.contextPath}/member/myaccount">${sessionScope.account.fullName}</a> | 
                    <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
                </li>
                <li><i class="search fa fa-search search-button"></i></li>
            </ul>
        </c:otherwise>
    </c:choose>
</div>