package com.saucedemo.steps;


	import com.saucedemo.base.BaseTest;
	import io.cucumber.java.en.And;
	import io.cucumber.java.en.Given;
	import io.cucumber.java.en.Then;
	import io.cucumber.java.en.When;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.Assert;

	import java.time.Duration;

	public class CheckoutSteps extends BaseTest {

	    @Given("the user is on the Sauce Demo login page")
	    public void the_user_is_on_the_sauce_demo_login_page() {
	        getDriver().get("https://www.saucedemo.com/");
	        Assert.assertTrue(getDriver().getCurrentUrl().contains("saucedemo.com"));
	    }

	    @When("the user logs in with a standard user account")
	    public void the_user_logs_in_with_a_standard_user_account() {
	        getDriver().findElement(By.id("user-name")).sendKeys("standard_user");
	        getDriver().findElement(By.id("password")).sendKeys("secret_sauce");
	        getDriver().findElement(By.id("login-button")).click();
	    }

	    @And("the user adds the {string} to the cart")
	    public void the_user_adds_the_item_to_the_cart(String itemName) {
	        if (itemName.equals("Sauce Labs Backpack")) {
	            getDriver().findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
	        }
	        WebElement cartBadge = getDriver().findElement(By.className("shopping_cart_badge"));
	        Assert.assertEquals(cartBadge.getText(), "1");
	    }

	    @And("the user navigates to the cart page")
	    public void the_user_navigates_to_the_cart_page() {
	        getDriver().findElement(By.className("shopping_cart_link")).click();
	        Assert.assertTrue(getDriver().getCurrentUrl().contains("cart.html"));
	    }

	    @And("the user proceeds to checkout")
	    public void the_user_proceeds_to_checkout() {
	        getDriver().findElement(By.id("checkout")).click();
	    }

	    @And("the user enters checkout information as {string}, {string}, and {string}")
	    public void the_user_enters_checkout_information(String firstName, String lastName, String zipCode) {
	        getDriver().findElement(By.id("first-name")).sendKeys(firstName);
	        getDriver().findElement(By.id("last-name")).sendKeys(lastName);
	        getDriver().findElement(By.id("postal-code")).sendKeys(zipCode);
	        getDriver().findElement(By.id("continue")).click();
	    }

	    @And("the user finishes the purchase")
	    public void the_user_finishes_the_purchase() {
	        getDriver().findElement(By.id("finish")).click();
	    }

	    @Then("the user should see the checkout complete message")
	    public void the_user_should_see_the_checkout_complete_message() {
	        WebElement completeHeader = getDriver().findElement(By.className("complete-header"));
	        Assert.assertEquals(completeHeader.getText(), "Thank you for your order!");
	    }

	    @And("the user logs out from the application")
	    public void the_user_logs_out_from_the_application() {
	        getDriver().findElement(By.id("react-burger-menu-btn")).click();
	        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
	        WebElement logoutLink = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link")));
	        logoutLink.click();
	    }
	    
	    @And("the user is successfully logged out")
	    public void the_user_is_successfully_logged_out() {
	        Assert.assertTrue(getDriver().findElement(By.id("login-button")).isDisplayed());
	    }
	}

