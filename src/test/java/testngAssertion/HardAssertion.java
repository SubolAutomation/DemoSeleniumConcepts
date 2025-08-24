package testngAssertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion
{

 @Test
 void test()
 {
	 
	 Assert.assertEquals("abc", "abc");        // passed
	 Assert.assertEquals(123, 123);           // passed
	 Assert.assertEquals(true, true);        // passed   
	 Assert.assertEquals("xyz", 123);       // failed (bcoz one is string and one is integer)
	 
	 Assert.assertNotEquals("abc", "xyz");     // passed
	 Assert.assertNotEquals(123, 123);        // failed
	 
	 
	// this expression expect boolean as a parameter
	   Assert.assertTrue(true);              // passed
	   Assert.assertTrue(false);            // failed
	   Assert.assertTrue(1==2);            // failed
	   Assert.assertTrue(1==1);            // passed
	   Assert.assertFalse(false);         //passed
	   Assert.assertFalse(true);         //failed
	 
	 Assert.assertFalse(1==1);       //failed
	 Assert.assertFalse(1==2);      // passed
	 
	 
	// Now without putting any expression or any condition I want to fail my test method 
	 
	 Assert.fail();
	     
 }
 

}
