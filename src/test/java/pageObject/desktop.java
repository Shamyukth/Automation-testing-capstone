package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class desktop 
{
	WebDriver driver;
	WebDriverWait wait;
	
	public desktop(WebDriver driver)
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void clickDesktop() throws InterruptedException
	{
		driver.findElement(By.xpath("//img[@alt=\"Picture for category Desktops\"]")).click();
		Thread.sleep(2000);
	}
	
	public void choiceComputers() throws InterruptedException
	{
		driver.findElement(By.linkText("Build your own cheap computer")).click();
		Thread.sleep(2000);
	}
	
	public void addToCartDesktop() throws InterruptedException
	{
		driver.findElement(By.id("add-to-cart-button-72")).click();
		Thread.sleep(2000);
	}
}
