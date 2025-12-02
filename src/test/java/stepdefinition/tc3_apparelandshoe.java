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
import pageObject.logIn;
import utilities.ReportGenerator;
import utilities.Screenshots;

public class tc3_apparelandshoe extends ReportGenerator
{
	cartndbilling obj3;
	apparelandshoe obj2;
	WebDriver driver;
	
	@Given("the user is on the Apparel-shoes page")
	public void the_user_is_on_the_Apparel_shoes_page() throws InterruptedException
	{
		driver=hook.driver;
		obj2 = new apparelandshoe(driver);
		obj2.clickApparelandshoe();
		obj3 = new cartndbilling(driver);

	}
	
	@When("the user selects a product and adds it to the cart")
	public void the_user_selects_a_product_and_adds_it_to_the_cart() throws InterruptedException 
	{
		obj2.clickProduct();
		obj2.clickAddtocart();
		obj2.clickShoppingcart();
	}
	
	@When("proceeds to checkout with billing and payment details")
	public void proceeds_to_checkout_with_billing_and_payment_details() throws InterruptedException 
	{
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
	
	@Then("the order is confirmed successfully {string}")
	public void the_order_is_confirmed_successfully(String s) throws IOException 
	{
		try 
    	{
			 assertTrue(obj3.check(s));
			 ReportGenerator.test("Apparelandshoe", LogStatus.PASS, "Passed");
			 Allure.step("Apparelandshoe Passed");
    	} 
    	
    	catch (AssertionError e) 
    	{
			 ReportGenerator.test("Apparelandshoe", LogStatus.FAIL, "Failed");
			 Screenshots.takescreenshot(hook.driver);
			 Allure.addAttachment("Apparelandshoe Failed", e.getMessage());

    	} 
	}
}
