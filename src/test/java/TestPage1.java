import PageObject.AgalaPage;
import PageObject.LoginPage;
import PageObject.ProductPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestPage1 {
    WebDriver driver;

    @BeforeEach
    public void startDriver(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }
    @AfterEach
    public void closeDriver(){
        driver.quit();
    }

//    @BeforeAll
//    public static void beforeAll(){
//        WebDriverManager.chromedriver().setup();
//        System.out.println("התחלת הרצת הטסטים");
//    }

//    @AfterAll
//    public static void afterAll(){
//        System.out.println("סיום הרצת הטסטים");
//    }

//    LoginPage LoginPage = new LoginPage(driver);

    @Test
    public void targil1(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        ProductPage productPage1 = new ProductPage(driver);
        productPage1.AddProductToCart("Sauce Labs Bike Light");
        productPage1.AddProductToCart("Sauce Labs Onesie");
        int num =productPage1.getNumberCard();
        Assertions.assertEquals(2,num,"המספר שעל העגלה אינו תואם את מס הפריטים שנבחרו");
        productPage1.Agalapublic();
        AgalaPage agalapage1= new AgalaPage(driver);
        int SumInCart = agalapage1.sumagala();
        Assertions.assertEquals(2,num,"המספר שעל העגלה אינו תואם את מס הפריטים שנבחרו");
        agalapage1.chekout();

        sicumKniyaPage sicumKniyaPage1 = new  sicumKniyaPage();

        sicumKniyaPage1

    }



//    @Test
//    public void selectProductTest(){
//        LoginPage loginPage = new LoginPage(driver);
//        // loginPage.login("standard_user","secret_sauce");
//        loginPage.login("performance_glitch_user","secret_sauce");
//
//
//        ProductPage productPage = new ProductPage(driver);
//        productPage.AddProductToCart("Test.allTheThings() T-Shirt (Red)");
//        productPage.AddProductToCart();
//        int numberOnCard = productPage.getNumberCard();
//        Assertions.assertEquals(2,numberOnCard,"המספר שמופיע על העגלה לא תואם למספר המוצרים שהוספנו לסל");
//        System.out.println("####סוף תסריט####");
//    }
//    @Test
//    public void SortProductTest(){
//        LoginPage loginPage = new LoginPage(driver);
//        loginPage.login("standard_user","secret_sauce");
//        String error = loginPage.LoginError();
//        Assertions.assertEquals("",error);
//    }
}
