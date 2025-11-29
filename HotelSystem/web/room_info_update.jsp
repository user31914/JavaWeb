<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/9
  Time: 下午4:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>新增房间</title>
    <link rel="stylesheet" href="assets/css/bootstrap.min.css">
    <link rel="stylesheet" href="assets/css/web.css">
</head>
<%@include file="head.jsp" %>
<body>
<div class="title">
    酒店管理系统-房型管理
</div>
<form action="RoomInfoServlet?flag=update" method="post">
    <div class="form-group">
        <label for="level">房间楼层</label>
        <input type="text" class="form-control" id="level" placeholder="请填写房间楼层" name="level">
    </div>
    <div class="form-group">
        <label for="tid">房间类型</label>
        <select id="tid" name="tid">
            <option value="">--请选择房间类型--</option>
            <c:forEach items="${requestScope.list}" var="roomType">
                <option value="${roomType.id}">${roomType.type}</option>
            </c:forEach>
        </select>
    </div>
    <div class="form-group">
        <label for="roomNum">房间号</label>
        <input type="text" class="form-control" id="roomNum" placeholder="请填写房间号码" name="roomNum">
    </div>
    <div class="form-group">
        <label for="price">房间价格</label>
        <input type="number" class="form-control" id="price" placeholder="请填写房间价格" name="price">
    </div>
    <div class="form-group">
        <label for="deposit">房间押金</label>
        <input type="number" class="form-control" id="deposit" placeholder="请填写房间押金" name="deposit">
    </div>
    <div class="form-group">
        <label for="tel">房间电话</label>
        <input type="text" class="form-control" id="tel" placeholder="请填写房间电话" name="tel">
    </div>
    <div class="form-group">
        <label for="status">房间状态</label>
        <div class="form-control">
            <input type="radio" id="status" name="status" value="1" checked>空
            <input type="radio" id="status1" name="status" value="2">有客
            <input type="radio" id="status2" name="status" value="3">空脏
        </div>
    </div>
    <div class="form-group">
        <label for="remark">备注</label>
        <textarea name="remark" id="remark" class="form-control"></textarea>
    </div>
    <div class="form-group">
        <label for="pic">房间图片</label>
        <input type="file" name="pic" id="pic" placeholder="请上传房间图片">
    </div>
    <button type="submit" class="btn  btn-primary">提交</button>
    <button type="reset" class="btn  btn-warning">重置</button>
</form>
<script src="assets/js/jquery-3.6.4.min.js"></script>
<script>
    $(function () {
        $("#tid").change(function () {
            let v = $(this).val();
            if (v != "") {
                $.ajax({
                    url: "RoomTypeServlet?flag=selectByTid",
                    type: "get",
                    data: {
                        tid: v
                    },
                    dataType: "json",
                    success: function (res) {
                        $("#price").val(res.price)
                        $("#deposit").val(res.deposit)
                    },
                    fail: function () {
                        alert("fail")
                    }

                })
            } else {
                $("#price").val("");
                $("#deposit").val("");
            }
        })
    })
</script>
</body>
</html>

