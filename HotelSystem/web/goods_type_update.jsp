<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/2
  Time: 下午1:58
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.coder.entity.GoodsType" %>
<html>
<head>
    <title>商品管理系统-修改类型</title>
    <link rel="stylesheet" href="assets/css/bootstrap.min.css">
    <link rel="stylesheet" href="assets/css/web.css">
</head>
<%@include file="head.jsp" %>
<body>
<div class="title">
    商品管理系统-商品类型管理
</div>
<form action="goods?flag=update" method="post">
    <div class="form-group">
        <label for="id1">商品ID</label>
        <input type="text" class="form-control" id="id1" value="${goodsType.id}" disabled>
        <label for="type">商品类型</label>
        <input type="text" class="form-control" id="type" value="${goodsType.name}" name="type">
        <input type="hidden" class="form-control" value="${goodsType.id}" name="id">
    </div>
    <button type="submit" class="btn btn-primary">提交</button>
    <button type="reset" class="btn btn-warning">重置</button>
</form>
</body>
</html>
