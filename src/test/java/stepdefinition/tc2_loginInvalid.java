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

public class tc2_loginInvalid extends ReportGenerator
{
	
	logIn obj;
	WebDriver driver;

	@Given("the user is on the login page with invalid credentials")
	public void the_user_is_on_the_login_page_with_invalid_credentials() 
	{
		driver=hook.driver;
		obj = new logIn(driver);
	}
	
	@When("the user enters invalid {string} and {string}")
	public void the_user_enters_invalid_and(String username, String password) 
	{
		obj.clickLogin();
		obj.enterUsername(username);
		obj.enterPassword(password);
	}
	
	@When("clicks the Login button with invalid credentials")
	public void clicks_the_Login_button_with_invalid_credentials()
	{
		obj.clickSubmit();
	}
	
	@Then("the system should display an error message {string}")
	public void the_system_should_display_an_error_message(String s) throws IOException 
	{
		try 
    	{
			 assertTrue(obj.check(s));
			 ReportGenerator.test("LoginInvalid", LogStatus.PASS, "Passed");
			 Allure.step("LoginInvalid Passed");
    	} 
    	
    	catch (AssertionError e) 
    	{
			 ReportGenerator.test("LoginInvalid", LogStatus.FAIL, "Failed");
			 Screenshots.takescreenshot(hook.driver);
			 Allure.addAttachment("LoginInvalid Failed", e.getMessage());

    	} 
	}


}
