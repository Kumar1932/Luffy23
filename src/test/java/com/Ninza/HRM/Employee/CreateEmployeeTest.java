package com.Ninza.HRM.Employee;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.LinkedList;

import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Ninza.HRM.BaseUtility.BaseAPIClass;
import com.Ninza.HRM.EndPointsUtility.IEndpoints;
import com.Ninza.HRM.PojoUtility.EmployeePojo;
import com.Ninza.HRM.PojoUtility.ProjectPojo;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateEmployeeTest extends BaseAPIClass
{	
	EmployeePojo pojoObj;
	String projectName;
	String userName;
	String baseUrl;
	
	@Test
	public void addEmploye() throws SQLException, IOException
	{
		baseUrl=flib.getDataFromPropertyFile("baseUrl");
		int randomNum=jlib.getRandomNumber();
		projectName="YonkoLuffy"+randomNum;
		
		ProjectPojo projectPojo=new ProjectPojo("YonkoLuffy"+randomNum, "kumar", "Created", 0);
		
		Response res=given()
				       .spec(reqSpecObj)
				       .contentType(ContentType.JSON)
		               .body(projectPojo)
		               .when().post(IEndpoints.addProject);
		
		     res.then().assertThat()
		               .statusCode(201)
		               .spec(resSpecObj)
		               .log().all();
		
	    
		String actProjectName = res.jsonPath().get("projectName");
		String projectId = res.jsonPath().get("projectId");
		String msg="Successfully Added";
		
		json.verifyDataOnJsonPath(res, ".msg", msg);
		json.verifyDataOnJsonPath(res, ".projectName", actProjectName);
		
		userName = "emperorluffy"+randomNum;
		pojoObj=new EmployeePojo("Test Eng", "05/08/2000", "luffy@gmail.com", "Kumar", 3, "9875678123", projectName, "Automation Tester", userName);
		
		Response response=given()
							  .spec(reqSpecObj)
						      .body(pojoObj)
						      .when().post(IEndpoints.createEmployee);
		       response.then().assertThat()
		                      .statusCode(201)
		                      .spec(resSpecObj)
		                      .log().all();
		
	
//		String empUsername=response.jsonPath().get("username");
		String employeeId = response.jsonPath().get("employeeId");
		String expMsg="Employee Added Successfully";
		
		json.verifyDataOnJsonPath(response, ".msg", expMsg);
		json.verifyDataOnJsonPath(response, ".username", userName);
//		String actMsg = response.jsonPath().get("msg");
//		Assert.assertEquals(empUsername, userName);
//		Assert.assertEquals(actMsg, expMsg);
		
		boolean flag = dlib.executeSelectQueryAndVerifyData("select * from employee", 11, userName);
		Assert.assertTrue(flag, "employee not in database");
	}
	
	@Test
	public void addEmployeWithOutEmail()
	{
	   userName=jlib.getRandomNumber()+"emperor";
       pojoObj=new EmployeePojo("Test Eng", "05/08/2000", "", "Kumar", 3, "9875678123", projectName, "Automation Tester", userName);
		
		Response response=given()
			   .spec(reqSpecObj)
		       .body(pojoObj)
		       .when().post(IEndpoints.createEmployee);
		response.then().assertThat()
		               .statusCode(500)
		               .spec(resSpecObj)
		               .log().all();
	}
}
