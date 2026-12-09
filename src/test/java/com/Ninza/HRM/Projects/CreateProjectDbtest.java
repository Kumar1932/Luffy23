package com.Ninza.HRM.Projects;

import java.sql.SQLException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Ninza.HRM.BaseUtility.BaseAPIClass;
import com.Ninza.HRM.EndPointsUtility.IEndpoints;
import com.Ninza.HRM.PojoUtility.ProjectPojo;

import static io.restassured.RestAssured.*;

public class CreateProjectDbtest extends BaseAPIClass
{
	@Test
	public void createProject() throws SQLException
	{
	    String projectName="yonkosudeep1"+jlib.getRandomNumber();
	    String projectId="Violet_PROJ_"+jlib.getRandomNumber();
//	    System.out.println(projectId);
	    dlib.executeNonSelectQuery("insert into project values('"+projectId+"','kumar','18/04/2025','"+projectName+"','Created','0');");
	    
	    boolean flag=dlib.executeSelectQueryAndVerifyData("select * from project", 1, projectId);
	    Assert.assertTrue(flag, "project not in database");
	    
	    ProjectPojo pojo=new ProjectPojo(projectName, "kumarswamy", "Created", 0);
	    given()
	         .spec(reqSpecObj)
	         .body(pojo)
	         .pathParam("projectId", projectId)
	    .when()
	         .put(IEndpoints.updateProject)
	    .then()
	         .assertThat().statusCode(200)
	         .spec(resSpecObj)
	         .log().all();
	    
	    WebDriver driver=new EdgeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get("http://49.249.28.218:8091/");
	    
	    driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign in']")).click();
		
		driver.findElement(By.xpath("//a[text()='Projects']")).click();
//		WebElement searchDD = driver.findElement(By.xpath("//div[@class='table-title']//select[@class='form-control']"));
//		Select s1=new Select(searchDD);
//		s1.selectByVisibleText("Search by Project Name");
		
		driver.findElement(By.xpath("//div[@class='table-title']//input[@type='text']")).sendKeys(projectId);
		boolean verify = driver.findElement(By.xpath("//tbody/tr/td[text()='"+projectId+"']")).isDisplayed();
		Assert.assertEquals(verify, true);
	  
	    driver.quit();  
	}
}
