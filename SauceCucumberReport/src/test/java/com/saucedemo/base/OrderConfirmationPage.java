package com.saucedemo.base;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class OrderConfirmationPage { 
		
	
	    private WebDriver driver;

	    // Locators
	    private By completeHeader = By.cssSelector(".complete-header");
	    private By backHomeButton = By.id("back-to-products");
	    private By menuButton = By.id("react-burger-menu-btn");
	    private By logoutLink = By.id("logout_sidebar_link");


	    public OrderConfirmationPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Actions
	    public String getConfirmationMessage() {
	        return driver.findElement(completeHeader).getText();
	    }

	    public LoginPage logout() {
	        driver.findElement(menuButton).click();
	        driver.findElement(logoutLink).click();
	        return new LoginPage(driver); // Return to the Login Page
	    }
	}
