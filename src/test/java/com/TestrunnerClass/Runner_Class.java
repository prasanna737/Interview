package com.TestrunnerClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.LocalDate;
import java.time.Period;
public class Runner_Class {
	
	 WebDriver driver;
	    LoginPage loginPage;
	    DashboardPage dashboard;
	    RegisterPatientPage registerPage;
	    ConfirmPage confirmPage;
	    PatientDetailsPage patientPage;
	    VisitPage visitPage;

	    String patientName = "John Doe";
	    String gender = "Male";
	    String day = "01", month = "January", year = "2000";
	    String address = "123 Main St";
	    String phone = "9876543210";

	    @BeforeClass
	    public void setup() {
	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }

	    @Test(priority = 1)
	    public void testFullPatientFlow() throws InterruptedException {
	        loginPage = new LoginPage(driver);
	        loginPage.open();
	        loginPage.login("Admin", "Admin123", ""];  // fill correct locator for location

	        dashboard = new DashboardPage(driver);
	        Assert.assertTrue(dashboard.isAtDashboard(), "Dashboard did not load");

	        dashboard.goToRegisterPatient();

	        registerPage = new RegisterPatientPage(driver);
	        registerPage.fillDemographics(patientName, gender, day, month, year);
	        registerPage.fillContact(address, phone);

	        confirmPage = new ConfirmPage(driver);
	        Assert.assertEquals(confirmPage.getName(), patientName);
	        Assert.assertEquals(confirmPage.getGender(), gender);
	        String expectedDob = day + " " + month + " " + year;
	        Assert.assertEquals(confirmPage.getBirthdate(), expectedDob);
	        Assert.assertEquals(confirmPage.getAddress(), address);
	        Assert.assertEquals(confirmPage.getPhone(), phone);

	        confirmPage.clickConfirm();

	        patientPage = new PatientDetailsPage(driver);
	        int displayedAge = patientPage.getDisplayedAge();
	        // compute expected age
	        LocalDate dob = LocalDate.of(Integer.parseInt(year), 1, Integer.parseInt(day));
	        Period p = Period.between(dob, LocalDate.now());
	        Assert.assertEquals(displayedAge, p.getYears(), "Age is not calculated correctly");

	        patientPage.clickStartVisit();

	        visitPage = new VisitPage(driver);
	        visitPage.confirmVisit();

	        // attachment
	        patientPage.goToAttachmentTab();
	        visitPage.uploadAttachment("/path/to/file.txt");
	        String toast = visitPage.getToastMessage();
	        Assert.assertTrue(toast.contains("success"), "No success toast");

	       

	        patientPage.clickEndVisit();

	        // start visit again
	        patientPage.clickStartVisit();
	        visitPage = new VisitPage(driver);
	        visitPage.goToCaptureVitals();
	        double height = 170.0, weight = 70.0;
	        visitPage.enterVitals(height, weight);
	        double expectedBmi = weight / ((height/100.0)*(height/100.0));
	        double actualBmi = visitPage.getDisplayedBMI();
	        Assert.assertEquals(actualBmi, expectedBmi, 0.1);

	        visitPage.clickSave();
	        visitPage.clickEndVisit();

	        
	        dashboard = new DashboardPage(driver);
	        dashboard.goToMergeVisits();
	        
	        // delete patient
	        patientPage.clickDeletePatient();
	        
	    }

	    @AfterClass
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}

}
