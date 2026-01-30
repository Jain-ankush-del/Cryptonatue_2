package tests.regression.sbs.mobile;

import framework.BaseTest;
import framework.annotations.Mobile;
import org.testng.annotations.Test;
import pageobject.homepage.HomePage;

import static constants.PageTitles.BASE_TITLE_SBS;
import static constants.PageUrls.BASE_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class HomePageMobileTest extends BaseTest {

//    @Mobile
//    @Test(description = "Verifying offer card with bonus code desktop")
//    public void verifyOfferCardWithBonusCodeHomePageDesktopSbs() {
//        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
//                .getOfferWithBonusCode("582", "26575")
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
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("tick-black.svg", "rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferCardScore("rgba(28, 38, 66, 1)", "16px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(60, 179, 113, 1)", "VISIT SITE",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }
//
//    @Mobile
//    @Test(description = "Verifying offer card without bonus code desktop")
//    public void verifyOfferCardWithoutBonusCodeHomePageDesktopSbs() {
//        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
//                .getOfferWithoutBonusCode("582", "7605")
//                .verifyEmptyCouponCodeLabel("rgba(28, 38, 66, 1)", "10px")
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
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("tick-black.svg", "rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferCardScore("rgba(28, 38, 66, 1)", "16px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(60, 179, 113, 1)", "VISIT SITE",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }

//    @Mobile
//    @Test(description = "Verifying hero banner mobile")
//    public void checkHeroBannerSbsMobile() {
//        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
//                .getHeroBannerComponent()
//                .verifyHeroBannerTitle()
//                .verifyHeroBannerSubtitle()
//                .verifyHeroBannerImage()
//                .verifyHeroBannerButton();
//        getSoftAssert().assertAll();
//    }

    @Mobile
    @Test(description = "Verifying why trust section mobile")
    public void verifyWhyTrustSectionSbsMobile() {
        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
                .getWhyTrustComponent()
                .verifyWhyTrustTextAndLogo()
                .verifyWhyTrustLink()
                .verifyGuideItems()
                .verifyAdditionalAuthorImages()
                .verifyAdditionalLogos()
                .verifyMottoText()
                .verifyAboutButtonClick();
        getSoftAssert().assertAll();
    }

//    @Mobile
//    @Test(description = "Verifying show more section mobile")
//    public void checkTheShowMoreSectionMobileSbs() {
//        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
//                .getShowMoreComponent()
//                .verifyShowMoreButton()
//                .verifyDescription()
//                .verifyTableTitle()
//                .verifyTable()
//                .verifyTableCells()
//                .closeShowMore();
//        getSoftAssert().assertAll();
//    }

    @Mobile
    @Test(description = "Verifying header elements mobile")
    public void checkHeaderElementsSbsMobile() {
        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
                .getHeaderComponentMobile()
                .isLogoDisplayed()
                .verifyMegaMenu()
                .getCountryOptions();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying footer elements mobile")
    public void checkFooterElementsSbsMobile() {
        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
                .getFooterComponent()
                .isFooterDisplayed()
                .checkLogoInFooter()
                .verifySocialMediaIcons()
                .verifySocialMediaLinks()
                .verifyFooterMenuTitleLinks()
                .verifyFooterSubMenuTitleLinks()
                .verifyCopyrightSign()
                .verifyDisclaimerNotes()
                .verifyRecaptcha()
                .areFooterLogosDisplayed();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying upper author section mobile")
    public void checkUpperAuthorSectionSbsMobile() {
        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
                .getUpperAuthorSectionComponent()
                .verifyAuthorsPhoto()
                .verifyDate()
                .verifyAuthorsLink()
                .verifyExpertItems()
                .verifyDisclaimer()
                .verifyDisclaimerButton()
                .verifyClickThePhoto();
        getSoftAssert().assertAll();
    }
}
