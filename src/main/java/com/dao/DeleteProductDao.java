package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

import com.bean.ProductBean;

public class DeleteProductDao 
{
  //ArrayList<ProductBean>al=new ArrayList<ProductBean>();
  
  public int delete_productdata(ProductBean pb)
  {
	  int rowCount=0;
	  try
	  {
		 Connection con= DBConnect.getCon();
		 PreparedStatement pstmt= con.prepareStatement("delete from products where pcode=?");
		 pstmt.setString(1,pb.getP_code() );
		 rowCount=pstmt.executeUpdate();
		 
	  }
	  catch(Exception e) 
	  {
		  e.printStackTrace();	  
	 }
	  return rowCount;
	 
  }
}
