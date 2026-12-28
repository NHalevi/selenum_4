package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AgalaPage {
    WebDriver driver;

    public AgalaPage(WebDriver driver) {
        this.driver = driver;
    }

    //    בדיקה כמה מוצרים יש בעגלה
    By ByCountAgala = By.xpath("//botton[text()=Remove]");
    By Tashlum = By.className("btn btn_action btn_medium checkout_button ");

    public int sumagala() {
        List<WebElement> countagala = driver.findElements(ByCountAgala);
        if (countagala.size() == 0)
            return 0;
        return Integer.parseInt(driver.findElement(ByCountAgala).getText());

    }
    // פונקציה שעוברת לדף התשלום

    public void chekout() {
        driver.findElement(Tashlum).click();
    }

}
