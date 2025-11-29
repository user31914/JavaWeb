<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/1
  Time: 下午8:20
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>酒店管理系统</title>
    <link rel="stylesheet" href="assets/css/bootstrap.min.css">
    <link rel="stylesheet" href="assets/css/web.css">
</head>
<%@include file="head.jsp" %>
<body>
<div class="title">
    酒店管理系统-房型管理
</div>
<form action="RoomTypeServlet?flag=update" method="post">
    <div class="form-group">
        <label for="type">房间类型</label>
        <input type="text" class="form-control" id="type" value="${roomType.type}" name="type">
    </div>
    <div class="form-group">
        <label for="price">房型单价</label>
        <input type="number" class="form-control" id="price" value="${roomType.price}" name="price">
    </div>
    <div class="form-group">
        <label for="deposit">房型押金</label>
        <input type="number" class="form-control" id="deposit" value="${roomType.deposit}" name="deposit">
    </div>
    <div class="form-group">
        <label for="bedNum">床位数量</label>
        <input type="number" class="form-control" id="bedNum" value="${roomType.bedNum}" name="bedNum">
    </div>
    <div class="form-group">
        <label for="remark">备注</label>
        <textarea name="remark" id="remark" class="form-control">${roomType.remark}</textarea>
    </div>
    <input type="hidden" name="id" value="${roomType.id}">
    <button type="submit" class="btn  btn-primary">提交</button>
    <button type="reset" class="btn  btn-warning">重置</button>
</form>
</body>
</html>


