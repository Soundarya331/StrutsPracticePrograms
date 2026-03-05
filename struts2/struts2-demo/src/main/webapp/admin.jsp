<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin login</title>
</head>
<body>
welcome Admin
<br>
<br>

<s:debug></s:debug>
<h4> User name : <s:property value="username"/></h4> 
<h4> Role :<s:property value="role"/></h4>
<%-- <h4> password :<s:property value="password"/></h4> --%>
</body>
</html>