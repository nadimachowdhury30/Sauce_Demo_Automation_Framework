package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static hooks.Hooks.driver;
import java.time.Duration;

public class SignUpStep {
	
    
    @Given("the user is on the Home page")
	public void the_user_is_on_the_home_page() {
    	driver.get("https://sauce-demo.myshopify.com/");
  
	}

    @When("the user navigates to the sign up page")
    public void the_user_navigates_to_the_sign_up_page() {
    driver.findElement(By.id("customer_register_link")).click();
    }

	@Then("the Sign Up page should be displayed")
	public void the_sign_up_page_should_be_displayed() {
		Assert.assertTrue(driver.getCurrentUrl().contains("/account/register"),"Sign Up page did not load");
    }

	@And("all required fields should be visible")
	public void all_required_fields_should_be_visible() {
    	 Assert.assertTrue(driver.findElement(By.id("first_name")).isDisplayed());
     Assert.assertTrue(driver.findElement(By.id("last_name")).isDisplayed());
     Assert.assertTrue(driver.findElement(By.id("email")).isDisplayed());
     Assert.assertTrue(driver.findElement(By.id("password")).isDisplayed());
     }

	@Given("the user is on the Sign Up page")
	public void the_user_is_on_the_sign_up_page() throws InterruptedException {
    	driver.get("https://sauce-demo.myshopify.com/account/register");
    }
	
	@When("the user clicks the create button without entering any details")
	public void the_user_clicks_the_create_button_without_entering_any_details() throws InterruptedException {
		WebElement createBtn = driver.findElement(By.xpath("//input[@value='Create']"));
		createBtn.click();
		System.out.println("Clicked Create button");
		Thread.sleep(2000);
	}
    @Then("validation messages should be displayed for all required fields")
	public void validation_messages_should_be_displayed_for_all_required_fields()  {
		 String pageText = driver.findElement(By.tagName("body")).getText().toLowerCase();
		 Assert.assertTrue(pageText.contains("email can't be blank"));
		 Assert.assertTrue(pageText.contains("password can't be blank"));
		}

	@When("the user enters valid first name, last name, email, and password")
	public void the_user_enters_valid_first_name_last_name_email_and_password() {
		driver.findElement(By.id("first_name")).sendKeys("Naad");
        driver.findElement(By.id("last_name")).sendKeys("Chy");
        
        driver.findElement(By.id("email")).sendKeys("chowdhury" + System.currentTimeMillis() + "@test.com");
        driver.findElement(By.id("password")).sendKeys("Automation@1234!");
    }

	@And("the user clicks the {string} button")
	public void the_user_clicks_the_button(String string) {
		driver.findElement(By.xpath("//input[@value='Create']")).click(); 
	}

	@Then("the account should be created successfully")
	public void the_account_should_be_created_successfully() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("My Account")));

		Assert.assertTrue(driver.getPageSource().contains("My Account"), "User is not logged in after account creation."
			);
	}
    
	@And("the user should be redirected to the Account page")
	public void the_user_should_be_redirected_to_the_account_page() {
		Assert.assertTrue(
		        driver.getCurrentUrl().contains("myshopify.com"),
		        "User was not redirected to the homepage after account creation."
		    );
		}

	}




