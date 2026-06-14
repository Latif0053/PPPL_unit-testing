package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;

import pages.LoginPageSauceDemo;

import static org.junit.jupiter.api.Assertions.*;

public class SauceDemoTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options =
                new ChromeOptions();

        options.setBinary(
                "C:\\Users\\malov\\AppData\\Local\\BraveSoftware\\Brave-Browser\\Application\\brave.exe"
        );

        driver =
                new ChromeDriver(options);
    }

    @AfterEach
    public void tearDown() {

        driver.quit();
    }

    @Test
    public void testLoginBerhasil() {

        driver.get(
                "https://www.saucedemo.com/"
        );

        LoginPageSauceDemo loginPage =
                new LoginPageSauceDemo(
                        driver
                );

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        assertTrue(
                driver.getCurrentUrl()
                        .contains("inventory")
        );
    }
}