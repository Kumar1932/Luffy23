package com.Ninza.HRM.BaseUtility;

import java.io.IOException;
import java.sql.SQLException;

import org.junit.BeforeClass;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.Ninza.HRM.Generic.DatabaseUtility.DatabaseUtility;
import com.Ninza.HRM.Generic.ExcelUtility.ExcelUtility;
import com.Ninza.HRM.Generic.FileUtility.FileUtility;
import com.Ninza.HRM.Generic.JSONUtility.JsonUtility;
import com.Ninza.HRM.Generic.JavaUtility.JavaUtility;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseAPIClass 
{
	public static DatabaseUtility dlib=new DatabaseUtility();
	public static ExcelUtility elib=new ExcelUtility();
	public static FileUtility flib=new FileUtility();
	public static JavaUtility jlib=new JavaUtility();
	public static JsonUtility json=new JsonUtility();
	public static RequestSpecification reqSpecObj;
	public static ResponseSpecification resSpecObj;
	
	@BeforeSuite
	public void cofigBS() throws SQLException, IOException
	{
		dlib.getDbConnection();
		System.out.println("==========Connected to DB===========");
		
		RequestSpecBuilder builder=new RequestSpecBuilder();
		
		builder.setContentType(ContentType.JSON);
		builder.setBaseUri(flib.getDataFromPropertyFile("baseUrl"));
		builder.setAuth(RestAssured.oauth2("Your token"));
		reqSpecObj = builder.build();
		
		ResponseSpecBuilder resBuilder=new ResponseSpecBuilder();
		resBuilder.expectContentType(ContentType.JSON);
		resSpecObj = resBuilder.build();
	}
	@AfterSuite
	public void confiAS() throws SQLException
	{
		dlib.closeDbConnection();
		System.out.println("===========Disconnect from DB==========");
		
	}
	
}
