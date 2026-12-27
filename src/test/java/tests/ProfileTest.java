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

public class ProfileTest extends BaseTest {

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

    private ProfilePage loginAndOpenProfile() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginAccount();
        MainPage afterLogin = loginPage.enterEmail(email).enterPassword(password).clickLogin();
        return afterLogin.clickPersonalAccountAuthorized();
    }

    @Test
    @DisplayName("Переход в личный кабинет по клику на «Личный кабинет»")
    void shouldOpenProfile() {
        ProfilePage profilePage = loginAndOpenProfile();
        assertTrue(profilePage.isProfilePageOpened(),
                "Должен открыться личный кабинет (видна кнопка «Выход»)");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на «Конструктор»")
    void shouldReturnToConstructorByLink() {
        ProfilePage profilePage = loginAndOpenProfile();
        MainPage mainPage = profilePage.clickConstructor();
        assertTrue(mainPage.isBunsTabActive(),
                "Должен открыться конструктор с активным разделом «Булки»");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на логотип")
    void shouldReturnToConstructorByLogo() {
        ProfilePage profilePage = loginAndOpenProfile();
        MainPage mainPage = profilePage.clickLogo();
        assertTrue(mainPage.isBunsTabActive(),
                "Должен открыться конструктор с активным разделом «Булки»");
    }
}