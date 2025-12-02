package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class cartndbilling 
{
	WebDriver driver;
	WebDriverWait wait;
	
	public cartndbilling(WebDriver driver)
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void clickShoppingcart() throws InterruptedException
	{
		driver.findElement(By.partialLinkText("Shopping cart")).click();
		Thread.sleep(2000);
	}
	
	public void clickTermsofcondition()
	{
		driver.findElement(By.xpath("//input[@id='termsofservice']")).click();
	}
	
	public void clickCheckout() throws InterruptedException
	{
		driver.findElement(By.id("checkout")).click();
		Thread.sleep(2000);
	}
	
	public void enterUsername(String s)
	{
		driver.findElement(By.id("Email")).sendKeys(s);
	}
	
	public void enterPassword(String s)
	{
		driver.findElement(By.id("Password")).sendKeys(s);
	}
	
	public void clickSubmit() throws InterruptedException
	{
			driver.findElement(By.xpath("//input[@value='Log in']")).click();
			Thread.sleep(2000);
	}
	
	
	public void clickTermsofcondition1()
	{
		driver.findElement(By.xpath("//input[@id='termsofservice']")).click();
	}
	
	public void clickCheckout1() throws InterruptedException
	{
		driver.findElement(By.id("checkout")).click();
		Thread.sleep(2000);
	}
	
	
	public void clickContinue() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@onclick='Billing.save()']")).click();
		Thread.sleep(2000);
	}
	
	public void clickCheck()
	{
		driver.findElement(By.id("PickUpInStore")).click();
	}
	
	public void clickContinue2() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@onclick='Shipping.save()']")).click();
		Thread.sleep(2000);

	}
	
	public void paymentMethod()
	{
		driver.findElement(By.id("paymentmethod_0")).click();
	}
	
	public void clickContinue3() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@onclick='PaymentMethod.save()']")).click();
		Thread.sleep(2000);

	}
	
	public void clickContinue4() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@onclick='PaymentInfo.save()']")).click();
		Thread.sleep(2000);

	}
	
	public void confirmOrder() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@onclick='ConfirmOrder.save()']")).click();
		Thread.sleep(5000);

	}
	
	public boolean check(String s) 
	{
	    String currentUrl = driver.getCurrentUrl();
	    
	    if (currentUrl.equals("https://demowebshop.tricentis.com/checkout/completed/"))
	        return true;  
	    
	    return false;  
	}
}




