package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    private final By nameInput = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By errorMessage = By.xpath("//p[contains(@class,'input__error')]");
    private final By loginLink = By.xpath("//a[text()='Войти']");

    @Step("Ввод имени: {0}")
    public RegisterPage enterName(String name) {
        type(nameInput, name);
        return this;
    }

    @Step("Ввод email: {0}")
    public RegisterPage enterEmail(String email) {
        type(emailInput, email);
        return this;
    }

    @Step("Ввод пароля")
    public RegisterPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    @Step("Клик по кнопке «Зарегистрироваться»")
    public LoginPage clickRegister() {
        click(registerButton);
        return new LoginPage(driver);
    }

    @Step("Получение текста ошибки под полем пароля")
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    @Step("Клик по ссылке «Войти»")
    public LoginPage clickLoginLink() {
        click(loginLink);
        return new LoginPage(driver);
    }
}