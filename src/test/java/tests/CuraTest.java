package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CuraHomePage;
import pages.CuraLoginPage;
import utils.ScreenshotUtils;

public class CuraTest extends BaseTest {

    private static final String CURA_URL = "https://katalon-demo-cura.herokuapp.com/";

    @Test
    public void makeAppointmentButtonTest() {
        driver.get(CURA_URL);

        CuraHomePage homePage = new CuraHomePage(driver);
        homePage.clickMakeAppointment();
    }

    @Test
    public void loginTest() {
        driver.get(CURA_URL);

        CuraHomePage homePage = new CuraHomePage(driver);
        CuraLoginPage loginPage = homePage.clickMakeAppointment();

        loginPage
            .enterUsername("John Doe")
            .enterPassword("ThisIsNotAPassword")
            .clickLogin();

        Assert.assertEquals(loginPage.getHeading(), "Make Appointment");
    }

    @Test
    public void emailLinkTest() {
        driver.get(CURA_URL);

        CuraHomePage homePage = new CuraHomePage(driver);
        homePage.clickEmailLink();
    }

    @Test
    public void screenshotTest() throws Exception {
        driver.get(CURA_URL);

        CuraHomePage homePage = new CuraHomePage(driver);
        homePage.clickMakeAppointment();

        ScreenshotUtils.takeScreenshot(driver, "./Images/1.jpg");
    }
}
