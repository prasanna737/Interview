package com.POM_Class;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class PatientDetailsPage {
	WebDriver driver;
    WebDriverWait wait;

    @FindBy(css = ".age-display")
    WebElement ageElement;

    @FindBy(linkText = "Start Visit")
    WebElement startVisitLink;

    @FindBy(linkText = "Attachment")
    WebElement attachmentTab;

    @FindBy(linkText = "Recent visit")
    WebElement recentVisitSection;

    @FindBy(linkText = "End Visit")
    WebElement endVisitButton;

    @FindBy(linkText = "Merge Visits")
    WebElement mergeVisitsLink;

    @FindBy(linkText = "Add Past Visit")
    WebElement addPastVisitLink;

    @FindBy(linkText = "Delete Patient")
    WebElement deletePatientLink;

    public PatientDetailsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, 10);
        PageFactory.initElements(driver, this);
    }

    public int getDisplayedAge() {
        String text = wait.until(ExpectedConditions.visibilityOf(ageElement)).getText(); // e.g. “5 years”
        return Integer.parseInt(text.split(" ")[0]);
    }

    public void clickStartVisit() {
        startVisitLink.click();
    }

    public void goToAttachmentTab() {
        attachmentTab.click();
    }

    public void goToRecentVisitSection() {
        recentVisitSection.click();
    }

    public void clickEndVisit() {
        endVisitButton.click();
    }

    public void clickMergeVisits() {
        mergeVisitsLink.click();
    }

    public void clickAddPastVisit() {
        addPastVisitLink.click();
    }

    public void clickDeletePatient() {
        deletePatientLink.click();
    }
}


}
