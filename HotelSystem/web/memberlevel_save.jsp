<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/3
  Time: 下午2:03
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>酒店管理系统-新增会员等级</title>
    <link rel="stylesheet" href="assets/css/bootstrap.min.css">
    <link rel="stylesheet" href="assets/css/web.css">
</head>
<%@include file="head.jsp" %>
<body>
<div class="title">
    酒店管理系统-新增会员等级
</div>
<form action="MemberLevelServlet?flag=save" method="post">
    <div class="form-group">
        <label for="level">会员等级</label>
        <input type="text" class="form-control" id="level" placeholder="请输入会员等级" name="level">

        <label for="low">会员最低消费值</label>
        <input type="text" class="form-control" id="low" placeholder="请输入最低消费" name="low">

        <label for="high">会员最高消费值</label>
        <input type="text" class="form-control" id="high" placeholder="请输入最高消费" name="high">

        <label for="discount">享受折扣</label>
        <input type="text" class="form-control" id="discount" placeholder="请输入享受折扣" name="discount">

    </div>
    <button type="submit" class="btn btn-primary">提交</button>
    <button type="reset" class="btn btn-warning">重置</button>
</form>
</body>
</html>
