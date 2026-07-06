package element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementActions extends BaseActions{
	
	
	public ElementActions(WebDriver driver) {
		super(driver);
		
	}
	
	public void click(WebElement element) {
		wait.clickable(element).click();
		
	}
	
	public void click(By element) {
		wait.clickable(element).click();
		
	}
	
	public void type(WebElement element, String text) {
		wait.visible(element).sendKeys(text);
	}
	
	public void type(By element, String text) {
		wait.visible(element).sendKeys(text);
	}

	public String getText(By element) {
		return wait.visible(element).getText();
		
	}
}
