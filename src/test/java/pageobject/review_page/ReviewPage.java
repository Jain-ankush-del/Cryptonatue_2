package pageobject.review_page;

import framework.FE.BasePage;
import framework.FE.elements.*;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import java.net.URL;

import static framework.FE.browser.BrowserService.getOrCreateBrowser;
import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class ReviewPage extends BasePage {
    public ReviewPage(URL url, String title) {
        super(url, title);
    }

    private Button topNavigationAnchors = new Button(By.xpath("//div[@id='brand-page-navigation']//a[not(contains(@href, '#overview'))]"));
    private Container offerCardInBannerContainer = new Container(By.xpath("//div[contains(@class, 'review-banner-wrapper')]"));
    private Image offerCardInBannerLogo = new Image(By.xpath("//a[contains(@class,'review-banner_brand-logo-link')]"));
    private Label offerCardInBannerTitle = new Label(By.xpath("//div[@class='entry-title']"));
    private Label offerCardInBannerBrandScore = new Label(By.xpath("//div[@class='review-banner_brand-scores']/span"));
    private Label offerCardBannerBrandStarRating = new Label(By.xpath("//div[@class='review-banner_brand-scores']/img"));
    private Label offerCardBannerKeyFeatures = new Label(By.xpath("//div[@class='review-banner-wrapper']//li"));
    private Button offerCardInBannerCTAButton = new Button(By.xpath("//a[@class='review-banner_brand-cta-btn']"));

    private Container reviewGalleryContainer = new Container(By.xpath("//div[@class='review-gallery-slider-wrapper']"));
    private Image reviewGalleryImages = new Image(By.xpath("//div[@class='review-gallery-slider-wrapper']/a"));
    private String starsInputLabel = "//label[contains(@for, '%s')]";
    private Button submitReviewButton = new Button(By.xpath("//p/input[@name='submit']"));
    private Label thankYouMessage = new Label(By.xpath("//div[@id='respond']"));
    public ReviewPage checkTopNavigationAnchors(){
        info("Checking top navigation anchors");
        for (Button anchor : topNavigationAnchors.returnElementsList()){
            String expectedHeaderId = anchor.getAttribute("href").substring(anchor.getAttribute("href").indexOf("#") + 1);
            anchor.click();
            info("Currently scrolling to " + expectedHeaderId);
            Label headerToScroll = new Label(By.xpath(String.format("//div[contains(@id,'%s')]/parent::h2 | //div[contains(@id, '%s')]", expectedHeaderId, expectedHeaderId)));
            try {
                headerToScroll.waitUntilInViewport();
            } catch (TimeoutException timeoutException){
                getSoftAssert().fail("The page wasn't scrolled to necessary element after clicking " + expectedHeaderId);
            }
        }
        return this;
    }

    public ReviewPage checkOfferInBanner(){
        info("Checking offer in banner");
        info("Verifying is offer container displayed");
        getSoftAssert().assertTrue(offerCardInBannerContainer.isDisplayed(), "Offer card in banner container isn't displayed");
        info("Verifying is brand logo displayed");
        getSoftAssert().assertTrue(offerCardInBannerLogo.isDisplayed(), "Offer card in banner logo isn't displayed");
        info("Verifying is offer title displayed");
        getSoftAssert().assertTrue(offerCardInBannerTitle.isDisplayed(), "Offer title isn't displayed");
        info("Checking offer title font color");
        getSoftAssert().assertEquals(offerCardInBannerTitle.getCSSValue("color"), getTestData("offer_title_review_color"),
                "Wrong color of offer card in banner title");
        info("Verifying is brand score displayed");
        getSoftAssert().assertTrue(offerCardInBannerBrandScore.isDisplayed(), "Offer score isn't displayed");
        info("Verifying is star rating displayed");
        getSoftAssert().assertTrue(offerCardBannerBrandStarRating.isDisplayed(), "Offer star rating isn't displayed");
        info("Verifying are fey features displayed");
        getSoftAssert().assertNotEquals(offerCardBannerKeyFeatures.returnElementsList().size(), 0, "There are no key features in offer");
        getSoftAssert().assertTrue(offerCardBannerKeyFeatures.areAllElementsDisplayed(), "Not all of key features are displayed");
        info("Checking key features color");
        getSoftAssert().assertTrue(offerCardBannerKeyFeatures.areAllElementsCSSValueEqualsTo("color", getTestData("key_features_text_color_review")),
                "Wrong offer card key features color, expected " + getTestData("key_features_text_color_review")
                        + ", but found " + offerCardBannerKeyFeatures.getAllCssValues("color"));
        info("Checking is CTA button displayed");
        getSoftAssert().assertTrue(offerCardInBannerCTAButton.isDisplayed(), "There is no CTA button in offer");
        return this;
    }

    public ReviewPage checkGallery(){
        info("Checking the gallery under offer in banner");
        info("Verifying is gallery container displayed");
        getSoftAssert().assertTrue(reviewGalleryContainer.isDisplayed(), "Review gallery container isn't displayed on the page");
        info("Check if there are images in review gallery");
        getSoftAssert().assertTrue(!reviewGalleryImages.returnElementsList().isEmpty(), "There are no images in gallery");
        return this;
    }

    public ReviewPage checkReviewForm(String amountOfStarsToSet, String reviewTitle, String review, String authorName, String reviewAuthorEmail){
        info("Trying to submit feedback via review form");
        info("Trying to set amount of stars for the feedback");
        Label starsInput = new Label(By.xpath(String.format(starsInputLabel, amountOfStarsToSet)));
        starsInput.clickViaJS();
        info("Entering review title");
//        reviewTitleTextBox.sendKeysWithoutSubmit(reviewTitle);
        info("Entering review");
//        reviewTextBox.sendKeysWithoutSubmit(review);
        info("Entering review author name");
//        reviewAuthorTextBox.sendKeysWithoutSubmit(authorName);
        info("Entering review author email");
//        emailAddressTextBox.sendKeysWithoutSubmit(reviewAuthorEmail);
        info("Clicking submit button");
        submitReviewButton.click();
        info("Verifying thank you message");
        info("URL after sending review " + getOrCreateBrowser().getCurrentUrl());
        getSoftAssert().assertTrue(thankYouMessage.isDisplayed(), "Thank you message isn't displayed");
        getSoftAssert().assertEquals(thankYouMessage.getText(), "Thank You For Your Feedback! Your Comment Is Awaiting Moderation.",
                "Wrong thank you message from review");
        return this;
    }
}
