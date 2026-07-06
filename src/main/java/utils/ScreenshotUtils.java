package utils;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import drivers.manager.DriverManager;

public final class ScreenshotUtils {
	private ScreenshotUtils() {
		
	}
	
	public static String capture(String testName) {
		WebDriver driver = DriverManager.getDriver();
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String path = System.getProperty("user.dir") + "/screenshots/" + testName + ".png";
		try {
			FileUtils.copyFile(src, new File(path));
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return path;
		
	}

}
