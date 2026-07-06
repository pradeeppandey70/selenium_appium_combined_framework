package element;

import org.openqa.selenium.WebDriver;

public class AlertActions extends BaseActions{

	public AlertActions(WebDriver driver) {
		super(driver);
		
	}
	
	public void accept() {
		wait.alertPresent().accept();
	}
	
	public void dismiss() {
		wait.alertPresent().dismiss();
	}
	
	public String getText() {
		return wait.alertPresent().getText();
	}



}
