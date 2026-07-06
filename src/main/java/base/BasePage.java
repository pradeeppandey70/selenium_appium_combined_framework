package base;

import org.openqa.selenium.WebDriver;

import drivers.manager.DriverManager;
import element.ActionUtils;
import element.AlertActions;
import element.DropdownUtils;
import element.ElementActions;

public abstract class BasePage {
	
	protected WebDriver driver;
	protected ElementActions elements;
	protected DropdownUtils dropdown;
	protected ActionUtils actions;
	protected AlertActions alertActions;
	

	public BasePage() {
		this.driver = DriverManager.getDriver();
		elements = new ElementActions(driver);
		dropdown = new DropdownUtils(driver);
		actions = new ActionUtils(driver);
		alertActions = new AlertActions(driver);
	}
	
	

}
