package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу «Булки»")
    void shouldSwitchToBuns() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab().clickBunsTab();
        assertTrue(mainPage.isBunsTabActive(),
                "Должен быть активен раздел «Булки»");
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    void shouldSwitchToSauces() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();
        assertTrue(mainPage.isSaucesTabActive(),
                "Должен быть активен раздел «Соусы»");
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    void shouldSwitchToFillings() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsTab();
        assertTrue(mainPage.isFillingsTabActive(),
                "Должен быть активен раздел «Начинки»");
    }
}
