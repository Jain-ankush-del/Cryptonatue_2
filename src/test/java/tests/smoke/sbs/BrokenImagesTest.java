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

public class BrokenImagesTest extends BaseTest {

    @Desktop
    @Test(description = "[SBS] Looking for broken images on a Default page")
    public void checkBrokenImagesOnDefaultPage() {
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
                .verifyImageLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "[SBS] Looking for broken images on a Full Width page")
    public void checkBrokenImagesOnFullWidthPage() {
        new FullWidthPage(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
                .verifyImageLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "[SBS] Looking for broken images on a Base page")
    public void checkBrokenImagesOnBasePage() {
        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
                .verifyImageLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "[SBS] Looking for broken images on a Post page")
    public void checkBrokenImagesOnPostPage() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .verifyImageLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "[SBS] Looking for broken images on a Review page")
    public void checkBrokenImagesOnReviewPage() {
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .verifyImageLinks();
        getSoftAssert().assertAll();
    }
}
