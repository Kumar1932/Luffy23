package com.HRM.NinzaHRM.Employees;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Ninza.HRM.PojoUtility.EmployeePojo;
import com.Ninza.HRM.PojoUtility.ProjectPojo;
import com.mysql.cj.jdbc.Driver;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateEmployeeTest 
{
	ProjectPojo pojoObj;
	EmployeePojo employeePojo;
	String projectName;
	String username;
	@Test
	public void addEmploye() throws SQLException
	{
		int randomNum=new Random().nextInt(10000);
		projectName="YonkoLuffy"+randomNum;
		pojoObj=new ProjectPojo(projectName, "Kumar", "Created", 0);
		
		Response res=given()
		     .contentType(ContentType.JSON)
		     .body(pojoObj)
	    .when()
	         .post("http://49.249.28.218:8091/addProject");
		res.then().log().all();
		res.then().assertThat().statusCode(201);
		res.then().assertThat().time(Matchers.lessThan(3000L));
		res.then().assertThat().contentType(ContentType.JSON);
		String expMsg="Successfully Added";
		String actMsg = res.jsonPath().get("msg");
		String actProjectName = res.jsonPath().get("projectName");
		
		Assert.assertEquals(expMsg, actMsg);
		Assert.assertEquals(projectName, actProjectName);
		//capture projectId from response body
		String projectId = res.jsonPath().get("projectId");
		
		//creating employee
		username="emperorluffy"+randomNum;
		employeePojo=new EmployeePojo("Test Eng", "05/08/2000", "luffy@gmail.com", "Kumar", 3, "9875678123", projectName, "Automation Tester", username);
		
		Response response=given().contentType(ContentType.JSON)
		       .body(employeePojo)
		       .when().post("http://49.249.28.218:8091/employees");
		response.then().log().all();
		
		response.then().assertThat().statusCode(201);
		response.then().assertThat().time(Matchers.lessThan(3000L));
		//capture employeeId from response body
		String employeeId = response.jsonPath().get("employeeId");
		String expEmpMsg="Employee Added Successfully";
		String actEmpMsg=response.jsonPath().get("msg");
		Assert.assertEquals(actEmpMsg, expEmpMsg);
		
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		Connection conn=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm","root","root");
		Statement stat = conn.createStatement();
		ResultSet result = stat.executeQuery("select * from employee");
		boolean flag = false;
		while(result.next())
		{
			if(result.getString(11).equals(username))
			{
				flag=true;
			}
		}
		conn.close();
		Assert.assertTrue(flag, "employee not in database");
	}
	
	@Test(dependsOnMethods = "addEmploye")
	public void addEmployeWithOutEmail()
	{
	   int randomNum=new Random().nextInt(10000);
       employeePojo=new EmployeePojo("Test Eng", "05/08/2000", "", "Kumar", 3, "9875678123", projectName, "Automation Tester", username+randomNum);
		
		Response response=given().contentType(ContentType.JSON)
		       .body(employeePojo)
		       .when().post("http://49.249.28.218:8091/employees");
		response.then().log().all();
		
		response.then().assertThat().statusCode(500);
		response.then().assertThat().time(Matchers.lessThan(300L));
	}
}
