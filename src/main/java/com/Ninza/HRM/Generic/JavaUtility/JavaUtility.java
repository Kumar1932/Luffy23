package com.Ninza.HRM.Generic.JavaUtility;

import java.util.Random;

public class JavaUtility 
{
	public int getRandomNumber()
	{
		Random r=new Random();
		int random = r.nextInt(9000);
		return random;
	}
}
