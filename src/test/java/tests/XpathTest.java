package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.CuraHomePage;

public class XpathTest extends BaseTest {

    @Test
    public void makeAppointmentTest() {
        driver.get("https://katalon-demo-cura.herokuapp.com/");

        // The page object owns the locator and Selenium action.
        new CuraHomePage(driver).clickMakeAppointment();
    }
}
