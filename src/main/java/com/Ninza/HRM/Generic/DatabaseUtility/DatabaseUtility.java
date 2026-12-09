package com.Ninza.HRM.Generic.DatabaseUtility;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.Ninza.HRM.Generic.FileUtility.FileUtility;
import com.mysql.cj.jdbc.Driver;

public class DatabaseUtility 
{
	FileUtility flib=new FileUtility();
	Connection conn;
	public void getDbConnection(String url,String username,String password) throws SQLException, IOException
	{
		try {
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
		conn=DriverManager.getConnection(url, username, password);
		}
		catch (Exception e) {
		}
	}
	
	public void getDbConnection() throws SQLException, IOException
	{
		String url=flib.getDataFromPropertyFile("dbUrl");
		String username=flib.getDataFromPropertyFile("dbUsername");
		String password=flib.getDataFromPropertyFile("dbPassword");
		
		try {
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		conn=DriverManager.getConnection(url,username,password);
		}
		catch(Exception e){	
		}
	}
	
	public void closeDbConnection() throws SQLException
	{
		try {
			conn.close();
		}
		catch(Exception e){	
		}
	}
	
	public ResultSet executeSelectQuery(String query)
	{
		ResultSet result=null;
		try {
			Statement stat= conn.createStatement();
			result=stat.executeQuery(query);
		}
		catch (Exception e) {
			
		}
		return result;
	}
	
	public int executeNonSelectQuery(String query)
	{
		int result=0;
		try {
			Statement stat= conn.createStatement();
			result=stat.executeUpdate(query);
		}
		catch (Exception e) {
			
		}
		return result;
	}
	
	public boolean executeSelectQueryAndVerifyData(String query,int colNum, String expectedData) throws SQLException
	{
		boolean flag=false;
		ResultSet result = conn.createStatement().executeQuery(query);
		while(result.next())
		{
			if(result.getString(colNum).equals(expectedData))
			{
				flag=true;
				break;
			}
		}
		if(flag)
		{
			System.out.println(expectedData+" data verified in database table");
			return true;
		}
		else
		{
			System.out.println(expectedData+" data not verified in database table");
			return false;
		}
	}
}
