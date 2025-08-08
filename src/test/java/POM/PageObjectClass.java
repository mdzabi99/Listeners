package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageObjectClass {

   public static WebDriver driver;
   

   public PageObjectClass(WebDriver driver) {
 		this.driver=driver;
	  // PageFactory.initElements(driver, this);
 	}

      
//
	By user_webElement =By.xpath("//input[@id='email']");
      By pass_WebElement =By.cssSelector("input#pass");
      By login_WebElement = By.xpath("//button");
////     
   
//   @FindBy(xpath="//input[@id='email']") WebElement user_webElement;
//    @FindBy(id="pass") WebElement pass_WebElement;
//    @FindBy(xpath = "//button") WebElement login_WebElement;
	public void SetUserName(String user)
      {
    	driver.findElement(user_webElement).sendKeys(user);
		//user_webElement.sendKeys(user);
      }
      
      public void SetPass(String pass)
      {
    	driver.findElement(pass_WebElement).sendKeys(pass);
    	//pass_WebElement.sendKeys(pass);
      } 
      
      public void Login_Button()
      {
    WebElement button=	driver.findElement(login_WebElement);
    button.click();
    //login_WebElement.click();
    
      } 
      
}
