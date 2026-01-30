package tests.regression.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.review_page.ReviewPage;

import java.time.LocalDateTime;

import static constants.PageTitles.REVIEW_TITLE_SBS;
import static constants.PageUrls.REVIEW_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;
import static framework.utils.DateHelper.getDateTimeInSpecifiedFormat;

public class ReviewPageTest extends BaseTest {

    @Desktop
    @Test(description = "Check header on a Review page")
    public void checkHeaderReviewPageSbs() {
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .getHeaderComponentDesktop()
                .isHeaderDisplayed()
                .isLogoDisplayed()
                .openCountrySwitcher()
                .getCountryOptions()
                .closeCountrySwitcher()
                .verifySearchButton("Search SafeBettingSites");
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Check footer on a Review page")
    public void checkFooterReviewPageSbs() {
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .getFooterComponent()
                .isFooterDisplayed()
                .checkLogoInFooter()
                .areFooterLogosDisplayed()
                .verifyCopyrightSign()
                .verifyDisclaimerNotes()
                .verifyFooterLinksIfProd()
                .verifyFooterMenuTitleLinks()
                .verifyFooterSubMenuTitleLinks()
                .verifyRecaptcha()
                .verifySocialMediaIcons()
                .verifySocialMediaLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Check top navigation bar on a Review page")
    public void checkTopNavigationElementsReviewPageSbs() {
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .checkTopNavigationAnchors();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Check offer card on a Review page")
    public void checkOfferCardReviewPageSbs() {
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .checkOfferInBanner();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Check Gallery on a Review page")
    public void checkGalleryReviewPageSbs() {
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .checkGallery();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Check comments section on a Review page")
    public void checkReviewFormReviewPageSbs() {
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .checkReviewForm("5",
                        "Test review title ", "Test review" + getDateTimeInSpecifiedFormat(LocalDateTime.now(),
                                "HH:mm:ss.SSS"), "Test author name", "test@gmail.com");
        getSoftAssert().assertAll();
    }
}
