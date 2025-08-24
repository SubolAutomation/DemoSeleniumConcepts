package testngAssertion;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertion
{

//@Test	
void testHardAssertion()
{
	System.out.println("Testing.....");
	System.out.println("Testing.....");
	
	Assert.assertEquals(1, 2);    // hard assertion
	
	System.out.println("Testing.....");
	System.out.println("Testing.....");
	
}


@Test
void testSoftAssertion()
{
    System.out.println("Testing.....");
	System.out.println("Testing.....");
	
	SoftAssert sa= new SoftAssert();
	   sa.assertEquals(1, 2);                 //soft assertion
	
	System.out.println("Testing.....");
	System.out.println("Testing.....");
	
	//Whenever we use soft assertion we need to write one  statement at the end 
	
	 sa.assertAll();    // this method is mandatory
	
}


}
