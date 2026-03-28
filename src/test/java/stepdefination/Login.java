package stepdefination;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login {
	 static WebDriver driver;

	    @Before
	    public void setup() {
	        System.out.println("App setup");
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }

	    @After
	    public void teardown() {
	        driver.quit();
	    }

	    @Given("user navigates to the login screen")
	    public void user_navigates_to_the_login_screen() {
	        driver.get("https://saucedemo.com/");
	    }

	    @When("user enters valid UN {string}")
	    public void user_enters_valid_un(String UN) {
	        driver.findElement(By.id("user-name")).sendKeys(UN);
	    }

	    @When("user enters valid pwd")
	    public void user_enters_valid_pwd() {
	        driver.findElement(By.id("password")).sendKeys("secret_sauce");
	    }

	    @When("user enters invalid pwd")
	    public void user_enters_invalid_pwd() {
	        driver.findElement(By.id("password")).sendKeys("Ramesh");
	    }

	    @When("user clicks on login button")
	    public void user_clicks_on_login_button() {
	        driver.findElement(By.id("login-button")).click();
	    }

	    @Then("user should be logged in")
	    public void user_should_be_logged_in() {
	        // Example assertion: check if products page is displayed
	        boolean isDisplayed = driver.findElement(By.id("inventory_container")).isDisplayed();
	        System.out.println("Login successful: " + isDisplayed);
	    }

	    @Then("user error message should be shown")
	    public void user_error_message_should_be_shown() {
	        String errorText = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
	        System.out.println("Error message: " + errorText);
	    }

}