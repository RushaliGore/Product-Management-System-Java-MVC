package com.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.ProductBean;
import com.dao.AddProductDao;

@WebServlet("/aps")
public class AddProductServlet extends HttpServlet
{
	@Override
  public void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
  {
		ProductBean	pb=new ProductBean();
		pb.setP_code(req.getParameter("pcode"));
		pb.setP_name(req.getParameter("pname"));
		pb.setP_comapny(req.getParameter("pcompany"));
		pb.setP_price(Integer.parseInt(req.getParameter("pprice")));
		pb.setP_qty(Integer.parseInt(req.getParameter("pqty")));
		
		AddProductDao dobj=new AddProductDao();
		int rowCount=dobj.insert_productdata(pb);
		
		if(rowCount>0) {
			req.setAttribute("msg", "Product Data INSERTED Successfully!!!");
			req.getRequestDispatcher("AddProduct.jsp").forward(req, res);
		}
		else
		{
			req.setAttribute("msg", "Product Data NOT INSERTED ");
			req.getRequestDispatcher("AddProduct.jsp").forward(req, res);
		}
	  
  }
}
