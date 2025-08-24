package executeAllTestCasesTogetherUsingXMLFile;

import org.testng.annotations.Test;

public class Demo3
{
	
@Test(priority=7)	
public void methodG()
{
	System.out.println("Selenium");
}

	
	
		
@Test(priority=8)	
public void methodH()
{
   System.out.println("RestAssured");
}

	
	
	

@Test(priority=9)	
public void methodI()
{
   System.out.println("Postman");
}		
	

}
