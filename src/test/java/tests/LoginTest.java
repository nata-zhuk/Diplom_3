package tests;

import api.UserApiClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.ForgotPasswordPage;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;
import utils.UserGenerator;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    private String email;
    private String password;
    private String accessToken;

    @BeforeEach
    void createUser() {
        email = UserGenerator.uniqueEmail();
        password = UserGenerator.DEFAULT_PASSWORD;
        String name = UserGenerator.uniqueName();
        accessToken = UserApiClient.createUser(email, password, name);
    }

    @AfterEach
    void cleanUp() {
        UserApiClient.deleteUser(accessToken);
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    void shouldLoginFromMainPageButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccount();
        MainPage afterLogin = loginPage.enterEmail(email).enterPassword(password).clickLogin();
        assertTrue(afterLogin.isAuthorized(), "Пользователь должен быть авторизован");
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    void shouldLoginFromPersonalAccountLink() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickPersonalAccount();
        MainPage afterLogin = loginPage.enterEmail(email).enterPassword(password).clickLogin();
        assertTrue(afterLogin.isAuthorized(), "Пользователь должен быть авторизован");
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    void shouldLoginFromRegisterForm() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccount();
        RegisterPage registerPage = loginPage.clickRegisterLink();
        LoginPage backToLogin = registerPage.clickLoginLink();
        MainPage afterLogin = backToLogin.enterEmail(email).enterPassword(password).clickLogin();
        assertTrue(afterLogin.isAuthorized(), "Пользователь должен быть авторизован");
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    void shouldLoginFromForgotPasswordForm() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccount();
        ForgotPasswordPage forgotPage = loginPage.clickForgotPasswordLink();
        LoginPage backToLogin = forgotPage.clickLoginLink();
        MainPage afterLogin = backToLogin.enterEmail(email).enterPassword(password).clickLogin();
        assertTrue(afterLogin.isAuthorized(), "Пользователь должен быть авторизован");
    }
}
