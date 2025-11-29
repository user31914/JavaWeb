<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/3
  Time: 下午2:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.coder.entity.MemberLevel" %>
<html>
<head>
    <title>会员等级管理-修改会员信息</title>
    <link href="${pageContext.request.contextPath }/assets/css/bootstrap.min.css" rel="stylesheet" type="text/css">
    <link href="${pageContext.request.contextPath }/assets/css/web.css" rel="stylesheet" type="text/css">
</head>
<%@include file="head.jsp" %>
<body>
<div class="title">
    会员等级管理-修改会员信息
</div>
<form action="MemberLevelServlet?flag=update" method="post">
    <div class="form-group">
        <label for="id1">会员等级ID</label>
        <input type="text" class="form-control" id="id1" value="${memberLevel.id}" disabled>
        <label for="level">会员等级</label>
        <input type="text" class="form-control" id="level" value="${memberLevel.level}" name="level">

        <label for="low">会员最低消费值</label>
        <input type="text" class="form-control" id="low" value="${memberLevel.low}" name="low">

        <label for="high">会员最高消费值</label>
        <input type="text" class="form-control" id="high" value="${memberLevel.high}" name="high">

        <label for="discount">享受折扣</label>
        <input type="text" class="form-control" id="discount" value="${memberLevel.discount}" name="discount">
        <input type="hidden" class="form-control" value="${memberLevel.id}" name="id">
    </div>
    <button type="submit" class="btn btn-primary">提交</button>
    <button type="reset" class="btn btn-warning">重置</button>
</form>
</body>
</html>

