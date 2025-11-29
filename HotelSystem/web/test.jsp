<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/1
  Time: 下午4:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="assets/css/bootstrap.min.css">
</head>
<body>
<div class="container">
    <table class="table table-striped table-bordered table-hover">
        <% for (int i = 0; i < 10; i++) {
            if (i % 2 == 1) { %>
        <tr>
            <td>AA</td>
        </tr>
        <%} else {%>
        <tr>
            <td>BB</td>
        </tr>
        <%
                }
            }
        %>

    </table>
</div>
</body>
</html>
