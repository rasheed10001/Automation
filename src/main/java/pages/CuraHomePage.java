package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class CuraHomePage extends BasePage {

    private final By makeAppointmentButton = By.id("btn-make-appointment");
    private final By emailLink = By.linkText("info@katalon.com");

    public CuraHomePage(WebDriver driver) {
        super(driver);
    }

    public CuraLoginPage clickMakeAppointment() {
        click(makeAppointmentButton);
        return new CuraLoginPage(driver);
    }

    public void clickEmailLink() {
        click(emailLink);
    }
}
