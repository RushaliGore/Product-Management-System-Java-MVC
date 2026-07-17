package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.bean.ProductBean;

public class UpdateproductDao 
{
  public int update_productquantity(ProductBean pb) {
	  int rowCount=0;
	  try 
	  {
		 Connection con =DBConnect.getCon();
		 PreparedStatement pstmt=con.prepareStatement("update products set  PQTY=? where pcode=?");
		 pstmt.setInt(1, pb.getP_qty());
		 pstmt.setString(2, pb.getP_code());
		 rowCount=pstmt.executeUpdate();
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
	  return rowCount;
  }
	
}
