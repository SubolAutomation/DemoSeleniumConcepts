package testngAssertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionDemo
{
	
@Test	
void testTitle()
{
	
	String exp_title= "Opencart";
	String act_title= "Opencart";
	
	//using if-else statement
	if(exp_title.equals(act_title))
	{
		System.out.println("test passed");
	}
	
	else
	{
	  System.out.println("test failed");
	}
	
	
	
	     //using  Assertion
	  Assert.assertEquals(exp_title, act_title);
	
	     if(exp_title.equals(act_title))
	     {
			System.out.println("test passed");
			Assert.assertTrue(true);
		 }
			
		else
		{
		   System.out.println("test failed");
		}
	
	
 }


}
