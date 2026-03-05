<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
     <%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product cart</title>
</head>
<body>

<h3>Add the items to the cart </h3>

<s:debug></s:debug>
<s:form action="saveProduct">
    <s:textfield name="prodName" label="Product Name"/>
    <s:textfield name="price" label="Price"/>
    <s:submit value="Save"/>
</s:form>
<s:form action="logout">
    <s:submit value="Logout"/>
</s:form>

</body>
</html>