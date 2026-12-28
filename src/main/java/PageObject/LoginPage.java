package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By byName = By.id("user-name");
    By byPassord = By.id("password");
    By byLoginButton = By.id("login-button");
    By byLoginButtonError = By.xpath("//div[@class ='error-message-container error']");

    public void login(String userName,String PasswordValue){
        driver.findElement(byName).sendKeys(userName);
        driver.findElement(byPassord).sendKeys(PasswordValue);
        driver.findElement(byLoginButton).click();
    }
    public String LoginError(){
//        driver.findElement(byLoginButton).click();
        return(driver.findElement(byLoginButtonError).getText());
//        return "error";
    }
}

