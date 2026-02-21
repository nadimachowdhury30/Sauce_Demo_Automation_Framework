package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.testng.Assert;
import static hooks.Hooks.driver;

public class LoginSteps {

	@Given("the user is on the home page")
	public void the_user_is_on_the_home_page() {
	    driver.get("https://sauce-demo.myshopify.com/");
	}

	@When("the user clicks on {string}")
	public void the_user_clicks_on(String linkText) {
	    driver.findElement(By.id("customer_login_link")).click();
	}

	@Then("login page should be visible")
	public void login_page_should_be_visible() {
	    Assert.assertTrue(driver.getCurrentUrl().contains("/account/login"));
	}
     
    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        driver.get("https://sauce-demo.myshopify.com/account/login");
    }

	
    @When("the user enters valid login credentials")
    public void the_user_enters_valid_login_credentials() throws InterruptedException {
    	    Thread.sleep(2000);
        driver.findElement(By.id("customer_email")).sendKeys("Nadima123@demo.com");
        driver.findElement(By.id("customer_password")).sendKeys("Automation@123");
    }


    @And("clicks the Sign in button")
    public void clicks_the_sign_in_button() throws InterruptedException {
    	   Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@value='Sign In']")).click();
    }


    @Then("the user should be logged in successfully")
    public void the_user_should_be_logged_in_successfully() throws InterruptedException {
        Thread.sleep(2000);
        String accountName = driver.findElement(By.xpath("//span[@class='customer-name']")).getText();
        Assert.assertEquals(accountName, "QA Tester");
    }


    @Given("the user is logged in")
    public void the_user_is_logged_in() {
        driver.get("https://sauce-demo.myshopify.com/account/login");
        driver.findElement(By.id("customer_email")).sendKeys("Nadima123@demo.com");
        driver.findElement(By.id("customer_password")).sendKeys("Automation@123");
        driver.findElement(By.xpath("//input[@value='Sign In']")).click();
    }


    @When("the user clicks the Logout link")
    public void the_user_clicks_the_logout_link() {
        driver.findElement(By.id("customer_logout_link")).click();
    }


    @Then("the user should be redirected to the login page")
    public void the_user_should_be_redirected_to_the_login_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/account/login"));
    }
}