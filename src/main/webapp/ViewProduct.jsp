<%@ page import="java.util.ArrayList" %>
<%@ page import="com.bean.ProductBean" %>
<%@ page import="java.util.Iterator" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>View Products</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, Helvetica, sans-serif;
}

body{
    background:#808080;
    padding:40px;
}

.container{
    width:90%;
    margin:auto;
    background:white;
    padding:30px;
    border-radius:15px;
    border:2px solid black;
    box-shadow:0 15px 35px rgba(0,0,0,0.4);
}

h1{
    text-align:center;
    color:#4B0082;
    margin-bottom:30px;
}

table{
    width:100%;
    border-collapse:collapse;
}

table th{
    background:#4B0082;
    color:white;
    padding:15px;
    font-size:20px;
}

table td{
    text-align:center;
    padding:12px;
    font-size:18px;
}

table,th,td{
    border:1px solid #ccc;
}

tr:nth-child(even){
    background:#f2f2f2;
}

tr:hover{
    background:#e6e6fa;
}

.home{
    text-align:center;
    margin-top:30px;
}

.home a{
    text-decoration:none;
    font-size:22px;
    font-weight:bold;
    color:#4B0082;
}

.home a:hover{
    text-decoration:underline;
}
</style>

</head>

<body>

<div class="container">

<h1>Product Details</h1>

<%
ArrayList<ProductBean> al = (ArrayList<ProductBean>)request.getAttribute("list");

if(al == null || al.isEmpty())
{
%>

<h2 style="text-align:center;color:red;">No Records Found!</h2>

<%
}
else
{
%>

<table>

<tr>
    <th>Product Code</th>
    <th>Product Name</th>
    <th>Company</th>
    <th>Price</th>
    <th>Quantity</th>
</tr>

<%
Iterator<ProductBean> i = al.iterator();

while(i.hasNext())
{
    ProductBean pb = i.next();
%>

<tr>
    <td><%= pb.getP_code() %></td>
    <td><%= pb.getP_name() %></td>
    <td><%= pb.getP_comapny() %></td>
    <td><%= pb.getP_price() %></td>
    <td><%= pb.getP_qty() %></td>
</tr>

<%
}
%>

</table>

<%
}
%>

<div class="home">
    <a href="index.html"> Back to Home</a>
</div>

</div>

</body>
</html>