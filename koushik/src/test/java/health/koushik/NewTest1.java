package health.koushik;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class NewTest1 {
	WebDriver login;
	Properties config;
	Properties ORfile;
  @Test
  public void f() {
	 login.get(config.getProperty("Url"));
	 login.findElement(By.xpath(ORfile.getProperty("Login_Email"))).getText();
	 login.findElement(By.xpath(ORfile.getProperty("Login_password"))).getText();
	 login.findElement(By.xpath(ORfile.getProperty("submit"))).click();
	  
	  
  }
  @BeforeClass
  public void openBrowser() throws IOException {
	  // access propertie file into working environment
	  FileInputStream very = new FileInputStream("D:\\software tester classes\\eclipse practice files\\slenium\\Properties files\\koushik\\src\\main\\java\\config.properties");
	  //create from the memory space in stored from propertie file data
	  config = new Properties();
	  //to store the data in memory space using the keyword is 'load'
	  config.load(very);
	  // access propertie file into working environment
	  FileInputStream good = new FileInputStream("D:\\software tester classes\\eclipse practice files\\slenium\\Properties files\\koushik\\src\\main\\java\\OR.Properties");
	//create from the memory space in stored from propertie file data
	  ORfile = new Properties();
	//to store the data in memory space using the keyword is 'load'
	  ORfile.load(good);
	  //login webbrowser,chrome,ie
	  if(config.getProperty("Browser_login").equals("Firefox"))
	  {
		  login = new FirefoxDriver();
	  }
	  else
	  {
		  System.out.println("Browser not gets open error");
	  }
	  
  }

  @AfterClass
  public void afterClass() {
	  login.close();
  }

}
