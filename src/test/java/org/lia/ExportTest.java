package org.lia;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.lia.pages.LiteratureListPage;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExportTest extends BaseTest {

    @BeforeEach
    public void prepareData() {
        LiteratureListPage prep = new LiteratureListPage(driver);
        String siteName = "Тестовый сайт";
        String siteUrl = "https://example.com/test-site";

        prep.openAddSourcePage();
        prep.clickAddButton();
        prep.chooseSiteType();
        boolean submitted = prep.fillSiteFieldsAndSubmit(siteName, siteUrl);
        Assertions.assertTrue(submitted, "Не удалось подготовить тестовые данные: форма не отправилась");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean present = wait.until(d -> prep.hasEntry(siteName) || prep.hasEntry(siteUrl));
        Assertions.assertTrue(present, "Подготовленные данные не появились на странице");
    }

    @Test
    public void exportDocx() {
        LiteratureListPage listPage = new LiteratureListPage(driver);
        listPage.openAddSourcePage();

        boolean started = listPage.clickCopyButton();
        Assertions.assertTrue(started, "Ожидалось, что произойдет копирование");
    }
}
