package ru.ui.config;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class ConfigWebMobile {
    private static String APPIUM_SERVER_URL = "http://127.0.0.1:4723";

    public static WebDriver getWebDriver(){
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-web-security");
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);
        return driver;
    }

    public  static WebDriverWait getWait(WebDriver driver, Integer sec){
        return new WebDriverWait(driver, Duration.ofSeconds(sec));
    }

    public static AndroidDriver getMobileDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel_9");
        options.setUdid("emulator-5554");
        options.setAppPackage("org.wikipedia.alpha");
        options.setAppActivity("org.wikipedia.alpha/org.wikipedia.DefaultIcon");
        options.setNoReset(true);
        options.setNewCommandTimeout(Duration.ofSeconds(120));
        options.setAutoGrantPermissions(true);
        options.setCapability("forceAppLaunch", true);

        String baseUrl = APPIUM_SERVER_URL;

        return new AndroidDriver(new URL(baseUrl), options);
    }
}
