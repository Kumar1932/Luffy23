package com.Ninza.HRM.Generic.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.Ninza.HRM.ConstantPaths.iPathConstants;

public class FileUtility 
{
	public String getDataFromPropertyFile(String key) throws IOException
	{
		FileInputStream fis=new FileInputStream(iPathConstants.filePath);
		Properties p=new Properties();
		p.load(fis);
		String data=p.getProperty(key);
		return data;
	}
}
