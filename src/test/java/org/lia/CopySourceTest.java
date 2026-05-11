package org.lia;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.lia.pages.HomePage;
import org.lia.pages.SearchPage;

public class CopySourceTest extends BaseTest {

    @Test
    public void copySource() {
        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);

        String query = "томаты";
        home.open();
        home.submitSearchForm(query);

        search.waitForSearchPage();
        Assertions.assertTrue(search.hasQueryInPage(query), "Ожидалось, что страница результатов содержит запрос");

        var copyEl = search.findCopyElement();
        Assertions.assertNotNull(copyEl, "Не найдена кнопка/ссылка копирования");

        boolean copied = search.clickCopyAndWait(copyEl);
        Assertions.assertTrue(copied, "Ожидалось подтверждение копирования (изменение текста)");
    }
}

