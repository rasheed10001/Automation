package pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class W3SchoolsPage extends BasePage {

    private final By tryItYourselfLink = By.partialLinkText("Try it Yourself »");

    public W3SchoolsPage(WebDriver driver) {
        super(driver);
    }

    public void clickTryItYourself() {
        click(tryItYourselfLink);
    }

    public String switchToNewWindowAndGetTitle() {
        String originalWindow = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        List<String> windows = new ArrayList<>(handles);

        for (String handle : windows) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        return driver.getTitle();
    }
}
