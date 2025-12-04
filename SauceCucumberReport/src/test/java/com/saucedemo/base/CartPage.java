package com.saucedemo.base;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class CartPage {
	    private WebDriver driver;

	    // Locators
	    private By checkoutButton = By.id("checkout");
	    private By continueShoppingButton = By.id("continue-shopping");
	    private By inventoryItem = By.cssSelector(".inventory_item_name");

	    public CartPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Actions
	    public CheckoutInformationPage startCheckout() {
	        driver.findElement(checkoutButton).click();
	        return new CheckoutInformationPage(driver); // Chain to Checkout Info Page
	    }
	    
	    public boolean isProductInCart(String productName) {
	        
	        return driver.findElements(inventoryItem).stream()
	            .anyMatch(element -> element.getText().equals(productName));
	    }
	}

