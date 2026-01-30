package tests.regression.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.default_page.DefaultPage;

import static constants.PageTitles.DEFAULT_TITLE_SBS;
import static constants.PageUrls.DEFAULT_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class DefaultPageTest extends BaseTest {

    @Desktop
    @Test(description = "Check header on a Default page")
    public void checkHeaderReviewPageSbs(){
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
                .getHeaderComponentDesktop()
                .isHeaderDisplayed()
                .isLogoDisplayed()
// on SafeBettingSites country selector missed
//                .openCountrySwitcher()
//                .getCountryOptions()
//                .closeCountrySwitcher()
                .verifySearchButton("Search www.safebettingsites.com");
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying recent post widget on a Default page")
    public void checkRecentPostWidgetSbs(){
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

    @Desktop
    @Test(description = "Verifying right sidebar on a Default page")
    public void checkRightSidebarSbs() {
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
                .getRightSideBar()
                .checkRightSidebarContainer()
                .checkWidgetTitleRightSidebar()
                .checkOfferCardsRightSidebar()
                .checkBrandLogosRightSidebar()
                .checkOffersDescriptionsRightSidebar()
                .verifyOffersRatingScoresRightSidebar()
                .verifyOfferRatingStarsRightSidebar()
                .verifyClockIconsRightSidebar()
                .verifyDateStampsRightSidebar();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying upper author section on a Default page")
    public void checkUpperAuthorSectionSbs() {
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
                .getUpperAuthorSectionComponent()
                .verifyAuthorsPhoto()
                .verifyExpertItems()
                .verifyDate();
        getSoftAssert().assertAll();
    }

//    @Desktop
//    @Test(description = "Verifying offer card without bonus code desktop")
//    public void verifyOfferCardWithoutBonusCodeDefaultPageDesktopSbs() {
//        new HomePageDesktop(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
//                .getOfferWithoutBonusCode("1158", "3984")
//                .verifyEmptyCouponCodeLabel("rgba(28, 38, 66, 1)", "10px")
//                .verifyOfferLearnMoreNewView("Learn More")
//                .verifyOfferLicenseLink()
//                .verifyOfferCardContainer()
//                .verifyOfferCardTitle("rgba(6, 6, 6, 1)", "18px")
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("tick-black.svg", "rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferCardScore("rgba(6, 6, 6, 1)", "22px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(60, 163, 106, 1)", "CLAIM BONUS",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying offer card with bonus code desktop")
//    public void verifyOfferCardWithBonusCodeDefaultPageDesktopSbs() {
//        new HomePageDesktop(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
//                .getOfferWithBonusCode("1158", "4067")
//                .verifyOfferCardBonusCodeText()
//                .verifyCopiedLabel("COPIED")
//                .verifyCopiedBonusCode()
//                .verifyOfferCardFullTerms("rgba(64, 64, 64, 1)", "10px")
//                .verifyOfferCardBrandCellFullTerms("rgba(119, 119, 119, 1)", "10px")
//                .verifyOfferLearnMoreNewView("Learn More")
//                .verifyDetailsHeaderNewView("rgba(6, 6, 6, 1)", "14px")
//                .verifyDetailsMetaDataNewView("rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferDepositMethodHeaderNewView()
//                .verifyOfferDepositMethodsNewView()
//                .verifyOfferRegulatedByHeaderNewView("rgba(6, 6, 6, 1)", "14px")
//                .verifyOfferRegulatedByNameNewView("rgba(33, 37, 41, 1)", "14px")
//                .verifyOfferGalleryHeader("rgba(6, 6, 6, 1)", "14px")
//                .verifyOfferGalleryImages()
//                .verifyOfferCardContainer()
//                .verifyOfferCardTitle("rgba(6, 6, 6, 1)", "18px")
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("tick-black.svg", "rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferCardScore("rgba(6, 6, 6, 1)", "22px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(60, 163, 106, 1)", "CLAIM BONUS",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying campaign desktop")
//    public void checkCampaignSbs() {
//        new FullWidthPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
//                .getCampaignComponent()
//                .verifyCampaignContainer("1158")
//                .openListOfFilters()
//                .verifyTagToBrandRelationship();
//        getSoftAssert().assertAll();
//    }

    @Desktop
    @Test(description = "Verifying bottom section on a Default page")
    public void checkBottomSectionSbs() {
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
                .getBottomAuthorSectionComponent()
                .checkBottomAuthorContainer()
                .verifyAuthorsPhoto()
                .verifyAuthorsLink()
                .verifyExpertItems();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying footer on a Default page")
    public void checkFooterSbs() {
        new DefaultPage(DEFAULT_PAGE_SBS, DEFAULT_TITLE_SBS)
        .getFooterComponent()
                .isFooterDisplayed()
                .checkLogoInFooter()
                .areFooterLogosDisplayed()
                .verifyCopyrightSign()
                .verifyDisclaimerNotes()
                .verifyFooterMenuTitleLinks()
                .verifyFooterSubMenuTitleLinks()
                .verifyRecaptcha()
                .verifySocialMediaIcons()
                .verifySocialMediaLinks();
        getSoftAssert().assertAll();
    }
}
