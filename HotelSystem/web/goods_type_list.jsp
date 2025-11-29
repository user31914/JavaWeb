<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/2
  Time: 上午11:10
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
    <link rel="stylesheet" href="assets/css/web.css">
    <link rel="stylesheet" href="assets/css/bootstrap.min.css">
    <link rel="stylesheet" href="assets/js/jquery-3.6.4.min.js">
    <style>
        .title {
            margin-top: 20px;
            font-size: 24px;
            text-align: center;
            font-weight: bold;
        }
    </style>
</head>
<%@include file="head.jsp" %>
<body>
<div class="title">
    商品管理系统-商品类型管理
</div>
<div class="container">
    <div>
        <a href="goods_type_save.jsp">新增商品类型</a>
        &nbsp;&nbsp;&nbsp;
        <a href="javascript:" id="deleteCheck">删除选中</a>
    </div>
    <form action="goods?flag=deleteCheck" method="post" id="fo">
        <table class="table table-striped table-bordered table-hover table-condensed">
            <tr>
                <td><input type="checkbox" id="checkAll"></td>
                <td>序号</td>
                <td>商品类型</td>
                <td>操作</td>
            </tr>
            <c:forEach items="${list}" var="goodsType" varStatus="vs">
                <tr>
                    <td><input type="checkbox" name="ids" value="${goodsType.id}"></td>
                    <td>${vs.count}
                    </td>
                    <td>${goodsType.typeName}
                    </td>
                    <td><a href="javascript:" onclick="del(${goodsType.id})">删除</a>
                        &nbsp;&nbsp;
                        <a href="goods?flag=preUpdate&id=${goodsType.id}">编辑</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </form>
    <div><a href="index.jsp">返回首页</a></div>
</div>

<script>
    function del(id) {
        if (confirm("确定删除吗")) {
            location.href = "goods?flag=delete&id=" + id;
        }
    }
</script>
<script src="assets/js/jquery-3.6.4.min.js"></script>
<script>
    $(function () {
        $("#checkAll").click(function () {
            let b = $(this).prop("checked");
            $("[type='checkbox']").prop("checked", b);
        })
        $("#deleteCheck").click(function () {
            if (confirm("确定删除吗？")) {
                $("#fo").submit();
            }
        })
    })
</script>
</body>
</html>
