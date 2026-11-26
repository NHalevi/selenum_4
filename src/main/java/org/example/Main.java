package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
//כניסה עם משתמש רגיל
    driver.findElement(By.id("user-name")).sendKeys("standard_user");
    driver.findElement(By.id("password")).sendKeys("secret_sauce");
    driver.findElement(By.id("login-button")).click();
//הוספת 2 פריטים לעגלת קניות
    driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
    driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

    String  shopping_cartbadge = driver.findElement(By.className("shopping_cart_badge")).getText();

        System.out.println(" כמות הפריטים בעגלה: "+shopping_cartbadge );
//כניסה לעגלה
        driver.findElement(By.className("shopping_cart_badge")).click();

        String Your_Cart=driver.findElement(By.xpath("//span[@class='title']")).getText();

        System.out.println("הגעת לדף "+Your_Cart);

        driver.findElement(By.id("continue-shopping")).click();

        driver.findElement(By.id("remove-sauce-labs-backpack")).click();
        driver.findElement(By.id("remove-sauce-labs-bike-light")).click();
        System.out.println("סיימתי!");

    }
}