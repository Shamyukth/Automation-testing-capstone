package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class apparelandshoe 
{
	WebDriver driver;
	WebDriverWait wait;
	
	public apparelandshoe(WebDriver driver)
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void clickApparelandshoe() throws InterruptedException
	{
		driver.findElement(By.linkText("Apparel & Shoes")).click();
		Thread.sleep(2000);
	}
	
	public void clickProduct() throws InterruptedException
	{
		driver.findElement(By.linkText("50's Rockabilly Polka Dot Top JR Plus Size")).click();	
		Thread.sleep(2000);
	}
	
	public void clickAddtocart() throws InterruptedException
	{
		driver.findElement(By.id("add-to-cart-button-5")).click();
		Thread.sleep(2000);
	}
	
	public void clickShoppingcart() throws InterruptedException
	{
		driver.findElement(By.partialLinkText("Shopping cart")).click();
		Thread.sleep(2000);
	}
	
	
	
}
