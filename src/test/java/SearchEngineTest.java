import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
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

    // ✅ TEST BERHASIL
    @Test
    public void testLoginBerhasil() throws InterruptedException {

        WebDriver driver = setupDriver();

        try {
            driver.get("https://www.saucedemo.com/");

            // input username & password
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");

            // klik login
            driver.findElement(By.id("login-button")).click();

            Thread.sleep(3000);

            // 🔥 VALIDASI: cek apakah masuk ke halaman inventory
            String url = driver.getCurrentUrl();
            System.out.println("URL: " + url);

            assertTrue(url.contains("inventory"),
                    "Login gagal, tidak masuk ke halaman inventory!");

        } finally {
            driver.quit();
        }
    }

    // ❌ TEST GAGAL
    @Test
    public void testLoginGagal() throws InterruptedException {

        WebDriver driver = setupDriver();

        try {
            driver.get("https://www.saucedemo.com/");

            // input username benar, password salah
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("salah_password");

            driver.findElement(By.id("login-button")).click();

            Thread.sleep(3000);

            // 🔥 VALIDASI: cek error message
            String errorMsg = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
            System.out.println("Error: " + errorMsg);

            assertTrue(errorMsg.toLowerCase().contains("do not match"),
                    "Error message tidak muncul!");

        } finally {
            driver.quit();
        }
    }
}
