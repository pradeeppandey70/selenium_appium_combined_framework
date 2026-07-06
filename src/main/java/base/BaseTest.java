package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;

import drivers.factory.DriverFactory;
import drivers.manager.DriverManager;

public class BaseTest {
	@BeforeMethod
	public void setup() {
		WebDriver driver = DriverFactory.createDriver();
		DriverManager.setDriver(driver);
		driver.get(ConfigReader.get("url"));
	}
	
	public void tearDown() {
		DriverManager.quitDriver();
	}

}
