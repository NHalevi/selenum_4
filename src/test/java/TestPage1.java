import PageObject.*;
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
//
//    @AfterAll
//    public static void afterAll(){
//        System.out.println("סיום הרצת הטסטים");
//    }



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
        System.out.println("מספר הפריטים בעגלה: "+SumInCart);
        Assertions.assertEquals(2,SumInCart,"המספר שעל העגלה אינו תואם את מס הפריטים שנבחרו");
        agalapage1.chekout();
        TashlumPage TashlumPage1 = new TashlumPage(driver);
        TashlumPage1.Tashlum("nechama","halevi","8500.8000.6544.236");
        sicumKniyaPage sicumKniyaPage1 = new sicumKniyaPage(driver);
        sicumKniyaPage1.sicumKniya();
        SiumPage SiumPage1 = new SiumPage(driver);
//        SiumPage1.sium();
        Assertions.assertEquals( true,SiumPage1.sium());
        System.out.println("סיימתי!! ");



    }


    @Test
    public void SortProductTest(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user","secret_sauce");
        String MassageError = loginPage.LoginError();
        Assertions.assertEquals("Epic sadface: Sorry, this user has been locked out.",MassageError);
        System.out.println(MassageError);
   }
}
