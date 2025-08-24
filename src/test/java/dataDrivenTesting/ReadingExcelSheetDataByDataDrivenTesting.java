package dataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcelSheetDataByDataDrivenTesting
{

public static void main(String[] args) throws IOException
{
	File file = new File(System.getProperty("user.dir") + "\\testdata\\excelData.xlsx");
    FileInputStream fis = new FileInputStream(file);
    XSSFWorkbook workbook = new XSSFWorkbook(fis);
    XSSFSheet sheet = workbook.getSheet("Login");
    
    int rows = sheet.getLastRowNum();
    short colums = sheet.getRow(0).getLastCellNum();
    
    System.out.println("Total no of Rows:" +rows);
    System.out.println("Total no of column:" +colums);
    
    
    for(int i=0; i<rows; i++)
    {
    	XSSFRow  row = sheet.getRow(i);
    	
    	for(int j=0; j<colums; j++)
    	{
    		XSSFCell cell = row.getCell(j);
    		CellType cellType = cell.getCellType();
    		
    		switch(cellType)
    		{
    		
    		    case STRING:
                System.out.print(cell.getStringCellValue() + "  ");
                break;
                
                case NUMERIC:
                System.out.print(cell.getNumericCellValue() + "  ");
                break;
                
                case BOOLEAN:
                System.out.print(cell.getBooleanCellValue() + "  ");
                break;
                
                default:
                System.out.print("   ");
    		
    		}
    		
    		
    	}
    	
    	System.out.println();
    	workbook.close();    }

   
}

}
