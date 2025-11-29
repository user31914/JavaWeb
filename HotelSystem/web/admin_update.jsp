<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/2
  Time: 下午8:53
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.coder.entity.Admin" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>酒店管理系统</title>
    <link href="${pageContext.request.contextPath }/assets/css/bootstrap.min.css" rel="stylesheet" type="text/css">
    <link rel="stylesheet" href="assets/css/web.css">
</head>
<%@include file="head.jsp" %>
<body>
<div class="title">
    酒店管理系统-用户管理
</div>
<form action="AdminServlet?flag=update" method="post">
    <div class="form-group">
        <label for="name">用户名</label>
        <input type="text" class="form-control" id="name" value="${admin.name}" name="name">
    </div>
    <input type="hidden" name="id" value="${admin.id}">
    <button type="submit" class="btn  btn-primary">提交</button>
    <button type="reset" class="btn  btn-warning">重置</button>
</form>
</body>
</html>
