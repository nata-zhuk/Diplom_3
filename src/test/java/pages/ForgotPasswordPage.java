package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    private final By loginLink = By.xpath("//a[text()='Войти']");

    @Step("Клик по ссылке «Войти»")
    public LoginPage clickLoginLink() {
        click(loginLink);
        return new LoginPage(driver);
    }
}
