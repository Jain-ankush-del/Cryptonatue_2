package tests.regression.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import pageobject.AuthorsPage;
import org.testng.annotations.Test;

import static constants.PageTitles.BASE_TITLE_SBS;
import static constants.PageUrls.BASE_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class AuthorsPageTest extends BaseTest {

    @Desktop
    @Test(description = "Verifying authors page")
    public void checkAuthorsPageSbs() {
        new AuthorsPage(BASE_PAGE_SBS, BASE_TITLE_SBS)
                .reachAuthorPage()
                .checkBreadCrumbs()
                .checkHeader()
                .verifyArticles();
        getSoftAssert().assertAll();
    }
}
