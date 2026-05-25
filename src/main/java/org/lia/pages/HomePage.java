package org.lia.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class HomePage {
    private final WebDriver driver;
    private final String baseUrl = "https://mybibliography.ru";

    private final By inputSearch = By.xpath("//input[@name='query']");


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(baseUrl);
    }

    public void submitSearchForm(String query) {
        WebElement input = driver.findElement(inputSearch);
        input.clear();
        input.sendKeys(query);
        input.submit();
    }
}
