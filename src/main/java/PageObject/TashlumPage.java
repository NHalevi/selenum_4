package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TashlumPage {
    WebDriver driver;

    public TashlumPage(WebDriver driver) {this.driver = driver;}
    By FirstName = By.id("first-name");
    By LastName = By.id("last-name");
    By ZipPostalCod = By.id("postal-code");
    By ContinueButton = By.id("continue");

//הכנסת פרטי תשלום ולחיצה על תשלום

    public void Tashlum(String nechama,String halevi,String postalCode){
        driver.findElement(FirstName).sendKeys(nechama);
        driver.findElement(LastName).sendKeys(halevi);
        driver.findElement(ZipPostalCod).sendKeys(postalCode);
        driver.findElement(ContinueButton).click();
    }



}
