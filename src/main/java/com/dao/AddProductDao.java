package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.bean.ProductBean;

public class AddProductDao {
	
	public int insert_productdata(ProductBean pb) {
		int rowCount=0;
		try {
			
		
		Connection con=DBConnect.getCon();
		PreparedStatement pstmt=con.prepareStatement("insert into products values(?,?,?,?,?)");
		pstmt.setString(1, pb.getP_code());
		pstmt.setString(2, pb.getP_name());
		pstmt.setString(3, pb.getP_comapny());
		pstmt.setInt(4, pb.getP_price());
		pstmt.setInt(5, pb.getP_qty());
		rowCount=pstmt.executeUpdate();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return rowCount;
		
	}

}
