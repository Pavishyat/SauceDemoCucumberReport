package com.saucedemo.runner;

	import com.saucedemo.base.BaseTest;
	import io.cucumber.testng.CucumberOptions;
	import org.testng.annotations.AfterClass;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.DataProvider;
	import io.github.bonigarcia.wdm.WebDriverManager;
	import org.openqa.selenium.firefox.FirefoxDriver;


	@CucumberOptions(
	    features = "src/test/resources/features/SauceDemoCheckout.feature",
	    glue = "com.saucedemo.steps",
	    plugin = {"pretty", 
	              "html:target/cucumber-reports/cucumber-html-report.html", // HTML Report Path
	              "json:target/cucumber-reports/cucumber.json"},
	    monochrome = true
	)
	public class TestRunner extends BaseTest {

	    @BeforeClass
	    public void setUpBrowser() {
	        WebDriverManager.firefoxdriver().setup();
	        driver = new FirefoxDriver();
	        driver.manage().window().maximize();
	    }

	    @AfterClass
	    public void tearDownBrowser() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}

