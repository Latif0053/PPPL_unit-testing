import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchEngineTest {

    private WebDriver setupDriver() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\Users\\malov\\AppData\\Local\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");

        return new ChromeDriver(options);
    }

    @Test
    public void testLoginDenganXPath() throws InterruptedException {

        WebDriver driver = setupDriver();

        try {
            driver.get("https://www.saucedemo.com/");

            // Login menggunakan XPath
            driver.findElement(By.xpath("//input[@name='user-name']"))
                    .sendKeys("standard_user");

            driver.findElement(By.xpath("//input[@name='password']"))
                    .sendKeys("secret_sauce");

            driver.findElement(By.xpath("//input[@type='submit']"))
                    .click();

            Thread.sleep(2000);

            // Validasi elemen Products muncul
            WebElement title = driver.findElement(
                    By.xpath("//span[@class='title']")
            );

            assertTrue(
                    title.getText().equals("Products"),
                    "Login gagal! Halaman inventory tidak tampil."
            );

        } finally {
            driver.quit();
        }
    }

    @Test
    public void testLoginDenganCSSSelector() throws InterruptedException {

        WebDriver driver = setupDriver();

        try {
            driver.get("https://www.saucedemo.com/");

            // Login menggunakan CSS Selector
            driver.findElement(By.cssSelector("input[name='user-name']"))
                    .sendKeys("standard_user");

            driver.findElement(By.cssSelector("input[name='password']"))
                    .sendKeys("secret_sauce");

            driver.findElement(By.cssSelector("input[type='submit']"))
                    .click();

            Thread.sleep(2000);

            // Validasi elemen Products muncul
            WebElement title = driver.findElement(
                    By.cssSelector("span.title")
            );

            assertTrue(
                    title.getText().equals("Products"),
                    "Login gagal! Halaman inventory tidak tampil."
            );

        } finally {
            driver.quit();
        }
    }
}