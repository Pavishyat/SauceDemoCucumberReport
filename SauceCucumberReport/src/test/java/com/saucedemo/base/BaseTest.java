package com.saucedemo.base;
	
	import io.cucumber.testng.AbstractTestNGCucumberTests;
	import io.github.bonigarcia.wdm.WebDriverManager;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;

	public class BaseTest extends AbstractTestNGCucumberTests {
	    
	    public static WebDriver driver;

	    public WebDriver getDriver() {
	        return driver;
	    }
	}


