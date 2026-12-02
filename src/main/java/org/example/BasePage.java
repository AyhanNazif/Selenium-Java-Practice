package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        actions = new Actions(driver);
    }

    public WebElement waitUntilElementIsVisible(By element) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(element));
    }

    public List<WebElement> waitUntilAllElementsAreVisible(By element) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(element));
    }

    public WebElement waitUntilElementIsClickable(By element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public boolean waitUntilUrlIsShown(String url) {
        return wait.until(ExpectedConditions.urlToBe(url));
    }
}
