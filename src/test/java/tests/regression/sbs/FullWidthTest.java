package tests.regression.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.fullwidth_page.FullWidthPage;

import static constants.PageTitles.FULL_WIDTH_TITLE_SBS;
import static constants.PageUrls.FULL_WIDTH_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class FullWidthTest extends BaseTest {

    @Desktop
    @Test(description = "Check header on a FullWidth page")
    public void checkHeader(){
        new FullWidthPage(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
                .getHeaderComponentDesktop()
                .isHeaderDisplayed()
                .isLogoDisplayed()
//                .openCountrySwitcher()
//                .getCountryOptions()
//                .closeCountrySwitcher()
                .verifySearchButton("Search SafeBettingSites");
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Check footer on a FullWidth page")
    public void checkFooter(){
        new FullWidthPage(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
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
    @Test(description = "Verifying upper author section sbs desktop on a FullWidth page")
    public void checkUpperAuthorSectionSbs() {
        new FullWidthPage(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
                .getUpperAuthorSectionComponent()
                .verifyAuthorsPhoto()
                .verifyExpertItems()
                .verifyDate();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying disclosure on a FullWidth page desktop sbs")
    public void checkDisclosurePostPageSbs() {
        new FullWidthPage(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
                .checkDisclosureBtnContainer()
                .checkDisclosureTextAndIcon()
                .checkDisclosureButtonToolTipDesktop();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying bottom section sbs desktop on a FullWidth page")
    public void checkBottomSectionSbs() {
        new FullWidthPage(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
                .getBottomAuthorSectionComponent()
                .checkBottomAuthorContainer()
                .verifyAuthorsPhoto()
                .verifyAuthorsLink()
                .verifyExpertItems();
        getSoftAssert().assertAll();
    }

//    @Desktop
//    @Test(description = "Verifying campaign desktop")
//    public void verifyOfferCardWithLikeFullwidthPage() {
//        new FullWidthPage(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
//                .getOfferWithLikesAndClocks("212", "3368")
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
//                .verifyOfferCardTitle("rgba(6, 6, 6, 1)", "18px")
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("tick-black.svg", "rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferCardScore("rgba(33, 37, 41, 1)", "12px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardReviewBtn("rgba(6, 6, 6, 1)", "12px")
//                .verifyOfferCardCTAButton("rgba(60, 163, 106, 1)", "VISIT SITE",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying offer card with bonus code desktop")
//    public void verifyOfferCardWithBonusCodeFullwidthPage() {
//        new HomePageDesktop(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
//                .getOfferWithBonusCode("212", "3380")
//                .verifyOfferCardBonusCodeText()
//                .verifyCopiedLabel("COPIED")
//                .verifyCopiedBonusCode()
//                .verifyOfferLearnMoreNewView("Learn More")
//                .verifyOfferCardContainer()
//                .verifyOfferCardTitle("rgba(6, 6, 6, 1)", "18px")
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("tick-black.svg", "rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferCardScore("rgba(33, 37, 41, 1)", "12px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(60, 163, 106, 1)", "VISIT SITE",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying offer card without bonus code desktop")
//    public void verifyOfferCardWithoutBonusCodeHomePageDesktopSbs() {
//        new HomePageDesktop(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
//                .getOfferWithoutBonusCode("212", "3382")
//                .verifyEmptyCouponCodeLabel("rgba(28, 38, 66, 1)", "10px")
//                .verifyOfferCardBrandCell("rgba(119, 119, 119, 1)", "10px")
//                .verifyOfferLearnMoreNewView("Learn More")
//                .verifyOfferCardContainer()
//                .verifyOfferCardTitle("rgba(6, 6, 6, 1)", "18px")
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("tick-black.svg", "rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferCardScore("rgba(33, 37, 41, 1)", "12px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(60, 163, 106, 1)", "VISIT SITE",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying campaign desktop")
//    public void checkCampaignSbs() {
//        new FullWidthPage(FULL_WIDTH_PAGE_SBS, FULL_WIDTH_TITLE_SBS)
//                .getCampaignComponent()
//                .verifyCampaignContainer("212")
//                .openListOfFilters()
//                .verifyTagToBrandRelationship();
//        getSoftAssert().assertAll();
//    }
}
