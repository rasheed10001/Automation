package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.AlertsPage;

public class AlertsTest extends BaseTest {

    @Test
    public void textboxAlertTest() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        AlertsPage page = new AlertsPage(driver);
        page.openTextboxAlert();
        page.enterTextAndAccept("Hello World");
    }
}
