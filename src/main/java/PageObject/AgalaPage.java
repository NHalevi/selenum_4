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
    By ByCountAgala = By.className("cart_item_label");
    By Tashlum = By.xpath("//button[@class='btn btn_action btn_medium checkout_button ']");

    public int sumagala() {
        List<WebElement> countagala = driver.findElements(ByCountAgala);
//        if (countagala.size() == 0)
//            return 0;
        return countagala.size();

    }
    // פונקציה שעוברת לדף התשלום

    public void chekout() {
        driver.findElement(Tashlum).click();
    }

}
