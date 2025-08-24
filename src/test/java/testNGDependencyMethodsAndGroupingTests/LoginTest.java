package testNGDependencyMethodsAndGroupingTests;

import org.testng.annotations.Test;

public class LoginTest
{

@Test(priority=1, groups= {"sanity"})	
void loginByEmail()
{
  	
	System.out.println("Thsi is login by email.....");
	
}


@Test(priority=2, groups= {"sanity"})	
void loginByFacebook()
{
  	
	System.out.println("Thsi is login by facebook.....");
	
}


@Test(priority=3, groups= {"sanity"})	
void loginBytwitter()
{
  	
	System.out.println("Thsi is login by twitter.....");
	
}


}
