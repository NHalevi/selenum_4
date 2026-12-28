package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AgalaPage {
        WebDriver driver;

        public AgalaPage(WebDriver driver) {this.driver = driver;}

        //    בדיקה כמה מוצרים יש בעגלה
        By ByCountAgala = By.xpath("//botton[text()=Remove]");

        public int sumagala() {
                List<WebElement> countagala = driver.findElements(ByCountAgala);
                return countagala.size();

        }
        // פונקציה שעוברת לדף התשלום
        By Tashlum = By.className("btn btn_action btn_medium checkout_button ");
        public void chekout(){
                driver.findElement(Tashlum).click();
        }

}
