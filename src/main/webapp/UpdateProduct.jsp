<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Product Management</title>

<link rel="stylesheet" href="update.css">

</head>
<body>

<div class="container">

    <div class="message">
        <%
            String data = (String)request.getAttribute("msg");
            if(data != null){
                out.println(data);
            }
        %>
    </div>

    <a href="product.html" class="link">
        Add Product Details
    </a>

    <a href="view" class="link">
        View Product Details
    </a>

    <a href="delete.html" class="link">
        Delete Product Details
    </a>

    <a href="update.html" class="link">
        Update Product Details
    </a>

</div>

</body>
</html>