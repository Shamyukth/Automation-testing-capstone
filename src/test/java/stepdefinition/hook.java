package stepdefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hook {
    public static WebDriver driver;

    
    @Before
    public void openPage() throws InterruptedException 
    {
        if (driver == null) {
            driver = new EdgeDriver();  
        }
        driver.get("https://demowebshop.tricentis.com");
        Thread.sleep(2000); 
    }

    
    @After
    public void closeDriver() {
        if (driver != null) {
            driver.quit();  
            driver = null;  
        }
    }
}
