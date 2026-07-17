package com.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.ProductBean;
import com.dao.DeleteProductDao;

@WebServlet("/dps")
public class DeleteProductServlet extends HttpServlet
{
    @Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
	{
    	ProductBean pb=new ProductBean();
    	pb.setP_code(req.getParameter("pcode"));
    	
    	DeleteProductDao dobj=new DeleteProductDao();
    	int rowCount=dobj.delete_productdata(pb);
    	
    	if(rowCount>0) {
    		req.setAttribute("msg", "Product Record Deleted Successfully!!!");
    		req.getRequestDispatcher("DeleteProduct.jsp").forward(req, res);
    	}
    	else {
    		req.setAttribute("msg", "Product Record NOT Found!!!");
    		req.getRequestDispatcher("DeleteProduct.jsp").forward(req, res);
    	}
    	
    }
}
