package ru.ui.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.ui.config.ConfigWebMobile;
import ru.ui.pages.YaHomePage;

public class YaHomePageTests {

    private WebDriver driver;
    private YaHomePage homePage;
    private final String SEARCH_QUERY = "Магистратура в IT";

    @BeforeMethod
    public void setUp() {
        driver = ConfigWebMobile.getWebDriver();
        homePage = new YaHomePage(driver,10);
    }

    @Test(description = "Сценарий 1: Проверка успешной загрузки страницы по Title")
    public void testPageLoadsSuccessfullyByTitle() {
        homePage.open();
        Assert.assertTrue(homePage.isPageLoadedByTitle(), "Title страницы не соответствует ожидаемому.");
    }

    @Test(description = "Сценарий 2: Проверка работы строки поиска")
    public void testSearchFunctionality() {
        homePage.open();
        Assert.assertTrue(homePage.isPageLoadedByTitle(), "Не удалось загрузить главную страницу перед поиском.");
        homePage.search(SEARCH_QUERY);
        Assert.assertTrue(homePage.isSearchResultsPageDisplayed(SEARCH_QUERY),
                "Переход на страницу результатов поиска не произошел или заголовок не найден.");
    }

    @Test(description = "Сценарий 3: Проверка отображения логотипа")
    public void testLogoIsDisplayed() {
        homePage.open();
        Assert.assertTrue(homePage.isLogoDisplayed(), "Логотип 'Финам' не отображается или не найден по локатору.");
    }

    @Test(description = "Сценарий 4: Проверка перехода по первой найденной ссылке'")
    public void testNavigationToAboutUs() {
        homePage.open();
        String initialUrl = driver.getCurrentUrl();

        WebElement firstLink = homePage.getFirstLinkInDom().orElseThrow(
                () -> new AssertionError("No <a> tag found on the home page")
        );
        driver.get(firstLink.getAttribute("href"));
        String newUrl = driver.getCurrentUrl();

        Assert.assertNotEquals(newUrl, initialUrl, "Переход по первой найденной ссылке не прошел.");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}