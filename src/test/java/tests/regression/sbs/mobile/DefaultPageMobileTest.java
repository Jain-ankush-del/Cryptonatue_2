package tests.regression.sbs.mobile;

import framework.BaseTest;
import framework.annotations.Mobile;
import org.testng.annotations.Test;
import pageobject.default_page.DefaultPage;

import static constants.PageTitles.DEFAULT_TITLE_SBS;
import static constants.PageUrls.DEFAULT_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class DefaultPageMobileTest extends BaseTest {

    @Mobile
    @Test(description = "Check header on a Default page")
    public void checkHeaderReviewPageSbsMobile(){
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
                .getHeaderComponentMobile()
                .isLogoDisplayed()
                .verifySearchButton("Search SafeBettingSites")
                .verifyMegaMenu()
                .getCountryOptions();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying recent post widget")
    public void checkRecentPostWidgetSbsMobile(){
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
                .getRecentPostWidget()
                .checkIfRecentPostWidgetDisplayed()
                .checkRecentPostWidgetTitle()
                .checkRecentPostsContainer()
                .checkIfRecentPostsAreDisplayed()
                .checkRecentPostsElementsAreDisplayed()
                .checkRecentPostsElementsAmount();
    getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying right sidebar sbs desktop")
    public void checkUpperAuthorSectionSbsMobile() {
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
                .getUpperAuthorSectionComponent()
                .verifyAuthorsPhoto()
                .verifyExpertItems()
                .verifyDate();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying right sidebar sbs desktop")
    public void checkBottomSectionSbsMobile() {
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
                .getBottomAuthorSectionComponent()
                .checkBottomAuthorContainer()
                .verifyAuthorsPhoto()
                .verifyAuthorsLink()
                .verifyExpertItems();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying footer on a Default page")
    public void checkFooterSbsMobile() {
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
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
//    @Test(description = "Verifying offer card without bonus code desktop")
//    public void verifyOfferCardWithoutBonusCodeHomePageMobileSbs() {
//        new HomePageDesktop(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
//                .getOfferWithoutBonusCode("995", "12329")
//                .verifyEmptyCouponCodeLabel("rgba(28, 38, 66, 1)", "10px")
//                .verifyOfferLearnMoreNewView("Learn More")
//                .verifyOfferLicenseLink()
//                .verifyOfferCardContainer()
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("tick-black.svg", "rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferCardScore("rgba(28, 38, 66, 1)", "16px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(60, 179, 113, 1)", "CLAIM BONUS",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }
//
//    @Mobile
//    @Test(description = "Verifying campaign desktop")
//    public void verifyOfferCardWithLikeDefaultPageMobile() {
//        new FullWidthPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
//                .getOfferWithLikesAndClocks("995", "12329")
//                .verifyOfferCardDate()
//                .verifyLike()
//                .verifyTooltip()
//                .verifyOfferLearnMoreOldView("Learn More")
//                .verifyDetailsHeaderOldView("rgba(33, 37, 41, 1)", "14px")
//                .verifyDetailsMetaDataOldView("rgba(46, 54, 78, 1)", "16px")
//                .verifyOfferRegulatedByHeaderOldView("rgba(33, 37, 41, 1)", "14px")
//                .verifyOfferRegulatedByNameOldView("rgba(33, 37, 41, 1)", "14px")
//                .verifyOfferLicenseLink()
//                .verifyOfferCardContainer()
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("tick-black.svg", "rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferCardScore("rgba(28, 38, 66, 1)", "16px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardReviewBtn("rgba(6, 6, 6, 1)", "12px")
//                .verifyOfferCardCTAButton("rgba(60, 179, 113, 1)", "CLAIM BONUS",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }
}
