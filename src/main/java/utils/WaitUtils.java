package utils;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
	private WebDriver driver;
	private static final int TIMEOUT = 15;

	public WaitUtils(WebDriver driver) {
		this.driver = driver;
		
	}
	
	public WebElement visible(WebElement element) {
		return new WebDriverWait(driver,Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.visibilityOf(element));
	}
	
	public WebElement visible(By element) {
		return new WebDriverWait(driver,Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.visibilityOfElementLocated(element));
	}
	
	public WebElement clickable(WebElement element) {
		return new WebDriverWait(driver,Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public WebElement clickable(By element) {
		return new WebDriverWait(driver,Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public WebElement presence(By element) {
		return new WebDriverWait(driver,Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.presenceOfElementLocated(element));
	}
	
	public boolean invisible(WebElement element) {
		return new WebDriverWait(driver,Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.invisibilityOf(element));
	}
	
	public Alert alertPresent() {
		return new WebDriverWait(driver,Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.alertIsPresent());
	}
	
	

}
