package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class accessories 
{
	WebDriver driver;
	WebDriverWait wait;
	
	public accessories(WebDriver driver)
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void clickAccessories()
	{
		driver.findElement(By.xpath("//img[@alt=\"Picture for category Accessories\"]")).click();
	}
	
	public void choiceAccessories()
	{
		driver.findElement(By.linkText("TCP Instructor Led Training")).click();
	}
	
	public void addToCartAccessories()
	{
		driver.findElement(By.id("add-to-cart-button-66")).click();
	}
	
}
