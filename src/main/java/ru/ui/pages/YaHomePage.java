package ru.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.ui.config.ConfigWebMobile;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

public class YaHomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String BASE_URL = "https://www.ya.ru/";

    // --- Локаторы ---
    // 1. Заголовок (Title)
    private static final String EXPECTED_TITLE = "Яндекс — быстрый поиск в интернете";

    // 2. Строка поиска
    @FindBy(id = "text")
    private WebElement searchInput;

    // 3. Логотип
    @FindBy(css = ".search3__logo")
    private WebElement logo;

    // 4. Ссылка "О нас"
    @FindBy(xpath = "//a[contains(@href, '/landings/about-finam/')]")
    private WebElement aboutUsLink;

    // 5. Поиск всех доступных ссылок
    @FindBy(tagName = "a")
    private List<WebElement> allLinks;

    public YaHomePage(WebDriver driver, Integer sec) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = ConfigWebMobile.getWait(driver,sec);
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public boolean isPageLoadedByTitle() {
        wait.until(ExpectedConditions.titleIs(EXPECTED_TITLE));
        return driver.getTitle().equals(EXPECTED_TITLE);
    }

    public void search(String query) {
        String initialUrl = getCurrentUrl();
        wait.until(ExpectedConditions.visibilityOf(searchInput));
        searchInput.clear();
        searchInput.sendKeys(query);
        searchInput.sendKeys(org.openqa.selenium.Keys.ENTER);
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(initialUrl)));
    }

    public boolean isSearchResultsPageDisplayed(String expectedQuery) {
        wait.until(ExpectedConditions.urlContains("/search"));
        var url = getCurrentUrl();
        String decodedUrl = URLDecoder.decode(url, StandardCharsets.UTF_8);
        decodedUrl.contains("text=" + expectedQuery);
        return decodedUrl.contains("text=" + expectedQuery);
    }

    public boolean isLogoDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(logo));
        return logo.isDisplayed();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public Optional<WebElement> getFirstLinkInDom() {
        allLinks = driver.findElements(By.tagName("a"));
        if (allLinks.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(allLinks.get(0));
    }

}