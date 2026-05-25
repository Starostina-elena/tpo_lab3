package org.lia.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LiteratureListPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl = "https://mybibliography.ru";

    By addButton = By.xpath("//a[contains(@class, 'list__link')]");
    By siteButton = By.xpath("//a[contains(., 'Сайт')]");
    By titleField = By.xpath("//input[@name='title']");
    By urlField = By.xpath("//input[@name='url']");
    By submitButton = By.xpath("//button[contains(@class, 'source__button')]");

    By exportButton = By.xpath("//button[contains(@class,'list__button')][1]");
    public LiteratureListPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openAddSourcePage() {
        driver.get(baseUrl + "/spisok-literatury");
    }


    public boolean clickCopyButton() {
        WebElement copyEl = wait.until(ExpectedConditions.elementToBeClickable(exportButton));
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

    public void clickAddButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addButton));
        if (btn != null) btn.click();
    }

    public void chooseSiteType() {
        WebElement el =  wait.until(ExpectedConditions.elementToBeClickable(siteButton));
        if (el != null) el.click();
    }

    public boolean fillSiteFieldsAndSubmit(String siteName, String siteUrl) {
        WebElement nameEl = wait.until(ExpectedConditions.elementToBeClickable(titleField));
        WebElement urlEl = wait.until(ExpectedConditions.elementToBeClickable(urlField));

        boolean filled = false;
        try {
            if (nameEl != null) { nameEl.clear(); nameEl.sendKeys(siteName); filled = true; }
            if (urlEl != null) { urlEl.clear(); urlEl.sendKeys(siteUrl); filled = true; }
        } catch (Exception ignored) {}

        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        if (submit != null && filled) {
            try { submit.click(); return true; } catch (Exception ignored) {}
        }
        return false;
    }

    public boolean hasEntry(String text) {
        wait.until(d -> d.getPageSource() != null);
        return driver.getPageSource().toLowerCase().contains(text.toLowerCase());
    }
}
