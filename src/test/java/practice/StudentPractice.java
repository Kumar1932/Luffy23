package practice;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import com.Ninza.HRM.PojoUtility.StudentDetails;
import com.Ninza.HRM.PojoUtility.StudentDetails.Address;
import com.Ninza.HRM.PojoUtility.StudentDetails.Education;

public class StudentPractice {
	
	@Test
	public void test()
	{
		Address add=new Address("", 12345, "");
		Education edu=new Education("10th", "");
		Education edu2=new Education("12th", "");
		List<Education> ledu=new ArrayList<StudentDetails.Education>();
		ledu.add(edu2);
		ledu.add(edu);
		List<String> hobbies=new ArrayList<String>();
		hobbies.add("cricket");
		StudentDetails st=new StudentDetails("", 0, ledu, hobbies, null);
		
	}

}
