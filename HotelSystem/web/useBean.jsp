<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/10
  Time: 下午4:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<jsp:useBean id="type" class="com.coder.entity.GoodsType" scope="request"/>

<%--<jsp:setProperty name="type" property="id" value="${param.id}"/>--%>
<%--<jsp:setProperty name="type" property="typeName" value="${param.typename}"/>--%>

<%--<jsp:setProperty name="type" property="id" param="id"/>--%>
<%--<jsp:setProperty name="type" property="typeName" param="typename"/>--%>

<jsp:setProperty name="type" property="*"/>
<jsp:getProperty name="type" property="id"/>
<br>
<jsp:getProperty name="type" property="typeName"/>
</body>
</html>
