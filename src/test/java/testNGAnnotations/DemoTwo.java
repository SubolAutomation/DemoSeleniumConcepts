package testNGAnnotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DemoTwo
{
	
@BeforeClass            // @BeforeClass annotated method is executed once before any of the test methods in the current class,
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

@AfterClass             //@AfterClass is executed once after all the test methods in the current class have been executed.
public void tearDown()
{
	System.out.println("tearDown");
}

}
