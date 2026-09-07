package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import base.BasePage;

public class JQueryDroppablePage extends BasePage {

    private final By draggable = By.id("draggable");
    private final By droppable = By.id("droppable");

    public JQueryDroppablePage(WebDriver driver) {
        super(driver);
    }

    public void switchToDemoFrame() {
        driver.switchTo().frame(0);
    }

    public void dragAndDrop() {
        WebElement source = driver.findElement(draggable);
        WebElement target = driver.findElement(droppable);
        new Actions(driver).dragAndDrop(source, target).perform();
    }
}
