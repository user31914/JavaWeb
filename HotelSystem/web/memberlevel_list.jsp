<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/3
  Time: 下午2:00
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="java.util.List" %>
<!-- 关键修复：导入List类 -->
<%@ page import="com.coder.entity.MemberLevel" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
<div class="container">
    <div class="title">
        酒店管理系统-会员等级管理
    </div>
    <div><a href="memberlevel_save.jsp">新增会员</a>
        <a href="javascript:" id="deleteCheck">删除选中</a>
    </div>
    <form action="MemberLevelServlet?flag=deleteCheck" method="post" id="f">
        <table class="table table-striped table-bordered table-hover table-condensed">
            <tr>
                <td><input type="checkbox" id="checkAll"></td>
                <td>序号</td>
                <td>会员等级</td>
                <td>等级最低消费</td>
                <td>等级最高消费</td>
                <td>享受折扣</td>
                <td>操作</td>
            </tr>
            <c:forEach items="${requestScope.list}" varStatus="vs" var="memberlevel">
                <tr>
                    <td><input type="checkbox" name="ids" value="${memberlevel.id}"></td>
                    <td>${vs.count}
                    </td>
                    <td>${memberlevel.level}
                    </td>
                    <td>${memberlevel.low}
                    </td>
                    <td>${memberlevel.high}
                    </td>
                    <td>${memberlevel.discount}
                    </td>
                    <td><a href="javascript:;" onclick="del(${memberlevel.id})">删除</a>
                        <a href="MemberLevelServlet?flag=preUpdate&id=${memberlevel.id}">编辑</a></td>
                </tr>
            </c:forEach>

        </table>
    </form>
    <div><a href="index.jsp">返回首页</a></div>
    <script>
        function del(id) {
            if (confirm("确定删除吗？")) {
                location.href = "MemberLevelServlet?flag=delete&id=" + id;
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
                if (confirm("确定删除吗")) {
                    $("#f").submit();
                }
            })

        })
    </script>
</div>
</body>

</html>

