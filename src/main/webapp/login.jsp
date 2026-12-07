<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="/MyWebSite/info" method="get">
	<%Cookie[] cookies = request.getCookies();
	//if(cookie[0].getName()==null){
		
	if(request.getCookies()!=null){
		String id="";
		String pwd="";
		
			for(Cookie c: cookies){
				if(c.getName().equals("id")){
					id=c.getValue();
				}
				if(c.getName().equals("pwd")){
					pwd=c.getValue();
				}
			}
		
	
	%>
		id : 
		<input id=id name=id value=<%=id %>><br>
		pwd : 
		<input id=pwd name=pwd value=<%=pwd%>><br> 
	<%}else
	{%>
		id : 
		<input id=id name=id><br>
		pwd : 
		<input id=pwd name=pwd><br>
	<%} %>
		<input type="checkbox" checked="checked" name=checkbox> id 기억<br>
		<%if(request.getParameter("error")!=null){ %>
		id 또는 pw가 불일치<br>
		<%} %>
		<button> Login </button>
	</form>
</body>
</html>

<!-- 3. 체크막스 생성, 쿠키기억을 위한 체크박스.
	쿠기에서 id와 pwd꺼내오기
 -->
 <!-- 4. 비밀번호 실패시 메시지를 남길것 -->