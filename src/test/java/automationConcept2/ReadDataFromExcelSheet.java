package automationConcept2;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataFromExcelSheet 
{

public static void main(String[] args) throws IOException 
{
	 // In excel sheet rows is started as index value 0 and column is  1	
	// FileInputStream is a class which is used to read the data from a file in the form of bytes.
	// Basic Syntax : FileInputStream   fis =  new FileInputStream("file_path");
		
	    FileInputStream  fis = new FileInputStream(System.getProperty("user.dir")+ "\\testdata\\data.xlsx");                
	    XSSFWorkbook workbook = new XSSFWorkbook(fis);                  
	    XSSFSheet sheet = workbook.getSheet("Login");
	    
	    
	 // Total  No of Rows  from Excel sheet
	    int rows = sheet.getLastRowNum();
	    System.out.println("Total no of rows: "+ rows);
	    
	    
	  //Total  No of  Column from Excel sheet  
		int cols = sheet.getRow(1).getLastCellNum();
		System.out.println("Total no of colums: " + cols);
	    
		
	  
	 // To print a particular String data value from Excel sheet          //sheet.getRow(1);    // 2nd row (index 1) 
	    String value = sheet.getRow(1).getCell(2).getStringCellValue();    //sheet.getRow(0) → First row (header)
		System.out.println(value);                                        // row.getCell(1) → Second column
		
		
	 // To print a particular Boolean data value from Excel sheet     
		Boolean value1 = sheet.getRow(1).getCell(3).getBooleanCellValue();
		System.out.println(value1);
		
		
		
    // To get all the data from the Excel sheet
		
	         for(int i=0; i<=rows;  i++)
	         {
	            XSSFRow  row = sheet.getRow(i);
			  
		         for(int j=0; j<cols; j++)
		        {
		           XSSFCell cell = row.getCell(j);
			  
		        switch(cell.getCellType())
			  {
			     case STRING:  System.out.println(cell.getStringCellValue()); break;
			     case NUMERIC: System.out.println(cell.getNumericCellValue());break;
			     case BOOLEAN: System.out.println(cell.getBooleanCellValue());break;
			  }
			  
	     }
	  	  
		         System.out.println();
			  
    }
		
		

}

}
   