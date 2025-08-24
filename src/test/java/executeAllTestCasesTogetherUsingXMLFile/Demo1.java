package executeAllTestCasesTogetherUsingXMLFile;

import org.testng.annotations.Test;

public class Demo1 
{
	
@Test(priority=1)	
public void methodA()
{
	System.out.println("java");
}




@Test(priority=2)	
public void methodB()
{
	System.out.println("SQL");
}




@Test(priority=3)	
public void methodC()
{
	System.out.println("Python");
}



}
