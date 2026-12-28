package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class sicumKniyaPage {
    WebDriver driver;

    public sicumKniyaPage(WebDriver driver) {
        this.driver = driver;
    }

    //  4.  לחיצה על finish
    By finish = By.id("finish");

    public void sicumKniya() {
        driver.findElement(finish).click();
    }

}
