package com.POM_Class;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
public class RegisterPatientPage {
	WebDriver driver;
    WebDriverWait wait;

    // Demographics
    @FindBy(name = "givenName")
    WebElement givenName;

    @FindBy(name = "gender")
    WebElement genderSelect;

    @FindBy(name = "birthdateDay")
    WebElement birthDay;

    @FindBy(name = "birthdateMonth")
    WebElement birthMonth;

    @FindBy(name = "birthdateYear")
    WebElement birthYear;

    @FindBy(xpath = "//button[text()='Next']")
    WebElement nextButton;

    // Contact info
    @FindBy(name = "address1")
    WebElement address1;

    @FindBy(name = "phoneNumber")
    WebElement phone;

    @FindBy(xpath = "//button[text()='Next']")
    WebElement nextToConfirm;

    public RegisterPatientPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, 10);
        PageFactory.initElements(driver, this);
    }

    public void fillDemographics(String name, String gender, String day, String month, String year) {
        wait.until(ExpectedConditions.visibilityOf(givenName)).sendKeys(name);
        new Select(genderSelect).selectByVisibleText(gender);
        birthDay.sendKeys(day);
        birthMonth.sendKeys(month);
        birthYear.sendKeys(year);
        nextButton.click();
    }

    public void fillContact(String addr, String phoneNum) {
        wait.until(ExpectedConditions.visibilityOf(address1)).sendKeys(addr);
        phone.sendKeys(phoneNum);
        nextToConfirm.click();
    }
}


}
