<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/4
  Time: 上午12:03
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>在线支持系统</title>
    <link rel="stylesheet" href="assets/css/support.css">
</head>
<body>

    <div class="out">
        <div class="title">
            在线支持系统
        </div>
        <form action="CheckServlet" method="post" id="fo">
            <div class="f">
                故障系统 &nbsp;&nbsp;
                <select name="os" id="system">
                    <option value="none">请选择</option>
                    <option value="Windows">Windows</option>
                    <option value="macOS">macOS</option>
                    <option value="Linux">Linux</option>
                </select>
            </div>
            <div class="s">
                故障软件 &nbsp;&nbsp;
                <select name="soft" id="app">
                    <option value="none">请选择</option>
                    <option value="浏览器">浏览器</option>
                    <option value="微信">微信</option>
                    <option value="腾讯QQ">腾讯QQ</option>
                    <option value="百度网盘">百度网盘</option>
                    <option value="爱奇艺">爱奇艺</option>
                </select>
            </div>
            <div class="t">
                电子邮箱 &nbsp;&nbsp;&nbsp;<input type="email" name="email" id="email">
            </div>
            <div class="four">
                <input type="submit" id="subtn" value="提交">
            </div>
        </form>
    </div>
</body>

</html>
