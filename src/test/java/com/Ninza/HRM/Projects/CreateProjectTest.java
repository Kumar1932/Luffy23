package com.Ninza.HRM.Projects;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.sql.SQLException;
import java.time.Duration;

import org.hamcrest.Matchers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Ninza.HRM.BaseUtility.BaseAPIClass;
import com.Ninza.HRM.EndPointsUtility.IEndpoints;
import com.Ninza.HRM.PojoUtility.ProjectPojo;

import io.restassured.response.Response;

public class CreateProjectTest extends BaseAPIClass
{

	ProjectPojo pojoObj;
	@Test
	public void addSingleProjectWithCreated() throws SQLException, IOException
	{
		int randomNum=jlib.getRandomNumber();
		String projectName="YonkoLuffy"+randomNum;
		pojoObj=new ProjectPojo(projectName, "Kumar", "Created", 0);
		
		Response res=given()
		     .spec(reqSpecObj)
		     .body(pojoObj)
	    .when()
	         .post(IEndpoints.addProject);
		res.then().assertThat()
		          .statusCode(201)
		          .and()
		          .time(Matchers.lessThan(3000L))
				  .spec(resSpecObj)
				  .log().all();
		String expMsg="Successfully Added";
		
//		json.verifyDataOnJsonPath(res,"$.msg", expMsg);
//		json.verifyDataOnJsonPath(res,"$.projectName", projectName);
		String actMsg = res.jsonPath().get("msg");
		String actProjectName = res.jsonPath().get("projectName");
		
		Assert.assertEquals(expMsg, actMsg);
		Assert.assertEquals(projectName, actProjectName);
				
		boolean flag = dlib.executeSelectQueryAndVerifyData("select * from project", 4, projectName);
		Assert.assertTrue(flag, "project not in database");
		
		
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("http://49.249.28.218:8091/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign in']")).click();
		
		driver.findElement(By.xpath("//a[text()='Projects']")).click();
		WebElement searchDD = driver.findElement(By.xpath("//div[@class='table-title']//select[@class='form-control']"));
		Select s=new Select(searchDD);
		s.selectByVisibleText("Search by Project Name");
		
		driver.findElement(By.xpath("//div[@class='table-title']//input[@type='text']")).sendKeys(projectName);
		boolean verify = driver.findElement(By.xpath("//tbody/tr/td[text()='"+projectName+"']")).isDisplayed();
		Assert.assertEquals(verify, true);
		
		driver.quit();
	}
	
	@Test(dependsOnMethods = "addSingleProjectWithCreated")
	public void addDuplicateProject()
	{
		Response res = given()
		     .spec(reqSpecObj)
		     .body(pojoObj)
	    .when()
	         .post(IEndpoints.addProject);
		res.then().assertThat()
		          .statusCode(409)
		          .time(Matchers.lessThan(1000L))
		          .spec(resSpecObj)
		          .log().all();
		//res.then().
	}
}
