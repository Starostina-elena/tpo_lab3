package org.lia;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.lia.pages.LiteratureListPage;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddSourceTest extends BaseTest {

    @Test
    public void addSourceForm() {
        LiteratureListPage listPage = new LiteratureListPage(driver);

        String siteName = "Тестовый сайт";
        String siteUrl = "https://example.com/test-site";

        listPage.openAddSourcePage();

        listPage.clickAddButton();
        listPage.chooseSiteType();

        boolean submitted = listPage.fillSiteFieldsAndSubmit(siteName, siteUrl);
        Assertions.assertTrue(submitted, "Ожидалось, что поля сайта будут заполнены и отправлены");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean present = wait.until(d -> listPage.hasEntry(siteName) || listPage.hasEntry(siteUrl));

        Assertions.assertTrue(present, "Ожидалось, что добавлённый сайт появится на странице");
    }
}
