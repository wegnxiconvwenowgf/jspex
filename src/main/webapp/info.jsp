<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
id : <%=request.getParameter("id") %><br>
pwd : <%=request.getParameter("pwd") %><br>
</body>
</html>
<!--1. get으로 넘어온 get 값을 parameter로 받는다.-->