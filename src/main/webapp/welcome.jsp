<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="sys.dto.StudentDTO"%>    
<% StudentDTO studentDTO = (StudentDTO) session.getAttribute("studentDTO");%>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome</title>
</head>
<body>
 Welcome <%= studentDTO.getFirstName() %>
</body>
</html>