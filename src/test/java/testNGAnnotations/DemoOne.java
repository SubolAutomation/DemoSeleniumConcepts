package testNGAnnotations;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoOne
{
	

@BeforeMethod           //@BeforeMethod executed each and every test method     
public void setUp()
{
	System.out.println("SetUp method");
}

@Test
public void sampleTest1()
{
	System.out.println("Sample test one");
	
}

@Test
public void sampleTest2()
{
	System.out.println("Sample test two");
	
}

@Test
public void sampleTest3()
{
	System.out.println("Sample test three");
	
}

@AfterMethod               //@AfterMethod annotated is run after every individual @Test method within the same test class.
public void tearDown()
{
	System.out.println("tearDown");
}

}
