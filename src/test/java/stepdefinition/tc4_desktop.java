package stepdefinition;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.apparelandshoe;
import pageObject.cartndbilling;
import pageObject.computers;
import pageObject.desktop;
import utilities.ReportGenerator;
import utilities.Screenshots;

public class tc4_desktop extends ReportGenerator
{	
	computers obj1;
	desktop obj2;
	cartndbilling obj3;
	WebDriver driver;
	
	@Given("the user is on the Computers page for desktop")
	public void the_user_is_on_the_Computers_page_for_desktop() throws InterruptedException 
	{
		driver=hook.driver;
		obj1 = new computers(driver);
		obj2 = new desktop(driver);
		obj3 = new cartndbilling(driver);
		obj1.clickComputers();
		obj2.clickDesktop();
	}
	
	@When("the user clicks Desktops and adds a product to the cart")
	public void the_user_clicks_Desktops_and_adds_a_product_to_the_cart() throws InterruptedException
	{
		obj2.choiceComputers();
		obj2.addToCartDesktop();
	}

	@When("proceeds to checkout with billing and payment details for desktop")
	public void proceeds_to_checkout_with_billing_and_payment_details_for_desktop() throws InterruptedException 
	{
		Thread.sleep(5000);
		obj3.clickShoppingcart();
		obj3.clickTermsofcondition();
		obj3.clickCheckout();
		obj3.enterUsername("shamaha@gmail.com");
		obj3.enterPassword("admin123");
		obj3.clickSubmit();
		obj3.clickTermsofcondition1();
		obj3.clickCheckout1();
		obj3.clickContinue();
		obj3.clickCheck();
		obj3.clickContinue2();
		obj3.paymentMethod();
		obj3.clickContinue3();
		obj3.clickContinue4();
		obj3.confirmOrder();
	}
	
	@Then("the order is confirmed successfully for desktop {string}")
	public void the_order_is_confirmed_successfully_for_desktop(String s) throws IOException 
	{
		try 
    	{
			 assertTrue(obj3.check(s));
			 ReportGenerator.test("Desktop", LogStatus.PASS, "Passed");
			 Allure.step("Desktop Passed");
    	} 
    	
    	catch (AssertionError e) 
    	{
			 ReportGenerator.test("Desktop", LogStatus.FAIL, "Failed");
			 Screenshots.takescreenshot(hook.driver);
			 Allure.addAttachment("Desktop Failed", e.getMessage());

    	} 
	}

}
