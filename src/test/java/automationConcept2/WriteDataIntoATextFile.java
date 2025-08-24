package automationConcept2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteDataIntoATextFile
{

public static void main(String[] args) throws IOException
{
	FileWriter fw  = new FileWriter("G:\\Java Automation\\Test123.txt");
	BufferedWriter bw = new BufferedWriter(fw);	
	bw.write("selenium with java");
	bw.write("selenium with Python");
	bw.write("selenium with C#");
	
	System.out.println("Finished!..");
	bw.close();
		

}

}
