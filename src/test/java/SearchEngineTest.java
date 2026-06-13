import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class SearchEngineTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        options.setBinary(
                "C:\\Users\\malov\\AppData\\Local\\BraveSoftware\\Brave-Browser\\Application\\brave.exe"
        );

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        // Implicit Wait
        driver.manage()
                .timeouts()
                .implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }

    // =====================================================
    // TUGAS 1 - HOVER TEST
    // =====================================================

    @Test
    public void hoverTest() {

        driver.get("https://the-internet.herokuapp.com/hovers");

        Actions actions = new Actions(driver);

        WebElement firstImage =
                driver.findElement(
                        By.xpath("(//div[@class='figure']/img)[1]")
                );

        actions.moveToElement(firstImage).perform();

        WebElement caption =
                driver.findElement(
                        By.xpath("//h5[text()='name: user1']")
                );

        assertEquals(
                "name: user1",
                caption.getText()
        );
    }

    // =====================================================
    // TUGAS 1 - KEY PRESS TEST
    // =====================================================

    @Test
    public void keyPressTest() {

        driver.get("https://the-internet.herokuapp.com/key_presses");

        Actions actions = new Actions(driver);

        WebElement input =
                driver.findElement(By.id("target"));

        input.click();

        actions.sendKeys(Keys.SHIFT).perform();

        WebElement result =
                driver.findElement(By.id("result"));

        assertEquals(
                "You entered: SHIFT",
                result.getText()
        );
    }

    // =====================================================
    // TUGAS 1 - DRAG AND DROP TEST
    // =====================================================

    @Test
    public void dragAndDropTest() {

        driver.get("https://the-internet.herokuapp.com/drag_and_drop");

        Actions actions = new Actions(driver);

        WebElement boxA =
                driver.findElement(By.id("column-a"));

        WebElement boxB =
                driver.findElement(By.id("column-b"));

        actions.dragAndDrop(boxA, boxB).perform();

        String textBoxB = boxB.getText();

        assertTrue(
                textBoxB.contains("A"),
                "Box A gagal dipindahkan ke Box B"
        );
    }

    // =====================================================
    // TUGAS 2 - TEST CASE 1
    // Add button
    // =====================================================

    @Test
    public void testCase1_AddButton() {

        driver.get(
                "https://practicetestautomation.com/practice-test-exceptions/"
        );

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10)
                );

        WebElement addButton =
                driver.findElement(By.id("add_btn"));

        addButton.click();

        WebElement row2Input =
                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        By.xpath("//div[@id='row2']//input")
                                )
                );

        assertTrue(
                row2Input.isDisplayed(),
                "Row 2 tidak muncul"
        );
    }

    // =====================================================
    // TUGAS 2 - TEST CASE 5
    // Save button
    // =====================================================

    @Test
    public void testCase5_SaveButton() {

        driver.get(
                "https://practicetestautomation.com/practice-test-exceptions/"
        );

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement editButton =
                driver.findElement(By.id("edit_btn"));

        editButton.click();

        WebElement input =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.xpath("//div[@id='row1']//input")
                        )
                );

        input.clear();
        input.sendKeys("Alief");

        driver.findElement(By.id("save_btn"))
                .click();

        WebElement confirmation =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("confirmation")
                        )
                );

        assertTrue(confirmation.isDisplayed());

    }
}