<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Delete Product Details</title>
<link rel="stylesheet" href="delete.css">
</head>
<body>
<div class="container">

    <div class="message">
        <%
            String data = (String) request.getAttribute("msg");
            
                out.println(data+"<br><br>");
            
        %>
    </div>

    <a href="product.html" class="link">
        Add Product Details
    </a>

    <a href="delete.html" class="link">
        Delete Product Details
    </a>
    
     <a href="update.html" class="link">
        Update Product Details
    </a>
    <a href="view" class="link">
        View Product Details
    </a>
    
    

</div>

</body>
</html>