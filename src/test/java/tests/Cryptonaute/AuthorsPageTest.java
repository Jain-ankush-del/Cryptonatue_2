package tests.Cryptonaute;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.AuthorsPage;

import static constants.PageTitles.AUTHOR_TITLE_CN;
import static constants.PageUrls.BASE_AUTHOR_PAGE_CN;
import static framework.SoftAssertService.getSoftAssert;

public class AuthorsPageTest extends BaseTest {

    @Desktop
    @Test(description = "Verifying author page")
    public void checkAuthorPageCN() throws InterruptedException {
        new AuthorsPage(BASE_AUTHOR_PAGE_CN, AUTHOR_TITLE_CN)
                .checkBreadCrumbsCrypt()
                .checkAuthorNameCrypt()
                .checkAuthorRoleCrypt()
                .checkAuthorImageCrypt()
                .checkTwitterAndLinkedinCrypt()
                .checkAuthorArticleCountCrypt()
                .checkAuthorDescriptionCrypt()
                .checkAuthorInfoCrypt()
                .verifyPostsCrypto();
        getSoftAssert().assertAll();

    }
}
