package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class logIn 
{
	WebDriver driver;
	WebDriverWait wait;
	
	public logIn(WebDriver driver)
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void clickLogin()
	{	
		try 
		{
			driver.findElement(By.linkText("Log in")).click();
			Thread.sleep(2000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
	}
	
	public void enterUsername(String username)
	{
		driver.findElement(By.id("Email")).sendKeys(username);
	}
	
	public void enterPassword(String pass)
	{
		driver.findElement(By.id("Password")).sendKeys(pass);
	}
	
	public void clickSubmit()
	{
		try 
		{
			driver.findElement(By.xpath("//input[@value='Log in']")).click();
			Thread.sleep(5000);
		} 
		catch (InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	
	public boolean check(String s) 
	{
	    String currentUrl = driver.getCurrentUrl();
	    
	    if (currentUrl.equals("https://demowebshop.tricentis.com/login"))
	        return false;  
	    
	    return true;  
	}

}
