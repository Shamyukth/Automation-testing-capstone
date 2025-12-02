package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class notebook 
{
	WebDriver driver;
	WebDriverWait wait;
	
	public notebook(WebDriver driver)
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void clickNotebook()
	{
		driver.findElement(By.xpath("//img[@alt=\"Picture for category Notebooks\"]")).click();
	}
	
	public void choiceNotebook()
	{
		driver.findElement(By.linkText("14.1-inch Laptop")).click();
	}
	
	public void addToCartNotebook()
	{
		driver.findElement(By.id("add-to-cart-button-31")).click();
	}
	
}
