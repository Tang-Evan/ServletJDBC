<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<meta charset="UTF-8">
<title>插入&查詢學生資料</title>
</head>
<body>
	<p>請輸入要產生學生資料的筆數：</p>
	<form action="StudentServlet" method = "post">
		<!-- 輸入要生成的學生信息筆數 -->
		<input type= 'number' name = 'numStudents' placeholder = "生成學生筆數" required>
		
		<!-- 提交按鈕 -->
		<input type = 'submit' value = '提交' >
	<br>
	</form>
	<div>
		<c:if test="${not empty results}">${results}</c:if>
	</div>
	<br>
	<form action="StudentSelectServlet" method = "get">
		<input type = 'submit' value = '查詢學生資料' >
	</form>
</body>
</html>