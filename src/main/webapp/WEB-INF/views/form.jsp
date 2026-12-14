<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"></c:set>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	<body>
		<div>
			<h1>Form</h1>
			<form id="frm">
				<input type="text" name="number1"><br>
				<span>+</span><br>
				<input type="text" name="number2"><br>
				<span>+</span><br>
				<input type="text" name="number3"><br>
				<input id="btnPlus" type="button" value="=">
			</form>
		</div>
		
		<script>
			document.getElementById("btnPlus").addEventListener("click", function(){
				let frm = document.getElementById("frm");
				frm.action = '<c:out value="${contextPath}" escapeXml="true"/>/plus';
				frm.method = 'post';
				frm.submit();
			});
		</script>
	</body>
</html>