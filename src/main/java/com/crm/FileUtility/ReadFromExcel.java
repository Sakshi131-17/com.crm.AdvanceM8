package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {
	public static String singleData(String path,String sheet,int row,int coloumn ) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		org.apache.poi.ss.usermodel.Sheet sh = wb.getSheet(sheet);
		String data = sh.getRow(row).getCell(coloumn).toString();
		return data;
	}	
	
	public static String[][]multipleData(String path,String Login) throws EncryptedDocumentException, IOException{
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		org.apache.poi.ss.usermodel.Sheet sh = wb.getSheet("Login");
		int row = sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		String[][]str = new String[row][colom];
		for(int i = 0;i<10;i++) {
			for(int j = 0;j<2;j++) {
				str[i][j] =sh.getRow(i).getCell(j).toString();
	
			}
			
		}
		return str;

		
		
	}
	
}