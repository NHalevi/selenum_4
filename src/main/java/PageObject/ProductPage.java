package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductPage {
    WebDriver driver;

    By NumberOnCart =By.className("shopping_cart_link");

    public ProductPage(WebDriver driver) {this.driver = driver;}

   public void AddProductToCart(String ProductName){
       driver.findElement(By.id("add-to-cart-" +ProductName.toLowerCase().replace(" ","-"))).click();
   }
   
   public int getNumberCard(){
       List<WebElement> Number = driver.findElements(NumberOnCart);
       if (Number.size()==0)
           return 0;
       return Integer.parseInt(driver.findElement(NumberOnCart).getText());


   }
   By Agalaa =By.className("shopping_cart_link");
    public void Agalapublic(String AgalaName){driver.findElement(Agalaa).click();}
}
