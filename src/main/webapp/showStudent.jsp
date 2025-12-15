<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<meta charset="UTF-8">
<title>學生資料</title>

	<style>
		table {
			border-collapse: collapse;
			width: 100%;
			margin-bottom: 20px;
		}
		
		th, td {
			border:1px solid #ddd;
			padding: 8px;
			text-align: left;
		}
		
		th {
			background-color: #f2f2f2;
		}
		
		tr:hover {
			background-color: #f5f5f5;
		}
		
		/* 添加其他樣式，根據需要 */
	</style>

</head>
<body>
	<table>
		<thead>
			<tr>
				<th>學生編號</th>
				<th>姓名</th>
				<th>生日</th>
				<th>性別</th>
				<th>Email</th>
				<th>Email密碼</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var ="student" items = "${studentLists}">
				<tr>
					<td><c:out value="${student.sno}"/></td>
					<td><c:out value="${student.sname}"/></td>
					<td><c:out value="${student.sbday}"/></td>
					<td><c:out value="${student.ssex == 1 ? '男' : '女'}"/></td>
					<td><c:out value="${student.smail}"/></td>
					<td><c:out value="${student.spwd}"/></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>