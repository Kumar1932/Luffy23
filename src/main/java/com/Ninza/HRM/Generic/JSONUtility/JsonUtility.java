package com.Ninza.HRM.Generic.JSONUtility;

import java.io.IOException;
import java.util.List;

import com.Ninza.HRM.Generic.FileUtility.FileUtility;
import com.jayway.jsonpath.JsonPath;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class JsonUtility 
{	

	public String getDataOnJsonPath(Response res,String jsonXPath)
	{
		List<Object> list = JsonPath.read(res.asString(), jsonXPath);
		return list.get(0).toString();
	}
	
	public boolean verifyDataOnJsonPath(Response res,String jsonXPath,String expectedData)
	{
//		Object actual = JsonPath.read(res.asString(), jsonXPath);
//		if (expectedData.equals(actual.toString())) {
//		    System.out.println(expectedData + " is available====>PASS");
//		    return true;
//		}
//		System.out.println(expectedData + " is not available====>FAIL");
//		return false;
		List<Object> list =JsonPath.read(res.asString(),jsonXPath);
		boolean flag=false;
		for (Object str : list) 
		{
			if(str.toString().equals(expectedData))
			{
				System.out.println(expectedData+" is available====>PASS");
				flag=true;
			}if(flag==false) {
				System.out.println(expectedData+" is not available====>PASS");
			}
		}
		return flag;
	}
//	public boolean VerifyDataFromJsonPath(Response resp,String Xpath,String ExpectedData) {
//
//		List<Object> list = JsonPath.read(resp.asString(), Xpath);
//
//		boolean flag=false;
//
//		for (Object str : list) {
//
//			if(str.equals(ExpectedData)) {
//
//				System.out.println(ExpectedData+" is avaialbale");
//
//				flag=true;
//
//			}if (flag==false) {
//
//				System.out.println(ExpectedData+" is not available");
//
//			}
//
//		}
//
//		return flag;
//
//	}
	
	FileUtility flib=new FileUtility();
	public String getAccessToken() throws IOException
	{
		String client_id = flib.getDataFromPropertyFile("client_id");
		String client_secret = flib.getDataFromPropertyFile("client_secret");
		String grant_type = flib.getDataFromPropertyFile("grant_type");
		String ouathUrl = flib.getDataFromPropertyFile("ouathUrl");
		
		Response res = given()
		     .formParam("client_id", client_id)
		     .formParam("client_secret", client_secret)
		     .formParam("grant_type", grant_type)
		     .when().post(ouathUrl);
		String token = res.jsonPath().get("access_token");
		return token;
		
	}
}
