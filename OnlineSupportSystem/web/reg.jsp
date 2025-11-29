<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/4
  Time: 下午2:13
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>注册</title>
     <link rel="stylesheet" href="assets/css/reg.css">
</head>
<body>
     <span style="color: red;">该邮箱未注册,请先注册</span>
    <form action="RegServlet" method="post" style="margin-top: 30px;margin-left: 30px;">
      <div class="out">
          <div>
            姓名：
            <input type="text" name="name" id="name" placeholder="请输入姓名">
        </div>
        <div class="subtn">
            <input type="submit"  id="btn" value="提交">
        </div>
    </form>
      </div>
</body>

</html>
