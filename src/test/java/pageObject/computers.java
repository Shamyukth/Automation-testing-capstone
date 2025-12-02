package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class computers 
{
	WebDriver driver;
	WebDriverWait wait;
	
	public computers(WebDriver driver)
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void clickComputers() throws InterruptedException
	{
		driver.findElement(By.linkText("Computers")).click();
		Thread.sleep(2000);
	}
	
}
