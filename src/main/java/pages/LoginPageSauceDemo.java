package pages;

import locators.LoginLocators;
import org.openqa.selenium.WebDriver;

public class LoginPageSauceDemo
        extends BasePage {

    public LoginPageSauceDemo(
            WebDriver driver
    ) {
        super(driver);
    }

    public void inputUsername(
            String username
    ) {

        input(
                LoginLocators.USERNAME,
                username
        );
    }

    public void inputPassword(
            String password
    ) {

        input(
                LoginLocators.PASSWORD,
                password
        );
    }

    public void login(
            String username,
            String password
    ) {

        inputUsername(username);

        inputPassword(password);

        click(
                LoginLocators.LOGIN_BUTTON
        );
    }
}