package element;

import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public abstract class BaseActions {
	
	protected WebDriver driver;
	protected WaitUtils wait;

	protected BaseActions(WebDriver driver) {
		
		this.driver = driver;
		this.wait = new WaitUtils(driver);
	}

}
