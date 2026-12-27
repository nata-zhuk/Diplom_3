package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By constructorLink = By.xpath("//p[text()='Конструктор']");
    private final By logo = By.xpath("//div[contains(@class,'AppHeader_header__logo')]");

    @Step("Ожидание загрузки страницы личного кабинета")
    public ProfilePage waitForProfilePage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
        return this;
    }

    @Step("Проверка, что открыта страница личного кабинета")
    public boolean isProfilePageOpened() {
        return isVisible(logoutButton);
    }

    @Step("Клик по кнопке «Выйти»")
    public LoginPage clickLogout() {
        click(logoutButton);
        waitForUrlContains("/login");
        return new LoginPage(driver);
    }

    @Step("Клик по «Конструктор»")
    public MainPage clickConstructor() {
        click(constructorLink);
        return new MainPage(driver);
    }

    @Step("Клик по логотипу Stellar Burgers")
    public MainPage clickLogo() {
        click(logo);
        return new MainPage(driver);
    }
}