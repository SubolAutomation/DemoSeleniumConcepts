package automationConcept2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class ReadDataFromTexttFile {

	public static void main(String[] args) throws FileNotFoundException {
	
	FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+ "\\testdata\\test.txt");
	
	Scanner sc = new Scanner(fis);
	     
      while(sc.hasNextLine()) 
	{
	   System.out.println(sc.nextLine());   
	}
	

	}

}
