package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import base.BasePage;

public class JQuerySelectablePage extends BasePage {

    public JQuerySelectablePage(WebDriver driver) {
        super(driver);
    }

    public void switchToDemoFrame() {
        driver.switchTo().frame(0);
    }

    public void selectItems() {
        WebElement item1 = driver.findElement(By.xpath("//li[text()='Item 1']"));
        WebElement item2 = driver.findElement(By.xpath("//li[text()='Item 2']"));
        WebElement item3 = driver.findElement(By.xpath("//li[text()='Item 3']"));
        WebElement item5 = driver.findElement(By.xpath("//li[text()='Item 5']"));

        new Actions(driver)
            .keyDown(Keys.CONTROL)
            .click(item1)
            .click(item2)
            .click(item3)
            .click(item5)
            .keyUp(Keys.CONTROL)
            .perform();
    }
}
