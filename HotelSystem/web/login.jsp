<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/2
  Time: 下午9:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>酒店管理系统</title>
    <link rel="stylesheet" href="assets/css/login.css">
</head>
<body>
<div class="out">
    <div class="top">
        <p>用户登录</p>
    </div>
    <div class="bottom row">
        <div>
            <img src="assets/img/login.png" alt="" style="width: 100px;height: 100px; margin: 10px;">
        </div>
        <form action="AdminServlet?flag=login" method="post">
            <fieldset style="width: 235px; border: none;">
                <div style="color: rgb(30, 118, 219); width: 250px;">账号：
                    <input type="text" placeholder="请输入账号" name="name">
                </div>
                <div style="color: rgb(30, 118, 219);width: 250px;">密码：
                    <input type="text" placeholder="请输入密码" name="password">
                </div>
                <div style="color: rgb(30, 118, 219);width: 250px;">角色：
                    <select name="" id="" style="width: 170px;height: 20px; border: 2px solid rgb(30, 118,219);">
                        <option value="">超级管理员</option>
                        <option value="">普通用户</option>
                    </select>
                </div>
                <div style="width: 250px;">
                    <input type="submit" value="登录"
                           style="width:180px; color: white; background-color: rgb(30, 118, 219);">

                </div>
                <div style="width: 100px; color:red; font-size:10px ;">
                    <%=request.getAttribute("msg") == null ? "" : request.getAttribute("msg")%>
                </div>
            </fieldset>
        </form>
    </div>
</div>
</body>
</html>