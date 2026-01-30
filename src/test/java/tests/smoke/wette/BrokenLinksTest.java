package tests.smoke.wette;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.default_page.DefaultPage;
import pageobject.homepage.HomePage;

import static constants.PageTitles.BASE_TITLE_WETTE;
import static constants.PageTitles.DEFAULT_TITLE_WETTE;
import static constants.PageUrls.BASE_PAGE_WETTE;
import static constants.PageUrls.DEFAULT_PAGE_WETTE;
import static framework.SoftAssertService.getSoftAssert;

public class BrokenLinksTest extends BaseTest {

    @Desktop
    @Test(description = "[WETTE] Looking for broken links on a Default page")
    public void checkBrokenLinksOnDefaultPage() {
        new DefaultPage(DEFAULT_PAGE_WETTE, DEFAULT_TITLE_WETTE)
                .verifyPageLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "[WETTE] Looking for broken links on a Base page")
    public void checkBrokenLinksOnBasePage() {
        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
                .verifyPageLinks();
        getSoftAssert().assertAll();
    }
}
