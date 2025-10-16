package com.POM_Class;

public class DashboardPage {

	
	WebDriver driver;
    WebDriverWait wait;

    @FindBy(css = "div#home-content") 
    WebElement dashboardArea;

    @FindBy(linkText = "Register a patient")
    WebElement registerPatientLink;

    @FindBy(linkText = "Capture Vitals")
    WebElement captureVitalsLink;

    @FindBy(linkText = "Merge Visits")
    WebElement mergeVisitsLink;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, 10);
        PageFactory.initElements(driver, this);
    }

    public boolean isAtDashboard() {
        return wait.until(ExpectedConditions.visibilityOf(dashboardArea)).isDisplayed();
    }

    public void goToRegisterPatient() {
        registerPatientLink.click();
    }

    public void goToCaptureVitals() {
        captureVitalsLink.click();
    }

    public void goToMergeVisits() {
        mergeVisitsLink.click();
    }
}

}
