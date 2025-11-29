<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/1
  Time: 下午7:01
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="java.util.List" %>
<!-- 关键修复：导入List类 -->
<%@ page import="com.coder.entity.RoomType" %>
<!-- 替换为实际的RoomType包路径 -->

<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>酒店管理系统</title>
    <link href="${pageContext.request.contextPath }/assets/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath }/assets/css/web.css" rel="stylesheet" type="text/css">
</head>

<body>
<div class="container">
    <div class="title">
        酒店管理系统-房型管理
    </div>
    <div><a href="roomType_save.html">新增房型</a>
        <a href="javascript:" id="deleteCheck">删除选中</a>
    </div>
    <form action="RoomTypeServlet?flag=deleteCheck" method="post" id="f">
        <table class="table table-striped table-bordered table-hover table-condensed">
            <tr>
                <td>序号</td>
                <td>房间类型</td>
                <td>房型单价</td>
                <td>房型押金</td>
                <td>床位数量</td>
                <td>备注</td>
                <td>操作</td>
            </tr>

            <c:forEach items="${requestScope.list}" var="roomType" varStatus="vs">
                <tr>
                    <td><input type="checkbox" name="ids" value="${roomType.id}"></td>
                    <td>${vs.count}</td>
                    <td>${roomType.type}</td>
                    <td>${roomType.price}</td>
                    <td>${roomType.deposit}</td>
                    <td>${roomType.bedNum}</td>
                    <td>${roomType.remark}</td>
                    <td><a href="javascript:;" onclick="del(${roomType.id})">删除</a>
                        <a href="RoomTypeServlet?flag=preUpdate&id=${roomType.id}">编辑</a></td>
                </tr>
            </c:forEach>
        </table>
    </form>
    <div><a href="index.jsp">返回首页</a></div>
    <script>
        function del(id) {
            if (confirm("确定删除吗？")) {
                location.href = "RoomTypeServlet?flag=delete&id=" + id;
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
