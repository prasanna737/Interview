package com.Utilities_Class;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BaseClass {
	public static WebDriver driver;
	public static WebDriver getDriver(String value) {

		if (value.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\Apple\\eclipse-workspace\\Cucumber_Demo\\driver\\chromedriver.exe");
			driver = new ChromeDriver();
		}

		else if (value.equalsIgnoreCase("firefox")) {
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\Apple\\eclipse-workspace\\Sep-Mini-Project\\Driver\\chromedriver.exe");
			driver = new ChromeDriver();
		}
		return driver;
		
	}

	public static void getUrl(String a) {
driver.get(a);
	}

	public static void screenShot(String a) throws IOException {

		TakesScreenshot ts = (TakesScreenshot) driver;
		File s = ts.getScreenshotAs(OutputType.FILE);
		File d = new File("C:\\Users\\Apple\\eclipse-workspace\\Sep-Mini-Project\\Screenshot\\" + a + ".png");
		//FileUtils.copyFile(s, d);

	}
	
	public static void inputValue(WebElement a, String b) {
		a.sendKeys(b);

	}
	
	public static void clickOnElement(WebElement webElement) {
clickOnElement(webElement);
	}
	
	
	public static void actionsClass(String actionName, WebElement element) {
		Actions a= new Actions(driver);
		
		if (actionName.equalsIgnoreCase("Clickon")) {
			a.click(element).build().perform();	
		}
		else if (actionName.equalsIgnoreCase("Doubleclick")) {
			a.doubleClick(element).build().perform();	
		}
		else if (actionName.equalsIgnoreCase("Moveto")) {
			a.moveToElement(element).build().perform();			
		}
		
	}

	

}


}
