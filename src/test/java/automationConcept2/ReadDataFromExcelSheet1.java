package automationConcept2;

//Excel File--->Workbook--->Sheets--->Rows---->Cellls

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataFromExcelSheet1 {

	public static void main(String[] args) throws IOException {
	
	FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+ "\\testdata\\data.xlsx");  
	XSSFWorkbook workbook = new XSSFWorkbook(fis);
	XSSFSheet sheet = workbook.getSheet("Login");
	
	 int rows = sheet.getLastRowNum();
	 System.out.println(rows);
		
	 int  cols = sheet.getRow(0).getLastCellNum();
	 System.out.println(cols);
	 
	 String value = sheet.getRow(0).getCell(3).getStringCellValue();
	 System.out.println(value);
	 
	 
	   for(int i=0; i<=rows; i++)
	 {
		 XSSFRow row = sheet.getRow(i);
				  
		for(int j=0; j<cols; j++)
		{
			XSSFCell cell = row.getCell(j);
			System.out.print(cell.toString()+ "\t");
	    }

		    System.out.println();
     }
	 
	 
	 
	}
	
	
}
