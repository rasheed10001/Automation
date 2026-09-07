package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.JQueryDroppablePage;

public class DragAndDropTest extends BaseTest {

    @Test
    public void dragAndDropTest() {
        driver.get("https://jqueryui.com/droppable/");

        JQueryDroppablePage page = new JQueryDroppablePage(driver);
        page.switchToDemoFrame();
        page.dragAndDrop();
    }
}
