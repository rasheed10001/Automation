package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.W3SchoolsPage;

public class WindowsHandlerTest extends BaseTest {

    @Test
    public void windowHandlerTest() {
        driver.get("https://www.w3schools.com/js/default.asp");

        String originalTitle = driver.getTitle();

        W3SchoolsPage page = new W3SchoolsPage(driver);
        page.clickTryItYourself();
        String newWindowTitle = page.switchToNewWindowAndGetTitle();

        System.out.println("Original title: " + originalTitle);
        System.out.println("New window title: " + newWindowTitle);

        Assert.assertFalse(newWindowTitle.isEmpty());
    }
}
