<%@ page import="com.coder.entity.GoodsType" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="C" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: huanghua
  Date: 2025/11/5
  Time: 下午3:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <%--    <c:forEach var="s" begin="10" end="30" step="3">--%>
    <%--        ${s}<br>--%>
    <%--    </c:forEach>--%>

    <%-- 循环基本和字符串类型的集合--%>
    <%--    <%--%>
    <%--        int[] arr = {1, 2, 3, 4, 5, 6};--%>
    <%--        request.setAttribute("arr", arr);--%>
    <%--    %>--%>
    <%--    <c:forEach items="${requestScope.arr}" var="s" varStatus="arr">--%>
    <%--        ${arr.count}&nbsp;${s}<br>--%>
    <%--    </c:forEach>--%>

    <%-- 循环引用类型的集合--%>
    <%--    <%--%>
    <%--        List<GoodsType> list = new ArrayList<>();--%>
    <%--        list.add(new GoodsType(1, "数码类"));--%>
    <%--        list.add(new GoodsType(2, "水果类"));--%>
    <%--        list.add(new GoodsType(3, "饮料类"));--%>
    <%--        request.setAttribute("list", list);--%>
    <%--    %>--%>
    <%--    <c:forEach items="${requestScope.list}" varStatus="list" var="goods">--%>
    <%--        ${list.count}&nbsp;${goods.id}&nbsp;${goods.typeName}<br>--%>
    <%--    </c:forEach>--%>

    <%--c:if判断-->
    <%--    <%--%>
    <%--        int x = 11;--%>
    <%--        request.setAttribute("x", x);--%>
    <%--    %>--%>
    <%--    <c:if test="${x%2==0}">--%>
    <%--        是一个偶数--%>
    <%--    </c:if>--%>
    <%--    <c:if test="${x%2==1}">--%>
    <%--        是一个奇数--%>
    <%--    </c:if>--%>
    <%--    <%--%>
    <%--        int age = 12;--%>
    <%--        request.setAttribute("age", age);--%>
    <%--    %>--%>
    <%--    <c:choose>--%>
    <%--        <c:when test="${age<20}">青少年</c:when>--%>
    <%--        <c:when test="${age<35}">青年</c:when>--%>
    <%--        <c:when test="${age<50}">中年</c:when>--%>
    <%--        <c:otherwise> 老年</c:otherwise>--%>
    <%--    </c:choose>--%>

    <%--    <c:redirect url="el1.jsp">--%>
    <%--        <c:param name="email" value="1684603473@qq.com"/>--%>
    <%--    </c:redirect>--%>
    <%--    <a href="<c:url value="index.jsp"/>">菜单选择</a>--%>

    <c:set var="x" value="100"/>
    ${x}
    <%
        GoodsType goodsType = new GoodsType();
        goodsType.setId(1);
        goodsType.setTypeName("海鲜");
        request.setAttribute("goodsType", goodsType);
    %>
    没设置之前<br>
    ${goodsType.typeName}
    设置之后<br>
    <c:set target="${goodsType}" property="typeName" value="酒水"/>
    ${goodsType.typeName}
</head>
<body>
