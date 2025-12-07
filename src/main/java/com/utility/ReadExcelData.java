package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	//for passing the values
	private static String readParticularData(int rowValue, int columnValue) {
		
		String data=null;
		
		try {
			File file=new File("C:\\Users\\Admin\\Downloads\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("Sheet1");
			Row row = sheet.getRow(rowValue);
			Cell cell=row.getCell(columnValue);
			
			DataFormatter dataFormat = new DataFormatter();
			data=dataFormat.formatCellValue(cell);
	
			}
		 catch(Exception e) {
			 e.printStackTrace();
		 }
		return data;
	}
	//creating a new excel sheet and for adding values in it
          private static void writeData() {
        	  
        	  try {
        		File file=new File("C:\\Users\\Admin\\Downloads\\DataDriven_IPT.xlsx");
        		FileInputStream fileInput =new FileInputStream(file);
      			Workbook book = new XSSFWorkbook(fileInput);
      		  //  book.createSheet("IPT2025DEC").createRow(0).createCell(0).setCellValue("Sabari");
      			book.getSheet("IPT2025DEC").createRow(0).createCell(1).setCellValue("Ramkumar");
      			FileOutputStream fileOutput = new FileOutputStream(file);
      			book.write(fileOutput);
      			book.close();
      			
        		  
        		  
				
			} catch (Exception e) {
				e.printStackTrace();
				
			}
          }
          
          //assignment
          
          public static String readData(int rowValue, int columnValue) {
      		
      		String data=null;
      		
      		try {
      			File file=new File("C:\\Users\\Admin\\Downloads\\DataDriven_IPT.xlsx");
      			Workbook book = new XSSFWorkbook(file);
      			Sheet sheet = book.getSheet("Sheet1");
      			Row row = sheet.getRow(rowValue);
      			Cell cell=row.getCell(columnValue);
      			
      			DataFormatter dataFormat = new DataFormatter();
      			 data=dataFormat.formatCellValue(cell);
      	
      			}
      		 catch(Exception e) {
      			 e.printStackTrace(); 
      		 }
      		return data;
      	}
		

           //for getting all the datas
           private static void getAllDatas() {
        	   
        	   try {
        		  File file=new File("C:\\Users\\Admin\\Downloads\\DataDriven_IPT.xlsx");
        		  Workbook book = new XSSFWorkbook(file);
        		  Sheet sheet=book.getSheet("Sheet1");
        	      int lastRowNo=sheet.getLastRowNum();
        	//	  System.out.println(lastRowNo);
        		  short lastCellNum = sheet.getRow(0).getLastCellNum();
           //		  System.out.println(lastCellNum);
        		  
        		  
        		  for (int i = 1; i <= lastRowNo; i++) {
        			  Row row = sheet.getRow(i);
					for (int j = 0; j < lastCellNum; j++) {
						Cell cell=row.getCell(j);
						
						
						
						DataFormatter dataFormat = new DataFormatter();
						String data = dataFormat.formatCellValue(cell);
						System.out.println(data);
					}
				}
        		  
        		   
        	   }catch(Exception e) {
        		   e.printStackTrace();
        	   }
           }
        	   
           

public static void main(String[] args) {
	
	getAllDatas();
	
}
          

}



	
	


