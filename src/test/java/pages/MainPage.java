package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    public MainPage(WebDriver driver) {
        super(driver);
    }

    // Шапка
    private final By loginAccountButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By orderButton = By.xpath("//button[text()='Оформить заказ']");
    private final By personalAccountLink = By.xpath("//a[contains(@href,'/account')]");
    private final By constructorLink = By.xpath("//p[text()='Конструктор']");
    private final By logo = By.xpath("//div[contains(@class,'AppHeader_header__logo')]");

    // Вкладки конструктора
    private final By bunsTab = By.xpath("//div[contains(@class,'tab_tab') and .//span[normalize-space()='Булки']]");
    private final By saucesTab = By.xpath("//div[contains(@class,'tab_tab') and .//span[normalize-space()='Соусы']]");
    private final By fillingsTab = By.xpath("//div[contains(@class,'tab_tab') and .//span[normalize-space()='Начинки']]");

    // Активные вкладки
    private final By activeBunsTab = By.xpath("//div[contains(@class,'tab_tab_type_current') and .//span[normalize-space()='Булки']]");
    private final By activeSaucesTab = By.xpath("//div[contains(@class,'tab_tab_type_current') and .//span[normalize-space()='Соусы']]");
    private final By activeFillingsTab = By.xpath("//div[contains(@class,'tab_tab_type_current') and .//span[normalize-space()='Начинки']]");

    @Step("Клик по кнопке «Войти в аккаунт»")
    public LoginPage clickLoginAccount() {
        click(loginAccountButton);
        return new LoginPage(driver);
    }

    @Step("Клик по «Личный Кабинет» (неавторизованный пользователь)")
    public LoginPage clickPersonalAccount() {
        click(personalAccountLink);
        return new LoginPage(driver);
    }

    @Step("Клик по «Личный Кабинет» (авторизованный пользователь)")
    public ProfilePage clickPersonalAccountAuthorized() {
        click(personalAccountLink);
        return new ProfilePage(driver).waitForProfilePage();
    }

    @Step("Клик по «Конструктор»")
    public MainPage clickConstructor() {
        click(constructorLink);
        return this;
    }

    @Step("Клик по логотипу Stellar Burgers")
    public MainPage clickLogo() {
        click(logo);
        return this;
    }

    @Step("Переход к разделу «Булки»")
    public MainPage clickBunsTab() {
        click(bunsTab);
        return this;
    }

    @Step("Переход к разделу «Соусы»")
    public MainPage clickSaucesTab() {
        click(saucesTab);
        return this;
    }

    @Step("Переход к разделу «Начинки»")
    public MainPage clickFillingsTab() {
        click(fillingsTab);
        return this;
    }

    @Step("Проверка, что пользователь авторизован (видна кнопка «Оформить заказ»)")
    public boolean isAuthorized() {
        return isVisible(orderButton);
    }

    @Step("Проверка, что активен раздел «Булки»")
    public boolean isBunsTabActive() {
        return isVisible(activeBunsTab);
    }

    @Step("Проверка, что активен раздел «Соусы»")
    public boolean isSaucesTabActive() {
        return isVisible(activeSaucesTab);
    }

    @Step("Проверка, что активен раздел «Начинки»")
    public boolean isFillingsTabActive() {
        return isVisible(activeFillingsTab);
    }
}