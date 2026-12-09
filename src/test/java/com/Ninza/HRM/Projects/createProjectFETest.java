package com.Ninza.HRM.Projects;

import java.sql.SQLException;
import java.time.Duration;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Ninza.HRM.BaseUtility.BaseAPIClass;
import com.Ninza.HRM.EndPointsUtility.IEndpoints;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class createProjectFETest extends BaseAPIClass
{
	@Test
	public void createProject() throws SQLException
	{
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		
		driver.get("http://49.249.28.218:8091/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign in']")).click();
		
		driver.findElement(By.xpath("//a[text()='Projects']")).click();
		
		driver.findElement(By.xpath("//span[text()='Create Project']")).click();
		
		Set<String> allwh = driver.getWindowHandles();
		for(String wh:allwh)
		{
			driver.switchTo().window(wh);
			if(driver.getTitle().contains("Create Project"))
			{
				break;
			}
		}
		Random r=new Random();
		int randomNum=r.nextInt(10000);
		String projectName="yonkoKumar"+randomNum;
		driver.findElement(By.name("projectName")).sendKeys(projectName);
		driver.findElement(By.name("createdBy")).sendKeys("kumar23");
		WebElement statusDD = driver.findElement(By.xpath("//label[text()='Project Status* ']/..//select"));
		Select s=new Select(statusDD);
		s.selectByVisibleText("Created");
		driver.findElement(By.xpath("//input[@value='Add Project']")).click();
		WebElement searchDD = driver.findElement(By.xpath("//div[@class='table-title']//select[@class='form-control']"));
		Select s1=new Select(searchDD);
		s1.selectByVisibleText("Search by Project Name");
		
		driver.findElement(By.xpath("//div[@class='table-title']//input[@type='text']")).sendKeys(projectName);
		boolean verify = driver.findElement(By.xpath("//tbody/tr/td[text()='"+projectName+"']")).isDisplayed();
		Assert.assertEquals(verify, true);
		WebElement ele=driver.findElement(By.xpath("//tbody/tr/td[1]"));
		//WebElement ele=driver.findElement(RelativeLocator.with(By.xpath("//tbody/tr/td")).below(By.xpath("//th[text()='ProjectId']")));
		String projectId=ele.getText();
		
		driver.quit();
		
		Response res=given()
				.spec(reqSpecObj)
			 .pathParam("projectId", projectId)
		     .get(IEndpoints.getSingleProject);
		
		     res.then().assertThat().statusCode(200)
		     .spec(resSpecObj)
		     .log().all();
		     
		boolean flag = dlib.executeSelectQueryAndVerifyData("select * from project", 4, projectName);
		Assert.assertTrue(flag, "project not in database");	
		
	}
}
