import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Random;

public class shopping_cartTest {
Random rand=new Random();
    WebDriver driver;

    @BeforeEach
    public void StartDriver(){
        driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");

        //כניסה עם משתמש רגיל
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }
    @AfterEach
    public void AfterDriver(){
        driver.close();
    }
    //בדיקה 1
    //בדיקה האם קיימים 6 פריטים מוצעים למכירה
    @Test
    public void SixItemInCart(){
        List<WebElement>count_Item = driver.findElements(By.xpath("//botton[text()=Add to cart]"));
        if (count_Item.size()==6) {
            System.out.println(" 6 פריטים מוצעים למכירה");
        }
        else
            System.out.println("אין 6 פריטים מוצעים למכירה");
    }
        //בדיקה 2
    @Test
    public void threeItem() throws InterruptedException {
        List<WebElement>count_Item =driver.findElements(By.xpath("//botton[text()=Add to cart]"));
        for (int i = 0; i < 3; i++) {
            int a=rand.nextInt(0,6);
            count_Item.get(i).click();
            Thread.sleep(1000);

        }
        //מעבר לעגלה
        driver.findElement(By.className("shopping_cart_badge")).click();

        //בדיקה שהעגלה מלאה ב3 פריטים
        List<WebElement>count_ItemIn_agala =driver.findElements(By.xpath("//botton[text()=Remove]"));
        if (count_ItemIn_agala.size()==3) {
            System.out.println(" 3 פריטים נמצאים בעגלה");
        }
        else
            System.out.println("שגיאת מערכת! אין 3 פריטים בעגלה");

        //הסרת פריטים אחד לאחד
        for (int i = 0; i <count_ItemIn_agala.size() ; i++) {
            driver.findElements(By.xpath("//botton[text()=Remove]"));
            Thread.sleep(1000);
        }
        //בדיקה שהעגלה ריקה
        count_ItemIn_agala =driver.findElements(By.xpath("//botton[text()=Remove]"));
        if (count_ItemIn_agala.size()==0) {
            System.out.println(" אין פריטים נמצאים בעגלה");
        }
        else
            System.out.println("נשארו פריטים בעגלה");

    }
    //בדיקה 3
    @Test
    public void Item_of_price(){
        List<WebElement>ItemName =driver.findElements(By.className("inventory_item_name"));
        List<WebElement>ItemPrice =driver.findElements(By.className("inventory_item_price"));
        for (int i = 0; i <ItemName.size() ; i++) {

            System.out.println(" שם המוצר: "+(ItemName.get(i)).getText()+" ומחירו: "+(ItemPrice.get(i)).getText());

        }
    }






}
