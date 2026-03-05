<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer log in</title>
</head>
<body>

Welcome Customer!!!!

<h2>Available Products</h2>
<s:debug/>
<s:iterator value="productList">
    <div>
        <h4>Product Id: <s:property value="id"/></h4>
        <h4>Product Name: <s:property value="prodName"/></h4>
        <h4>Product Price: <s:property value="price"/></h4>
        <hr/>
    </div>
</s:iterator>

</body>
</html>