package com.POM_Class;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class VisitPage {
	 WebDriver driver;
	    WebDriverWait wait;

	    @FindBy(xpath = "//button[text()='Confirm Visit']")
	    WebElement confirmVisitButton;

	    @FindBy(xpath = "//input[@type='file']")
	    WebElement fileUploadInput;

	    @FindBy(xpath = "//button[text()='Upload']")
	    WebElement uploadButton;

	    @FindBy(css = ".toast-message")
	    WebElement toastMessage;

	    @FindBy(linkText = "Capture Vitals")
	    WebElement captureVitalsLink;

	    @FindBy(name = "height")
	    WebElement heightInput;

	    @FindBy(name = "weight")
	    WebElement weightInput;

	    @FindBy(xpath = "//span[@class='bmi-display']")
	    WebElement bmiDisplay;

	    @FindBy(xpath = "//button[text()='Save']")
	    WebElement saveButton;

	    @FindBy(linkText = "End Visit")
	    WebElement endVisitLink;

	    public VisitPage(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, 10);
	        PageFactory.initElements(driver, this);
	    }

	    public void confirmVisit() {
	        wait.until(ExpectedConditions.elementToBeClickable(confirmVisitButton)).click();
	    }

	    public void uploadAttachment(String filePath) {
	        wait.until(ExpectedConditions.visibilityOf(fileUploadInput)).sendKeys(filePath);
	        uploadButton.click();
	    }

	    public String getToastMessage() {
	        return wait.until(ExpectedConditions.visibilityOf(toastMessage)).getText();
	    }

	    public void goToCaptureVitals() {
	        captureVitalsLink.click();
	    }

	    public void enterVitals(double heightCm, double weightKg) {
	        heightInput.clear();
	        heightInput.sendKeys(String.valueOf(heightCm));
	        weightInput.clear();
	        weightInput.sendKeys(String.valueOf(weightKg));
	    }

	    public double getDisplayedBMI() {
	        String bmiStr = wait.until(ExpectedConditions.visibilityOf(bmiDisplay)).getText();
	        return Double.parseDouble(bmiStr);
	    }

	    public void clickSave() {
	        saveButton.click();
	    }

	    public void clickEndVisit() {
	        endVisitLink.click();
	    }
	}

}
