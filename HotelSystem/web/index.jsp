<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/5
  Time: 下午5:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>酒店管理系统</title>

    <link rel="stylesheet" href="assets/css/index.css"/>

</head>
<body>
<div class="title">酒店管理系统</div>
<div class="loginOut">
    <c:if test="${empty admin}">
        【<a href="login_ajax.jsp">登录</a>】
    </c:if>

    <c:if test="${!empty admin}">
        欢迎：${admin.name} [<a href="login_ajax.jsp">退出</a>]
    </c:if>

</div>
<div class="container">
    <div class="item">
        <img src="assets/img/类别管理.png" alt="类别管理">
        <div>
            <a href="RoomTypeServlet?flag=selectList">房间类型</a>
        </div>
    </div>
    <div class="item">
        <img src="assets/img/商品管理.png" alt="商品管理">
        <div>
            <a href="goods?flag=selectList">商品类型</a>
        </div>
    </div>
    <div class="item">
        <img src="assets/img/用户管理.png" alt="用户管理">
        <div>
            <a href="AdminServlet?flag=selectList">用户管理</a>
        </div>
    </div>
    <div class="item">
        <img src="assets/img/会员等级.png" alt="会员等级">
        <div>
            <a href="MemberLevelServlet?flag=selectList">会员等级</a>
        </div>
    </div>
    <div class="item">
        <img src="assets/img/房间.png" alt="房间信息">
        <div>
            <a href="RoomInfoServlet?flag=selectList">房间信息</a>
        </div>
    </div>
</div>
</body>
</html>
