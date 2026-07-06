package element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownUtils extends BaseActions{

	public DropdownUtils(WebDriver driver) {
		super(driver);
		
	}
	
	public void selectByVisibleText(By element, String value) {
		
		Select select = new Select(wait.visible(element));
		select.selectByVisibleText(value);
		
	}
	
	public void selectByValue(By element, String value) {
			
		Select select = new Select(wait.visible(element));
		select.selectByValue(value);
			
		}
	public void selectByIndex(By element, int index) {
		
		Select select = new Select(wait.visible(element));
		select.selectByIndex(index);
	
}

}
