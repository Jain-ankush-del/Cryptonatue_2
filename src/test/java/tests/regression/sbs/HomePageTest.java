package tests.regression.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.homepage.HomePage;

import static constants.PageTitles.BASE_TITLE_SBS;
import static constants.PageUrls.BASE_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class HomePageTest extends BaseTest {

    @Desktop
    @Test(description = "Verifying latest betting news desktop")
    public void verifyLatestBettingNewsDesktopSbs() {
        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
                .getLatestBettingNewsComponent()
                .verifyLatestBettingNewsContainer()
                .verifyLatestBettingNewsTitles()
                .verifyAllLatestBettingNewsAuthorNames()
                .verifyLatestNewsSectionAuthorsAvatars()
                .verifyLatestNewsTimeStamp()
                .verifyLatestNewsTimeStampIcons()
                .verifyLatestNewsArticleTitles()
                .verifyBettingGuidesArticleTitles()
                .verifyLatestNewsMoreBtn("More News");
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying why trust section desktop")
    public void verifyWhyTrustSectionDesktopSbs() {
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

//    @Desktop
//    @Test(description = "Verifying hero banner desktop")
//    public void checkHeroBannerDesktopSbs() {
//        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
//                .getHeroBannerComponent()
//                .verifyHeroBannerImage()
//                .verifyHeroBannerTitle()
//                .verifyHeroBannerSubtitle()
//                .verifyHeroBannerButton();
//        getSoftAssert().assertAll();
//    }

//    @Desktop
//    @Test(description = "Verifying show more section desktop")
//    public void checkTheShowMoreSectionDesktopSbs() {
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

    @Desktop
    @Test(description = "Verifying header elements desktop")
    public void checkHeaderElementsDesktopSbs() {
        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
                .getHeaderComponentDesktop()
                .isLogoDisplayed()
                .verifySearchButton("Search SafeBettingSites")
                .verifyMegaMenu()
                .verifySubMenuItems()
                .getCountryOptions()
                .selectMultiSite();
        getSoftAssert().assertAll();
    }

//    @Desktop
//    @Test(description = "Verifying campaign desktop")
//    public void verifyCampaignHomePageSbs() {
//        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS_2)
//                .getCampaignComponent()
//                .verifyCampaignContainer("582")
//                .checkShowMoreOffersButton("10")
//                .verifyTagToBrandRelationship();
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying offer card with bonus code desktop")
//    public void verifyOfferCardWithBonusCodeHomePageSbs() {
//        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS_2)
//                .getOfferWithBonusCode("582", "14984")
//                .verifyOfferCardBonusCode("rgb(225, 244, 231)", "10px")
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
//                .verifyOfferCardReviewBtn("rgba(6, 6, 6, 1)", "12px")
//                .verifyOfferCardCTAButton("rgba(60, 163, 106, 1)", "VISIT SITE",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying offer card without bonus code desktop")
//    public void verifyOfferCardWithoutBonusCodeHomePageSbs() {
//        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS_2)
//                .getOfferWithoutBonusCode("582", "30177")
//                .verifyEmptyCouponCodeLabel("rgba(28, 38, 66, 1)", "10px")
//                .verifyOfferCardBrandCell("rgba(119, 119, 119, 1)", "10px")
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
//                .verifyOfferCardCTAButton("rgba(60, 163, 106, 1)", "VISIT SITE",
//                        "rgba(255, 255, 255, 1)", "16px");
//        getSoftAssert().assertAll();
//    }

    @Desktop
    @Test(description = "Verifying footer elements desktop")
    public void checkFooterElementsSbs() {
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
                .areFooterLogosDisplayed()
                .verifyFooterLinksIfProd();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying upper author section desktop")
    public void checkUpperAuthorSectionSbs() {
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

    @Desktop
    @Test(description = "Verifying Multisites shortcode section")
    public void checkMultisitesBlockSbs() {
        new HomePage(BASE_PAGE_SBS, BASE_TITLE_SBS)
                .getMultiSitesComponent()
                .verifyMSBlockContainer()
                .verifyMsBlockTitle()
                .verifyElementsAmount()
                .verifyMsBlockFlagsLinks();
        getSoftAssert().assertAll();
    }
}
