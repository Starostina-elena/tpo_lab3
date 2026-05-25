package org.lia;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.lia.pages.AccountPage;

public class AccountTest extends BaseTest {

    @Test
    public void viewAccount() {
        AccountPage account = new AccountPage(driver);
        account.openAccountPage();
        account.waitForAccountPage();

        boolean has = account.hasSection(
                "списки литературы") &&
                account.hasSection("поисковые запросы") &&
                account.hasSection("заказы"
                );
        Assertions.assertTrue(has, "Ожидалось, что на странице кабинета будут видны разделы личного кабинета");
    }
}

