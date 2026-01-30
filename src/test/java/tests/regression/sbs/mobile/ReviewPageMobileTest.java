package tests.regression.sbs.mobile;

import framework.BaseTest;
import framework.annotations.Mobile;
import org.testng.annotations.Test;
import pageobject.review_page.ReviewPage;

import java.time.LocalDateTime;

import static constants.PageTitles.REVIEW_TITLE_SBS;
import static constants.PageUrls.REVIEW_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;
import static framework.utils.DateHelper.getDateTimeInSpecifiedFormat;

public class ReviewPageMobileTest extends BaseTest {

    @Mobile
    @Test(description = "Check header on a Review page")
    public void checkHeaderReviewPageSbsMobile(){
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .getHeaderComponentMobile()
                .isLogoDisplayed()
                .verifySearchButton("Search SafeBettingSites")
                .verifyMegaMenu()
                .getCountryOptions();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Check footer on a Review page")
    public void checkFooterReviewPageSbsMobile(){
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

//    @Mobile
//    @Test(description = "Check top navigation bar on a Review page")
//    public void checkTopNavigationElementsReviewPageSbsMobile(){
//        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
//                .checkTopNavigationAnchors();
//        getSoftAssert().assertAll();
//    }

    @Mobile
    @Test(description = "Check offer card on a Review page")
    public void checkOfferCardReviewPageSbsMobile(){
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .checkOfferInBanner();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Check comments section on a Review page")
    public void checkReviewFormReviewPageSbsMobile() {
        new ReviewPage(REVIEW_PAGE_SBS, REVIEW_TITLE_SBS)
                .checkReviewForm("5",
                        "Test review title ", "Test review" + getDateTimeInSpecifiedFormat(LocalDateTime.now(),
                                "HH:mm:ss.SSS"), "Test author name", "test@gmail.com");
        getSoftAssert().assertAll();
    }
}
