package org.lia.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl = "https://mybibliography.ru";

    public AccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openAccountPage() {
        driver.get(baseUrl + "/account");
    }

    public void waitForAccountPage() {
        wait.until(ExpectedConditions.or(ExpectedConditions.urlContains("/account")));
    }

    public boolean hasSection(String text) {
        return driver.getPageSource() != null && driver.getPageSource().toLowerCase().contains(text.toLowerCase());
    }
}

