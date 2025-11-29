<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/3
  Time: 上午11:41
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>酒店管理系统</title>
    <link href="${pageContext.request.contextPath }/assets/css/login.css" rel="stylesheet"/>

</head>
<body style="background-image: url('assets/img/bg.jpg'); background-size: cover">
<div class="out">
    <div class="top">
        <p>用户登录</p>
    </div>
    <div class="bottom row">
        <div>
            <img src="assets/img/login.png" alt="" style="width: 100px;height: 100px; margin: 10px;">
        </div>
        <fieldset style="width: 235px; border: none;">
            <div style="color: rgb(30, 118, 219); width: 250px; ">账号：
                <input type="text" placeholder="请输入账号" id="name" value="${cookie.nameCookie.value}">
            </div>
            <div style="color: rgb(30, 118, 219);width: 250px;">密码：
                <input type="password" placeholder="请输入密码" id="pwd" value="${cookie.pwdCookie.value}">
            </div>
            <div style="color: rgb(30, 118, 219);width: 250px;">角色：
                <select name="" id="" style="width: 170px;height: 20px; border: 2px solid rgb(30, 118,219);">
                    <option value="">超级管理员</option>
                    <option value="">普通用户</option>
                </select>
            </div>
            <div class="r">
                <input type="checkbox" id="rem">记住我
            </div>
            <div class="bt">
                <input type="button" value="登录" id="btn"
                       style="width:180px; color: white; background-color: rgb(30, 118, 219);">
            </div>
            <div id="result" style="width: 110px; font-size:12px; "></div>
        </fieldset>
    </div>
</div>


<script src="assets/js/jquery-3.6.4.min.js"></script>
<script>
    $(function () {
            $("#btn").click(function () {
                $.ajax({
                    url: "AdminServlet?flag=loginAjax",
                    type: "post",
                    data: {
                        name: $("#name").val(),
                        password: $("#pwd").val(),
                        rem: $("#rem").prop("checked")
                    },
                    dataType: "json",
                    success: function (data) {
                        let v = data.mgs;
                        if (v === "success") {
                            location.href = "index.jsp";
                        } else {
                            $("#result").html("账号或密码错误").css("color", "red");
                        }
                    },
                    error: function () {
                        alert("fail");
                    }
                })
            })
        }
    )
</script>
</body>
</html>
