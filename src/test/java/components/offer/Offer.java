package components.offer;

import framework.FE.elements.Button;
import framework.FE.elements.Container;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public abstract class Offer {
    protected String offerId;
    protected String campaignId;
    private final Container offerCardContainer;
    private final Image offerLogo;
    private final Label offerCardKeyFeatures;
    private final Button learnMoreButton;
    private final Label offerTitle;
    private final Label offerCardScore;
    private final Image offerCardStarRating;
    private final Button offerCardReview;
    private final Button offerCardCTAButton;
    protected Label offerDetailsLabel;
    protected Label offerMetaDataFact;
    protected Label offerRegulatedByLabel;
    protected Label offerRegulatorNameLabel;
    protected Label offerDepositMethod;
    protected Label offerPaymentMethod;
    protected Label offerLicense;

    private String offerLogoXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//img[contains(@alt,'Logo')]";
    private String learnMoreButtonXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[contains(@class, 'show-more')]";
    private String offerTitleLabelXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='campaign-list-item_key-features']/p";
    private String offerLicenseXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='metadata_license']//a";
    protected String offerCardContainerXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']";

    private String offerCardKeyFeaturesXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']//div[@class='campaign-list-item_key-features']//li";
    private String offerCardScoreXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']//div[@class='campaign_list_item__score_text'] " +
            "| //div[@class='slider_item-scores-review-section']/span";
    private String offerCardStarRatingXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']//img[@class='star_rating_img skip-lazy']";
    private String offerCardReadReviewUrlXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']//div[@class='read_review_url']";
    private String offerCardCTAButtonXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']//a[contains(@class,'item_cta')]";

    public Offer(String campaignId, String offerId) {
        this.offerId = offerId;
        this.campaignId = campaignId;
        offerCardContainer = new Container(By.xpath(String.format(offerCardContainerXpath, campaignId, offerId)));
        offerCardKeyFeatures = new Label(By.xpath(String.format(offerCardKeyFeaturesXpath, campaignId, offerId)));
        offerCardScore = new Label(By.xpath(String.format(offerCardScoreXpath, campaignId, offerId)));
        offerLogo = new Image(By.xpath(String.format(offerLogoXpath, campaignId, offerId)));
        offerCardStarRating = new Image(By.xpath(String.format(offerCardStarRatingXpath, campaignId, offerId)));
        offerCardReview = new Button(By.xpath(String.format(offerCardReadReviewUrlXpath, campaignId, offerId)));
        learnMoreButton = new Button(By.xpath(String.format(learnMoreButtonXpath, campaignId, offerId)));
        offerTitle = new Label(By.xpath(String.format(offerTitleLabelXpath, campaignId, offerId)));
        offerCardCTAButton = new Button(By.xpath(String.format(offerCardCTAButtonXpath, campaignId, offerId)));
        offerLicense = new Label(By.xpath(String.format(offerLicenseXpath, campaignId, offerId)));
    }

    public Offer verifyOfferCardContainer() {
        info("Verifying offer container");
        getSoftAssert().assertTrue(offerCardContainer.isDisplayed(), "Offer card isn't displayed");
        return this;
    }

    public Offer verifyOfferCardKeyFeatures(String keyFeaturesBackground, String keyFeaturesColor, String keyFeaturesFontSize) {
        info("Verifying offer card key features");
        getSoftAssert().assertTrue(offerCardKeyFeatures.areAllElementsDisplayed(), "Key features aren't displayed");
        getSoftAssert().assertTrue(offerCardKeyFeatures.areAllElementsCSSValueContains("background", keyFeaturesBackground), "Key features doesn't contain checkmarks");
        Label keyFeaturesText = new Label(By.xpath(String.format(offerCardKeyFeaturesXpath + "/span", campaignId, offerId)));
        getSoftAssert().assertTrue(keyFeaturesText.areAllElementsCSSValueEqualsTo("font-size", keyFeaturesFontSize), "Wrong font-size of the key features text");
        getSoftAssert().assertTrue(keyFeaturesText.areAllElementsCSSValueEqualsTo("color",
                        keyFeaturesColor),
                "Wrong color of the key features text, expected: " + keyFeaturesColor
                        + ", but found: " + keyFeaturesText.getAllCssValues("color"));
        return this;
    }

    public Offer verifyOfferCardScore(String offerCardScoreColor, String offerCardFontSize) {
        info("Verifying offer card score");
        getSoftAssert().assertTrue(offerCardScore.isDisplayed(), "Offer card score isn't displayed");
        getSoftAssert().assertTrue(Double.parseDouble(offerCardScore.getText()) > 0 && Double.parseDouble(offerCardScore.getText())
                <= 10, "Offer card score is > 10 or < 0");
        getSoftAssert().assertEquals(offerCardScore.getCSSValue("font-size"), offerCardFontSize, "Offers card rating score font-size is wrong");
        getSoftAssert().assertEquals(offerCardScore.getCSSValue("color"), offerCardScoreColor, "Wrong offer card score color");
        return this;
    }

    public Offer verifyOfferCardLogo() {
        info("Verifying offer card logo");
        getSoftAssert().assertTrue(offerLogo.isDisplayed(), "Offer card logo isn't displayed");
        getSoftAssert().assertEquals(offerLogo.getCSSValue("width"), getTestData("offer_logo_size"), "Offer card image width is wrong");
        return this;
    }

    public Offer verifyOfferCardStarRating() {
        info("Verifying offer card star rating");
        getSoftAssert().assertTrue(offerCardStarRating.isDisplayed(), "Offer card star rating isn't displayed");
        return this;
    }

    public Offer verifyOfferCardReviewBtn(String offerCardReviewButtonColor, String offerCardReviewButtonFontSize) {
        info("Verifying offer card review label");
        getSoftAssert().assertTrue(offerCardReview.isDisplayed(), "Offer card review button isn't dispalyed");
        Label offerCardReviewLink = new Label(By.xpath(String.format(offerCardReadReviewUrlXpath + "/a", campaignId, offerId)));
        getSoftAssert().assertEquals(offerCardReviewLink.getCSSValue("font-size"), offerCardReviewButtonFontSize, "Wrong font-size of the offer card review link");
        getSoftAssert().assertEquals(offerCardReviewLink.getCSSValue("color"), offerCardReviewButtonColor, "Wrong offer card review link color");
        return this;
    }

    public void verifyOfferCardLearnMoreBtn(String learnMoreText) {
        info("Verifying offer card learn more button");
        getSoftAssert().assertEquals(learnMoreButton.getText(), getTestData("learn_more_button_text"), "Wrong offer card learn more button text");
        learnMoreButton.click();
    }

    public Offer verifyOfferCardTitle(String offerCardTitleColor, String offerCardTitleFontSize) {
        info("Verifying offer title");
        getSoftAssert().assertTrue(offerTitle.isDisplayed(), "Offer title isn't displayed");
        getSoftAssert().assertEquals(offerTitle.getCSSValue("font-size"), offerCardTitleFontSize, "Wrong font-size of the offer card title");
        getSoftAssert().assertEquals(offerTitle.getCSSValue("color"), offerCardTitleColor, "Wrong color of the offer card title");
        return this;
    }

    public Offer verifyOfferCardCTAButton(String offerCardCTABackground, String offerCardCTAText, String offerCardCTAColor, String offerCardCTAFontSize) {
        info("Verifying CTA button");
        getSoftAssert().assertTrue(offerCardCTAButton.isDisplayed(), "Offer card CTA button isn't displayed");
        info("Checking on-hover CTA button background");
        offerCardCTAButton.moveToElement();
        getSoftAssert().assertTrue(offerCardCTAButton.getCSSValue("background-color").contains(offerCardCTABackground), "Wrong CTA button background color, expected: "
                + offerCardCTABackground + " but found: " + offerCardCTAButton.getCSSValue("background-color"));
        getSoftAssert().assertEquals(offerCardCTAButton.getText(), offerCardCTAText, "Wrong offer card CTA button text");
        info("Checking offer card CTA text font-size and color");
        getSoftAssert().assertEquals(offerCardCTAButton.getCSSValue("font-size"), offerCardCTAFontSize, "Wrong offer card CTA button text font-size");
        getSoftAssert().assertEquals(offerCardCTAButton.getCSSValue("color"), offerCardCTAColor, "Wrong offer card CTA button text font-color");
        return this;
    }

    protected void verifyOfferDepositMethodHeader(){
        info("Checking offer Deposit Method - if it's present and displayed");
        getSoftAssert().assertTrue(offerDepositMethod.isDisplayed(), "Offer deposit method isn't displayed");
        info("Checking offer Deposit Method text");
        getSoftAssert().assertFalse(offerDepositMethod.getText().isBlank(), "Offer deposit method text is blank");
        info("Checking offer Deposit Method text font-size and color");
        getSoftAssert().assertEquals(offerDepositMethod.getCSSValue("color"), "rgba(6, 6, 6, 1)", "Wrong offer Deposit Method text color");
        getSoftAssert().assertEquals(offerDepositMethod.getCSSValue("font-size"), "14px", "Wrong offer Deposit Method text font-size");
    }

    protected void verifyOfferDepositMethods(){
        info("Checking deposit methods - if this are present and displayed");
        getSoftAssert().assertTrue(offerPaymentMethod.areAllElementsDisplayed(), "Not all of deposit methods displayed");
    }

    protected void verifyDetailsHeader(String offerDetailsHeaderColor, String offerDetailsFontSize) {
        info("Checking offer details header - if it's empty");
        getSoftAssert().assertFalse(offerDetailsLabel.getText().isBlank(), "Offer details header text is absent");
        info("Checking offer details header - it's text color");
        getSoftAssert().assertTrue(offerDetailsLabel.getCSSValue("color").contains(offerDetailsHeaderColor),
                "Wrong color of offer details header, current color is: " + offerDetailsLabel.getCSSValue("color"));
        info("Checking offer details header - it's text font-size");
        getSoftAssert().assertEquals(offerDetailsLabel.getCSSValue("font-size"), offerDetailsFontSize, "Wrong font-size of offer details header");
    }

    protected void verifyDetailsMetaData(String offerDetailsColor, String offerDetailsFontSize) {
        info("Checking offer details meta data - if this are present and displayed");
        getSoftAssert().assertTrue(offerMetaDataFact.areAllElementsDisplayed(), "Not all of meta data facts are displayed");
        offerMetaDataFact.returnElementsList().forEach(fact -> info("MetaData fact is: " + fact.getText() + "\n"));
        info("Checking details meta data colors");
        getSoftAssert().assertTrue(offerMetaDataFact.areAllElementsCSSValueContains("color", offerDetailsColor),
                "Wrong color of offer meta data facts, current colors are " + offerMetaDataFact.getAllCssValues("color"));
        info("Checking meta data font-size");
        getSoftAssert().assertTrue(offerMetaDataFact.areAllElementsCSSValueEqualsTo("font-size", offerDetailsFontSize),
                "Wrong font-sizes of offer meta data facts");
    }

    protected void verifyOfferRegulatedByHeader(String regulatedByColor, String regulatedByFontSize){
        info("Checking offer Regulator header - if it's present and displayed");
        getSoftAssert().assertTrue(offerRegulatedByLabel.isDisplayed(), "Offer Regulator header isn't displayed");
        info("Checking offer Regulator header text");
        getSoftAssert().assertFalse(offerRegulatedByLabel.getText().isBlank(), "Offer Regulator header text is blank");
        info("Checking offer Regulator header text font-size and color");
        getSoftAssert().assertEquals(offerRegulatedByLabel.getCSSValue("color"), regulatedByColor, "Wrong offer Regulator header text color");
        getSoftAssert().assertEquals(offerRegulatedByLabel.getCSSValue("font-size"), regulatedByFontSize, "Wrong offer Regulator header text font-size");
    }

    protected void verifyOfferRegulatedByName(String regulatedByNameColor, String regulatedByNameFontSize){
        info("Checking offer Regulator name - if it's present and displayed");
        getSoftAssert().assertTrue(offerRegulatorNameLabel.isDisplayed(), "Offer regulator name isn't displayed");
        info("Checking offer Regulator name text");
        getSoftAssert().assertFalse(offerRegulatorNameLabel.getText().isBlank(), "Offer Regulator name text is blank");
        info("Checking offer Regulator name text font-size and color");
        getSoftAssert().assertEquals(offerRegulatorNameLabel.getCSSValue("color"), regulatedByNameColor, "Wrong offer Regulator name color");
        getSoftAssert().assertEquals(offerRegulatorNameLabel.getCSSValue("font-size"), regulatedByNameFontSize, "Wrong offer Regulator name font-size");
    }

    public Offer verifyOfferLicenseLink(){
        info("Checking offer License link - if it's present and displayed");
        getSoftAssert().assertTrue(offerLicense.isDisplayed(), "Offer license link isn't displayed");
        info("Checking offer License link text");
        getSoftAssert().assertFalse(offerLicense.getText().isBlank(), "Offer license link text is blank");
        info("Checking offer License link text color, font-size and text-decoration");
        getSoftAssert().assertEquals(offerLicense.getCSSValue("color"), "rgba(46, 54, 78, 1)", "Wrong offer license text color");
        getSoftAssert().assertEquals(offerLicense.getCSSValue("font-size"), "14px", "Wrong offer license text font-size");
        getSoftAssert().assertTrue(offerLicense.getCSSValue("text-decoration").contains("underline"), "There is no underline on license text");
        return this;
    }






}
