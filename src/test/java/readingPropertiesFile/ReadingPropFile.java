package readingPropertiesFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadingPropFile {

public static void main(String[] args) throws IOException {

	// create an object of properties class
   Properties prop = new Properties();
   
   //location of properties file
   FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\config.properties");
   
   
  // load the properties file
   prop.load(file);
   
   
   // reading data from properties file
   String url = prop.getProperty("url");
   String browserName = prop.getProperty("browserName");
   String email = prop.getProperty("email");
   String pwd = prop.getProperty("password");
   String orderid = prop.getProperty("orderid");
   String custid = prop.getProperty("customerid");
   
   System.out.println(url);
   System.out.println(browserName);
   System.out.println(email);
   System.out.println(pwd);
   System.out.println(orderid);
   System.out.println(custid);
   
   System.out.println(url+" " +email+"  " +pwd+"  " +orderid+"  " +custid);
   
   

		

	}

}
