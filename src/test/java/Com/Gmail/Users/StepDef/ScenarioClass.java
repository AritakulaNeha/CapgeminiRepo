package Com.Gmail.Users.StepDef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;

import Com.Gmail.Users.Pages.UserInteraction3;
import Com.Gmail.Users.Pages.UserInterface;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ScenarioClass {
	WebDriver driver = Hook.driver;
	ExtentTest test = Hook.test;
	UserInteraction3 obj = new UserInteraction3(driver, test);
	@Given("I navigate to login page")
	public void i_navigate_to_login_page() {
		System.out.println("Page opened.......");
		driver.get("https://demo.guru99.com/test/newtours/");

	}
	
	@When("I insert {string} and {string}")
	public void i_insert_and(String string, String string2) {
		obj.getUsername(string);
		obj.getPassword(string2);
	}

	@And("I clicked signin button")
	public void i_clicked_signin_button() {
		obj.getSubmitButton();
	}
	
	@Then("Its navigated to the home page {string}")
	public void its_navigated_to_the_home_page(String expectedResult) {
//		if(expectedResult.equals("Login Successfully")) {
//			System.out.println("Login Successfully");
//			WebElement logintext=driver.findElement(By.xpath("//h3[normalize-space()='Login Successfully']"));
//			Assert.assertEquals(logintext.getText(),"Login Successfully");
//		}else if(expectedResult.equals("Enter your userName and password correct")) {
//			System.out.println("No Login Successfully");
//			WebElement errtext=driver.findElement(By.xpath("//span[normalize-space()='Enter your userName and password correct']"));
//			Assert.assertEquals(errtext.getText(),"Enter your userName and password correct");
//		}	
		
		boolean result = obj.run(expectedResult);
		Assert.assertTrue(result);
		
	}
	
}
