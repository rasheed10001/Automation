package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;

public class HyrDropdownPage extends BasePage {

    private final By courseDropdown = By.id("course");
    private final By ideDropdown = By.id("ide");

    public HyrDropdownPage(WebDriver driver) {
        super(driver);
    }

    public void selectCourseByValue(String value) {
        new Select(driver.findElement(courseDropdown)).selectByValue(value);
    }

    public void selectIdeValues() {
        Select ide = new Select(driver.findElement(ideDropdown));
        ide.selectByValue("ec");
        ide.selectByValue("vs");
        ide.selectByValue("nb");
        ide.deselectByValue("vs");
    }
}
