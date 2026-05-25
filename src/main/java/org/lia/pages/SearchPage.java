package org.lia.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    By copyButton = By.xpath("(//button[contains(@class,'search__copy')])[1]");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void waitForSearchPage() {
        wait.until(ExpectedConditions.urlContains("/search"));
    }

    public boolean hasQueryInPage(String query) {
        return driver.getPageSource().toLowerCase().contains(query.toLowerCase());
    }

    public WebElement findCopyElement() {
        return wait.until(ExpectedConditions.elementToBeClickable(copyButton));
    }

    public boolean clickCopyAndWait(WebElement copyEl) {
        try {
            String before = copyEl.getText();
            copyEl.click();
            return wait.until(d -> {
                try {
                    String t = copyEl.getText();
                    return t != null && !t.equals(before) && t.toLowerCase().contains("скопировано");
                } catch (Exception e) {
                    return false;
                }
            });
        } catch (Exception e) {
            return false;
        }
    }
}

