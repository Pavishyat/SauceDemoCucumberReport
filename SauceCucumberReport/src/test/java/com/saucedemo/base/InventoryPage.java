package com.saucedemo.base;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.support.ui.Select;

	import java.util.List;
	import java.util.stream.Collectors;

	public class InventoryPage {
	    private WebDriver driver;

	    // Locators
	    private By productSortDropdown = By.cssSelector(".product_sort_container");
	    private By productItemsNames = By.cssSelector(".inventory_item_name");
	    private By shoppingCartBadge = By.cssSelector(".shopping_cart_link");

	    public InventoryPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Actions
	    public void selectSortOption(String optionText) {
	        Select select = new Select(driver.findElement(productSortDropdown));
	        select.selectByVisibleText(optionText);
	    }

	    public List<String> getProductNames() {
	        return driver.findElements(productItemsNames).stream()
	                .map(e -> e.getText()).collect(Collectors.toList());
	    }
	    
	    // Parallel locate the 'Add to cart' button for a specific product name
	    public void addProductToCart(String productName) {
	        
	        String buttonXpath = String.format("//div[text()='%s']/../../..//button[text()='Add to cart']", productName);
	        driver.findElement(By.xpath(buttonXpath)).click();
	    }
	    
	    public CartPage goToCart() {
	        driver.findElement(shoppingCartBadge).click();
	        return new CartPage(driver); // Chain to Cart Page
	    }
	}
