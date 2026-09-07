package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class CuraLoginPage extends BasePage {

    private final By username = By.id("txt-username");
    private final By password = By.id("txt-password");
    private final By loginButton = By.id("btn-login");
    private final By pageHeading = By.tagName("h2");

    public CuraLoginPage(WebDriver driver) {
        super(driver);
    }

    public CuraLoginPage enterUsername(String value) {
        type(username, value);
        return this;
    }

    public CuraLoginPage enterPassword(String value) {
        type(password, value);
        return this;
    }

    public CuraLoginPage clickLogin() {
        click(loginButton);
        return this;
    }

    public String getHeading() {
        return getText(pageHeading);
    }
}
