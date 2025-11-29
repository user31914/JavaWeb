<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/10
  Time: 下午3:46
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>标题</title>
    <style>
        .x {
            padding: 0 30px;
            background-color: #2e6da4;
            color: #fff;
            height: 80px;
            line-height: 80px;
            margin-bottom: 15px;
            display: flex;
            justify-content: space-between;
        }

        .y {
            font-family: 华文行楷;
            font-size: 30px;
        }
    </style>
</head>
<body>
<div class="x">
    <div class="y">酒店管理系统</div>
    <div>欢迎：${admin.name}</div>
</div>
</body>
</html>
