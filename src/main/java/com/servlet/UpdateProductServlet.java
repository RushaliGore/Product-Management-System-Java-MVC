package com.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.ProductBean;
import com.dao.UpdateproductDao;

@WebServlet("/ups")
public class UpdateProductServlet extends HttpServlet
{
    @Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
	{
    	ProductBean pb=new ProductBean();
       	pb.setP_code(req.getParameter("pname"));
    	pb.setP_qty(Integer.parseInt(req.getParameter("pqty")));
 
    	
    	 UpdateproductDao uobj=new UpdateproductDao();
    	 int rowCount= uobj.update_productquantity(pb);
    	 
    	 if(rowCount>0)
    	 {
    		 req.setAttribute("msg", "Product Record Updated Successfully!!");
    		 req.getRequestDispatcher("UpdateProduct.jsp").forward(req, res);
    	 }
    	 else 
    	 {
    		 req.setAttribute("msg", "Product Record NOT Updated ");
    		 req.getRequestDispatcher("UpdateProduct.jsp").forward(req, res);
         }
    	
    	
    	
    	
	}
}
