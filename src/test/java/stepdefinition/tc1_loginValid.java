package stepdefinition;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.logIn;
import utilities.ReportGenerator;
import utilities.Screenshots;

public class tc1_loginValid extends ReportGenerator
{
	logIn obj;
	WebDriver driver;
	
	@Given("the user is on the login page with valid credentials")
	public void the_user_is_on_the_login_page_with_valid_credentials() 
	{
		driver=hook.driver;
		obj = new logIn(driver);
		obj.clickLogin();
	}
	
	@When("the user enters valid {string} and {string}")
	public void the_user_enters_valid_and(String string, String string2) 
	{
	   obj.enterUsername(string);
	   obj.enterPassword(string2);
	}
	
	@When("clicks the Login button with valid credentials")
	public void clicks_the_Login_button_with_valid_credentials() 
	{
		obj.clickSubmit();
	}
	
	@Then("the system redirect to the home page {string}")
	public void the_system_redirect_to_the_home_page(String s) throws IOException 
	{
		try 
    	{
			 assertTrue(obj.check(s));
			 ReportGenerator.test("LoginValid", LogStatus.PASS, "Passed");
			 Allure.step("LoginValid Passed");
    	} 
    	
    	catch (AssertionError e) 
    	{
			 ReportGenerator.test("LoginValid", LogStatus.FAIL, "Failed");
			 Screenshots.takescreenshot(hook.driver);
			 Allure.addAttachment("LoginValid Failed", e.getMessage());

    	} 
	}

}
