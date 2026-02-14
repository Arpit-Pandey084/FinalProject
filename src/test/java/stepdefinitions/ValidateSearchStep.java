package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



import org.openqa.selenium.By;
public class ValidateSearchStep {
	 public static WebDriver driver;
	
	 @Given("User is on Airbnb homepage")
	 public void user_is_on_homepage() throws InterruptedException
	 {
		 driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.airbnb.com");
		 Thread.sleep(5000);
	 }
	 @When("User enters location {string}")
	 public void users_enters_location(String location) throws InterruptedException
	 {
		 driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]")).sendKeys(location);
		 Thread.sleep(3000);
		 driver.findElement(By.xpath("(//div[@role='option'])[1]")).click();
		 Thread.sleep(3000);
	 }
	 @When("User clicks on search button")
	 public void users_clicks_search() throws InterruptedException
	 {
		 driver.findElement(By.xpath("//div[text()='Search']")).click();
		 Thread.sleep(5000);
	 }
	 @Then("Search results should be displayed")
	 public void verify_results()
	 {
		 System.out.println("Current URL:"+driver.getCurrentUrl());
		 if(driver.getCurrentUrl().contains("New-York"))
		 {
			 System.out.println("Test Passed");
		 }
		 else {
			 System.out.println("Test Failed");
		 }
		 driver.quit();
	 }
	}


