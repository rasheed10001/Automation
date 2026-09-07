package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class AlertsPage extends BasePage {

    private final By textboxAlertLink = By.partialLinkText("Alert with Textbox");
    private final By textboxButton = By.id("Textbox");

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    public void openTextboxAlert() {
        click(textboxAlertLink);
        click(textboxButton);
    }

    public void enterTextAndAccept(String text) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
    }
}
