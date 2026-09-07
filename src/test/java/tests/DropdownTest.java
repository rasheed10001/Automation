package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HyrDropdownPage;

public class DropdownTest extends BaseTest {

    @Test
    public void dropdownTest() {
        driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");

        HyrDropdownPage page = new HyrDropdownPage(driver);
        page.selectCourseByValue("js");
        page.selectIdeValues();
    }
}
