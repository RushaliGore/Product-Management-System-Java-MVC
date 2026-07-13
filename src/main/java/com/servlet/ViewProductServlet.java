package com.servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.ProductBean;
import com.dao.ViewProductDao;

@WebServlet("/view")
public class ViewProductServlet extends HttpServlet
{

	@Override
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		ArrayList al =new ViewProductDao().retrive_productdata();
		req.setAttribute("list", al);
		req.getRequestDispatcher("ViewProduct.jsp").forward(req, res);
	
		
	}
}
