<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/5
  Time: 下午1:43
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%
    String[] strs = {"a", "b", "c"};
    request.setAttribute("strs", strs);

    List<String> list = new ArrayList<>();
    list.add("aaa");
    request.setAttribute("list", list);
%>
${strs[0]}
${ empty list}

<%= request.getParameter("name")%>
<br>
${param.name}
</body>
</html>
