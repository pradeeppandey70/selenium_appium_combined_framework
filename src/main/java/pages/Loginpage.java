package pages;

import org.openqa.selenium.By;

import base.BasePage;

public class Loginpage extends BasePage{
	
	private final By username = By.id("user-name");
	private final By password = By.id("password");
	private final By loginBtn = By.id("login-button");
	private final By loginLogoText = By.id("login_logo");
	
	
	public Loginpage enterUsername(String text) {
		elements.type(username, text);
		return this;
	}
	
	public Loginpage enterPassword(String text) {
		elements.type(password, text);
		return this;
	}
	
	public void clickLoginBtn() {
		elements.click(loginBtn);
	}
	
	public void LoginLogoText() {
		elements.getText(loginLogoText);
	}

}
