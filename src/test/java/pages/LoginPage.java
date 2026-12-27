package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By forgotPasswordLink = By.xpath("//a[text()='Восстановить пароль']");

    @Step("Ввод email: {0}")
    public LoginPage enterEmail(String email) {
        type(emailInput, email);
        return this;
    }

    @Step("Ввод пароля")
    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    @Step("Клик по кнопке «Войти»")
    public MainPage clickLogin() {
        click(loginButton);
        waitForUrlContains("/");
        return new MainPage(driver);
    }

    @Step("Переход к форме регистрации")
    public RegisterPage clickRegisterLink() {
        click(registerLink);
        return new RegisterPage(driver);
    }

    @Step("Переход к форме восстановления пароля")
    public ForgotPasswordPage clickForgotPasswordLink() {
        click(forgotPasswordLink);
        return new ForgotPasswordPage(driver);
    }
}
