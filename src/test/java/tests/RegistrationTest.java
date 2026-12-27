package tests;

import api.UserApiClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;
import utils.UserGenerator;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationTest extends BaseTest {

    private String email;
    private String password;
    private String accessToken;

    @AfterEach
    void cleanUp() {
        if (email != null && password != null) {
            if (accessToken == null) {
                accessToken = UserApiClient.loginUser(email, password);
            }
            UserApiClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    void shouldRegisterNewUser() {
        email = UserGenerator.uniqueEmail();
        password = UserGenerator.DEFAULT_PASSWORD;
        String name = UserGenerator.uniqueName();

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccount();
        RegisterPage registerPage = loginPage.clickRegisterLink();

        LoginPage afterRegistration = registerPage
                .enterName(name)
                .enterEmail(email)
                .enterPassword(password)
                .clickRegister();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/login"));

        assertTrue(driver.getCurrentUrl().contains("/login"),
                "После успешной регистрации должна открыться страница входа");

        MainPage afterLogin = afterRegistration
                .enterEmail(email)
                .enterPassword(password)
                .clickLogin();

        assertTrue(afterLogin.isAuthorized(),
                "Пользователь, прошедший регистрацию, должен успешно авторизоваться");
    }

    @Test
    @DisplayName("Ошибка при регистрации с паролем короче 6 символов")
    void shouldShowErrorForShortPassword() {
        email = UserGenerator.uniqueEmail();
        password = UserGenerator.SHORT_PASSWORD;
        String name = UserGenerator.uniqueName();

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccount();
        RegisterPage registerPage = loginPage.clickRegisterLink();

        registerPage
                .enterName(name)
                .enterEmail(email)
                .enterPassword(password)
                .clickRegister();

        assertEquals("Некорректный пароль", registerPage.getErrorMessage(),
                "Должно отображаться сообщение о некорректном пароле");
    }
}