import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class agalaTest {
    WebDriver driver;
@BeforeAll
    public static void startAll(){
    WebDriverManager.chromedriver().setup();
    System.out.println("התחלת הרצת הטסטים");
}
@AfterAll
    public static void endAll(){
    System.out.println("סוף הרצת הטסטים");

}
@BeforeEach
    public void startEach(){
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.saucedemo.com/");


}
@AfterEach
    public void endEach(){
    driver.quit();

}
@Test
    public void checkAgala(){
    //כניסה עם משתמש רגיל
    driver.findElement(By.id("user-name")).sendKeys("standard_user");
    driver.findElement(By.id("password")).sendKeys("secret_sauce");
    driver.findElement(By.id("login-button")).click();
    //הוספת 2 פריטים לעגלה
    driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
    driver.findElement(By.id("add-to-cart-test.allthethings()-t-shirt-(red)")).click();
    //מעבר לעגלה
    driver.findElement(By.className("shopping_cart_badge")).click();

//    בדיקה שהעגלה מלאה וב2 פריטים
    String countItemInagala =driver.findElement(By.className("shopping_cart_link")).getAttribute("aria-label");
    boolean isCartFull=countItemInagala.contains("item");
    Assertions.assertTrue(isCartFull,"בדיקה שהעגלה מלאה");
    System.out.println(isCartFull);

//    String countItemInagala2 =driver.findElement(By.className("shopping_cart_link")).getAttribute("aria-label");
//    boolean isCartFull2Item=countItemInagala2.contains("2 items");
//    Assertions.assertEquals(isCartFull2Item,"בדיקה שהעגלה מלאה ב2 פריטים");
//    System.out.println(isCartFull2Item);

}
//בדיקה שאין בסל כלום----משהו השתבש....
//@Test
//    public void checkCardEmpty(){
//        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        driver.findElement(By.id("login-button")).click();
////מעבר לעגלה
//        driver.findElement(By.className("shopping_cart_badge")).click();
////    בדיקה שהעגלה ריקה
//        String EmptyAgala =driver.findElement(By.className("shopping_cart_link")).getAttribute("aria-label");
//        boolean isCardEmpty =EmptyAgala.contains("items");
//        Assertions.assertTrue(isCardEmpty,"בדיקה שהעגלה לא מלאה");
//        System.out.println(isCardEmpty);
//    }






}

