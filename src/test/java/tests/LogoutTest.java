package tests;

import api.UserApiClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.ProfilePage;
import utils.UserGenerator;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LogoutTest extends BaseTest {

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
    @DisplayName("Выход из аккаунта по кнопке «Выйти» в личном кабинете")
    void shouldLogoutFromProfile() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccount();
        MainPage afterLogin = loginPage.enterEmail(email).enterPassword(password).clickLogin();
        ProfilePage profilePage = afterLogin.clickPersonalAccountAuthorized();
        profilePage.clickLogout();

        assertTrue(driver.getCurrentUrl().contains("/login"),
                "После выхода должна открыться страница входа");
    }
}
