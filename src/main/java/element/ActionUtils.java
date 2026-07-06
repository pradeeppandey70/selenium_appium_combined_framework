package element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionUtils extends BaseActions{
	
	private final Actions actions;

	public ActionUtils(WebDriver driver) {
		super(driver);
		actions = new Actions(driver);
	}
	
	public void hover(By locator) {
		actions.moveToElement(wait.visible(locator)).perform();
	}

}
