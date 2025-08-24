package automationConcept2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadDataFromTextFile
{

public static void main(String[] args) throws FileNotFoundException
{
	
	//The File class in Java is used to represent file and directory pathnames.
	//It doesn't read or write the contents of files directly
	//it is used to create, delete, check, or get information about files and directories.
	
		File file = new File("G:\\Java Automation\\test.txt");
		Scanner sc = new Scanner(file);
		String value = sc.nextLine();   // The nextLine() method is used to read an entire line of input including spaces, until a newline is encountered.      
		System.out.println(value);          
		
		
		while(sc.hasNextLine())    // The hasNextLine() method is used  to check whether there is another line of input available to read.
		{
		    System.out.println(sc.nextLine());   
		}
		
		
		boolean status = false;
		if(value.contains("QA Automation"))
		{
			status= true;
			System.out.println(status);
		}

	}

}
