package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SiumPage {
    WebDriver driver;

    public SiumPage(WebDriver driver) {
        this.driver = driver;
    }
    By Titel = By.className("title");

    public boolean sium() {
        if (driver.findElement(Titel).getText().equals("Checkout: Complete!")){ ;
            return true;}
        return false;
    }
}
