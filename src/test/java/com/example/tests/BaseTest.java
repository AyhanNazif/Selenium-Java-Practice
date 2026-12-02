package com.example.tests;

import org.example.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    private final static ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();
    private final static ThreadLocal<PomManager> pomThread = new ThreadLocal<>();
    protected String baseUrl = "https://www.saucedemo.com";

    protected WebDriver getDriver() {
        return driverThread.get();
    }

    protected PomManager getPomManager() {
        return pomThread.get();
    }

    @BeforeMethod
    public void SetUp() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        driverThread.set(driver);
        pomThread.set(new PomManager(getDriver()));

        getPomManager().homePage().open(this.baseUrl);
    }

    @AfterMethod
    public void TearDown() {
        if(getDriver() != null) {
            getDriver().quit();
            driverThread.remove();
            pomThread.remove();
        }
    }
}
