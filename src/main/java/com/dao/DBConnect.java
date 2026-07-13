package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
	static Connection con=null;
	private DBConnect() {}
	
	
	static
	{
		try
		{
			Class.forName(DBInfo.driver);
			con=DriverManager.getConnection(DBInfo.dbUrl, DBInfo.dbUname, DBInfo.dbPwd);
			System.out.println("DataBase Connected!!");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	
	}
	public static Connection getCon()
	{
		return con;
	}

}
