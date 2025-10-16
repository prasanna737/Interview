package com.POM_Class;

public class ConfirmPage {

	WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//span[@class='given-name']")
    WebElement confirmName;

    @FindBy(xpath = "//span[@class='gender']")
    WebElement confirmGender;

    @FindBy(xpath = "//span[@class='birthdate']")
    WebElement confirmBirthdate;

    @FindBy(xpath = "//span[@class='address']")
    WebElement confirmAddress;

    @FindBy(xpath = "//span[@class='phone']")
    WebElement confirmPhone;

    @FindBy(xpath = "//button[text()='Confirm']")
    WebElement confirmButton;

    public ConfirmPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, 10);
        PageFactory.initElements(driver, this);
    }

    public String getName() { return wait.until(ExpectedConditions.visibilityOf(confirmName)).getText(); }
    public String getGender() { return confirmGender.getText(); }
    public String getBirthdate() { return confirmBirthdate.getText(); }
    public String getAddress() { return confirmAddress.getText(); }
    public String getPhone() { return confirmPhone.getText(); }

    public void clickConfirm() {
        confirmButton.click();
    }
}

	
}
