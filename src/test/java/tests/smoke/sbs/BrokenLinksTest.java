package tests.smoke.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.default_page.DefaultPage;
import pageobject.fullwidth_page.FullWidthPage;
import pageobject.homepage.HomePage;
import pageobject.post_page.PostPage;
import pageobject.review_page.ReviewPage;

import static constants.PageTitles.*;
import static constants.PageUrls.*;
import static framework.SoftAssertService.getSoftAssert;

public class BrokenLinksTest extends BaseTest {

    @Desktop
    @Test(description = "[SBS] Looking for broken links on a Default page")
    public void checkBrokenLinksOnDefaultPage() {
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
                .verifyPageLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "[SBS] Looking for broken links on a Full Width page")
    public void checkBrokenLinksOnFullWidthPage() {
        new FullWidthPage(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
                .verifyPageLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "[SBS] Looking for broken links on a Base page")
    public void checkBrokenLinksOnBasePage() {
        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
                .verifyPageLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "[SBS] Looking for broken links on a Post page")
    public void checkBrokenLinksOnPostPage() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .verifyPageLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "[SBS] Looking for broken links on a Review page")
    public void checkBrokenLinksOnReviewPage() {
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .verifyPageLinks();
        getSoftAssert().assertAll();
    }
}
