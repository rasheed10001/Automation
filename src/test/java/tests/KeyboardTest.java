package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.JQuerySelectablePage;

public class KeyboardTest extends BaseTest {

    @Test
    public void selectMultipleItemsTest() {
        driver.get("https://jqueryui.com/selectable/");

        JQuerySelectablePage page = new JQuerySelectablePage(driver);
        page.switchToDemoFrame();
        page.selectItems();
    }
}
