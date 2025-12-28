package ru.ui.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MobilePage {

    private AppiumDriver driver;
    private WebDriverWait wait;

    // --- Локаторы Поиска и Статьи (Сценарии 1, 2, 3) ---
    private final By searchIcon = AppiumBy.accessibilityId("Search Wikipedia");
    private final By searchInput = AppiumBy.id("org.wikipedia.alpha:id/search_src_text");
    private final By clearSearch = AppiumBy.id("org.wikipedia.alpha:id/search_close_btn");
    private final By firstSearchResult = AppiumBy.id("org.wikipedia.alpha:id/page_list_item_title");
    private final By contentBody = AppiumBy.id("org.wikipedia.alpha:id/page_contents");

    // --- Локаторы для Смены Языка (Сценарий 4) ---
    private final By moreOptionsButton = AppiumBy.accessibilityId("More options");
    private final By languageMenuItem = AppiumBy.xpath("//*[@text='Languages']");
    private final By languageSearchField = AppiumBy.id("org.wikipedia.alpha:id/search_src_text");
    private final By germanLanguageResult = AppiumBy.xpath("//*[@text='Deutsch']");
    private final By languageConfirmation = AppiumBy.id("org.wikipedia.alpha:id/menu_language_header");


    public MobilePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickSearchIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(searchIcon)).click();
    }

    public void enterSearchTerm(String term) {
        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        searchField.sendKeys(term);
    }

    public void openFirstResult() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstSearchResult)).click();
    }

    public String getArticleTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(contentBody));
        WebElement titleEl = driver.findElement(AppiumBy.xpath("//android.widget.TextView"));
        return titleEl.getText().trim();
    }

    public boolean isContentVisible()  {
        return driver.findElement(contentBody).isDisplayed();
    }

    public boolean clearSearchInput() {
        By closeBtn = AppiumBy.xpath(
                "//*[@content-desc='Close search' or @resource-id='org.wikipedia.alpha:id/search_close_btn']"
        );
        wait.until(ExpectedConditions.elementToBeClickable(clearSearch)).click();
        return true;
    }

    public void changeLanguageToGerman() {
        wait.until(ExpectedConditions.elementToBeClickable(moreOptionsButton)).click();
        By closeBtn = AppiumBy.xpath(
                "//*[@text='languages']"
        );
        wait.until(ExpectedConditions.elementToBeClickable(closeBtn)).click();

        WebElement langSearch = wait.until(ExpectedConditions.visibilityOfElementLocated(languageSearchField));
        langSearch.sendKeys("Deutsch");

        wait.until(ExpectedConditions.elementToBeClickable(germanLanguageResult)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(languageConfirmation));
    }

    public String getCurrentLanguageSearchHint() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).getText();
    }

    public boolean appIsVisible() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(searchIcon)).isDisplayed();
    }
}