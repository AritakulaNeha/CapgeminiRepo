package Com.Gmail.Users.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentTest;

public class UserInterface {
	
	private WebDriver driver;
	private ExtentTest test;
	
	public UserInterface(WebDriver driver, ExtentTest test) {
		this.test = test;
		PageFactory.initElements(driver, this);
	}
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/");
	}
	public WebDriver getdriver() {
		
		return driver;
	}
	public void getUsername(String u) {
		WebElement unm = driver.findElement(By.xpath("//input[@name='userName']"));
		unm.sendKeys(u);
 
	}
	public void getPassword(String pwd) {
		WebElement paswd = driver.findElement(By.xpath("//input[@name='password']"));
		paswd.sendKeys(pwd);
	}
	public void getSubmitButton() {
		WebElement submit = driver.findElement(By.xpath("//input[@name='submit']"));
		submit.click();
	}
}
