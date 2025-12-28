package ru.ui.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import ru.ui.config.ConfigWebMobile;
import ru.ui.pages.MobilePage;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class MobilePageTests {

    private MobilePage mobilePage;
    private String lastOpenedArticleTitle = "";
    protected AndroidDriver driver;


    @BeforeMethod
    public void setUp() throws MalformedURLException {
        driver = ConfigWebMobile.getMobileDriver();
        mobilePage = new MobilePage(driver);
        System.out.println("Driver initialized successfully.");
    }

    @Test(priority = 1, description = "Сценарий 1: Проверка на то, что приложение открыто.")
    public void testAppIsRunning() {
        boolean isRunning = mobilePage.appIsVisible();

        assertTrue(isRunning, "Сценарий 1 Failed: Приложение не запущено.");
    }

    @Test(priority = 2, description = "Сценарий 2: Поиск статьи по ключевому слову.")
    public void testArticleOpensAndTitleIsVisible() {
        String searchTerm = "Artificial Intelligence";

        mobilePage.clickSearchIcon();
        mobilePage.enterSearchTerm(searchTerm);
        mobilePage.openFirstResult();
        lastOpenedArticleTitle = mobilePage.getArticleTitle();

        assertNotNull(lastOpenedArticleTitle, "Сценарий 2 Failed: Заголовок статьи не был получен.");
        assertTrue(mobilePage.isContentVisible(), "Сценарий 2 Failed: Тело статьи не отображается.");
    }

    @Test(priority = 3, description = "Сценарий 3: Проверка заголовка открытой статьи.",
            dependsOnMethods = {"testArticleOpensAndTitleIsVisible"})
    public void testArticleTitleContainsKeyword() {
        String expectedSubstring = "intelligence";

        assertNotNull(lastOpenedArticleTitle, "Предыдущий тест не установил заголовок статьи.");

        String actualTitle = lastOpenedArticleTitle;

        assertTrue(actualTitle.toLowerCase().contains(expectedSubstring),
                String.format("Сценарий 3 Failed: Заголовок '%s' не содержит ключевого слова '%s'.", actualTitle, expectedSubstring));
    }

    @Test(priority = 4, description = "Сценарий 4: Удаление текста в строке поиска.")
    public void testClearSearchInputInput() {
        String searchTerm = "Mars";

        mobilePage.clickSearchIcon();
        mobilePage.enterSearchTerm(searchTerm);
        boolean isClear = mobilePage.clearSearchInput();

        assertTrue(isClear, "Сценарий 4 Failed: Не удалось очистить строку поиска.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.terminateApp("org.wikipedia.alpha");
            driver.quit();
        }
    }
}