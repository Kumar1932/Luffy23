package com.Ninza.HRM.Generic.ExcelUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.Ninza.HRM.ConstantPaths.iPathConstants;

public class ExcelUtility 
{
	public String getDataFromExcel(String sheetName,int row,int col) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(iPathConstants.excelPath);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetName);
		String data=sh.getRow(row).getCell(col).toString();
		wb.close();
		return data;
		
	}
	
	public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(iPathConstants.excelPath);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetName);
		int rowCount = sh.getLastRowNum();
		wb.close();
		return rowCount;
	}
	
	public int getCellCount(String sheetName,int row) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(iPathConstants.excelPath);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetName);
		int data=sh.getRow(row).getLastCellNum();
		wb.close();
		return data;
	}
	
	public void setDataIntoExcel(String sheetName,int row,int cell,String data) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(iPathConstants.excelPath);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetName);
		sh.getRow(row).createCell(cell).setCellValue(data);
		FileOutputStream fos=new FileOutputStream(iPathConstants.excelPath);
		wb.write(fos);
		wb.close();
	}
	
	public Object[][] getExcelDataInObjectArray(String filePath,String sheetName) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(filePath);
		
		Workbook wb=WorkbookFactory.create(fis);
		int rowCount=wb.getSheet(sheetName).getLastRowNum();
		int cellCount=wb.getSheet(sheetName).getRow(0).getLastCellNum();
		
		Object[][] data= new Object[rowCount][cellCount];
		
		for(int i=1;i<=rowCount;i++)
		{
			for(int j=0;j<cellCount;j++)
			{
				data[i-1][j]=wb.getSheet(sheetName).getRow(i).getCell(j).toString();
			}
		}
		return data;
	}
}
