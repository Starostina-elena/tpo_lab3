package org.lia;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.lia.pages.HomePage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchTest extends BaseTest {

    @Test
    public void searchResults() {
        HomePage home = new HomePage(driver);
        String query = "томаты";

        home.open();
        home.submitSearchForm(query);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean urlContains = wait.until(ExpectedConditions.urlContains("/search"));
        Assertions.assertTrue(urlContains, "Ожидалось, что URL будет содержать /search");

        String qLower = query.toLowerCase();
        boolean pageHasQuery = wait.until(d -> d.getPageSource().toLowerCase().contains(qLower));
        Assertions.assertTrue(pageHasQuery, "Ожидалось, что страница результатов будет содержать поисковый запрос: " + query);
    }
}

