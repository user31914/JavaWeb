<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/2
  Time: 下午1:19
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>酒店管理系统-新增类型</title>
    <link rel="stylesheet" href="assets/css/bootstrap.min.css">
    <link rel="stylesheet" href="assets/css/web.css">
    <style>
        .title {
            margin-top: 20px;
            font-size: 24px;
            text-align: center;
            font-weight: bold;
        }
    </style>
</head>
<body>
<div class="title">
    酒店管理系统-商品类型管理
</div>
<form action="goods?flag=save" method="post">
    <div class="form-group">
        <label for="type">商品类型</label>
        <input type="text" class="form-control" id="type" placeholder="请输入商品类型" name="type">
    </div>
    <button type="submit" class="btn btn-primary">提交</button>
    <button type="reset" class="btn btn-warning">重置</button>
</form>
</body>
</html>
