package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        this.wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10)
                );
    }

    public void click(By locator) {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(locator)
        );

        driver.findElement(locator).click();
    }

    public void input(By locator, String text) {

        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
    }
}