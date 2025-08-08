package POM;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.*;
import POM.PageObjectClass;
public class HRM_Login_test
{
	public static WebDriver driver;
	@BeforeTest
	public void setUp()
	{
		//EdgeOptions optios=new EdgeOptions();
	//	System.setProperty("Webdriver.edge.driver", "C:\\Users\\live tech\\eclipse-workspace\\Maven_Testng\\Config\\msedgedriver.exe");
		 driver = new ChromeDriver(); 
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
     @Test
	public void Login()
	{
    	
		PageObjectClass obj=new PageObjectClass(driver);
		obj.SetUserName("mdjabi99@gmail.com");
		obj.SetPass("123*");
		obj.Login_Button();
		
	}
     @AfterTest
	public void TearDown() throws InterruptedException
	{
    	 System.out.println(driver.getTitle());
		Thread.sleep(5000);;
		driver.quit();
		
	}
	//138.0.3351.121  
	
	
	
	
}
