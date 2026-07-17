<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Product Status</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, Helvetica, sans-serif;
}

body{
    margin:0;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
    background:#808080;
}

.container{
    width:500px;
    background:white;
    padding:40px;
    border:2px solid black;
    border-radius:15px;
    box-shadow:0 15px 35px rgba(0,0,0,0.4);
    text-align:center;
}

.message{
    color:#4B0082;
    font-size:28px;
    font-weight:bold;
    margin-bottom:30px;
}

.link{
    display:block;
    font-size:28px;
    font-weight:bold;
    color:black;
    text-decoration:none;
    margin:25px 0;
    transition:all 0.3s ease;
}

.link:hover{
    color:#4B0082;
    text-decoration:underline;
    transform:scale(1.08);
}

.link:active{
    color:#1a237e;
}
</style>

</head>

<body>

<div class="container">

    <div class="message">
        <%
            String data = (String) request.getAttribute("msg");
            
                out.println(data);
            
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