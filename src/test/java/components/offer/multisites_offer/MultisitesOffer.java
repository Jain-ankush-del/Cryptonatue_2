package components.offer.multisites_offer;

import components.offer.old_offer_view.OfferWithLikesAndClocks;
import framework.FE.elements.Button;
import framework.FE.elements.Container;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

import static framework.Logger.crit;
import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class MultisitesOffer {
    String id;
    private Container randomCampaignOnThePage = new Container(By.xpath("//div[@class='container']/div[contains(@class,'campaign-shortcode-table ')][1]"));
    protected String offerCardContainerXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[contains(@class, 'brand_table')]";
    private String offerCardLogoXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//img[@height='63'][@width='130']";
    private String offerUpdatedDateXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[contains(@class,'date')]//span[not(contains(@class, 'tip'))] | //div[@data-id='%s'][contains(@class, 'campaign')]//div[@class='campaign__updated_date_text']";
    private String offerCardKeyFeaturesXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[contains(@class, 'brand_table')]//div[@class='campaign-list-item_key-features']//li";
    private String offerCardScoreXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[contains(@class, 'brand_table')]//div[@class='campaign_list_item__score_text']" +
            " | //div[@class='slider_item-scores-review-section']/span";
    private String offerCardStarRatingXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//img[@class='star_rating_img skip-lazy']";
    protected String offerCardVisitSiteBtn = "//div[@data-id='%s'][contains(@class, 'campaign')]//a[contains(@class,'item_cta')]";
    private Button firstLike;
    private String firstOfferLike = "//div[@data-id='%s'][contains(@class, 'campaign')][1]//div[contains(@class,'campaign')][1]//div[@class='like']";
    private String firstFingerParts = "//div[@data-id='%s'][contains(@class, 'campaign')][1]//div[contains(@class,'campaign')][1]//div[@class='like']/*/*";
    private String alreadyVotedNotif = "//div[@data-id='%s'][contains(@class, 'campaign')][1]//div[contains(@class,'campaign-list-item')][1]//div[@class='like']/parent::div/following-sibling::div[@class='ajax-notify'] " +
            "| //div[@data-id='%s'][contains(@class, 'campaign')][1]//div[contains(@class,'campaign-fullwidth-shortcode_item')][1]//div[@class='like']/parent::div/following-sibling::div[@class='ajax-notify']";
    public MultisitesOffer verifyOfferCardContainerMultisites() {
        id = randomCampaignOnThePage.getAttribute("data-id");
        info("Verifying offer container");
        Container offerCardContainer = new Container(By.xpath(String.format(offerCardContainerXpath, id)));
        getSoftAssert().assertTrue(offerCardContainer.isDisplayed(), "Offer card isn't displayed");
        return this;
    }

    public MultisitesOffer verifyOfferCardLogo() {
        info("Verifying offer card logo");
        Image offerLogo = new Image(By.xpath(String.format(offerCardLogoXpath, id)));
        getSoftAssert().assertTrue(offerLogo.isDisplayed(), "Offer card logo isn't displayed");
        getSoftAssert().assertEquals(offerLogo.getCSSValue("width"), getTestData("offer_logo_size"), "Offer card image width is wrong");
        return this;
    }

    public MultisitesOffer verifyOfferCardDate() {
        info("Verifying offer card date");
        Label offerCardDate = new Label(By.xpath(String.format(offerUpdatedDateXpath, id, id)));
        getSoftAssert().assertTrue(offerCardDate.isDisplayed(), "Offer card date isn't displayed");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yy");
        try {
            simpleDateFormat.parse(offerCardDate.getText());
            info("Offer card date is: " + offerCardDate.getText());
        } catch (ParseException e) {
            crit("Wrong offer card date format");
        }
        return this;
    }

    public MultisitesOffer verifyOfferCardKeyFeatures() {
        info("Verifying offer card key features");
        Label offerCardKeyFeatures = new Label(By.xpath(String.format(offerCardKeyFeaturesXpath, id)));
        getSoftAssert().assertTrue(offerCardKeyFeatures.areAllElementsDisplayed(), "Key features aren't displayed");
        getSoftAssert().assertTrue(offerCardKeyFeatures.areAllElementsCSSValueContains("background", getTestData("key_features_checkmarks")), "Key features doesn't contain checkmarks");
        Label keyFeaturesText = new Label(By.xpath(String.format(offerCardKeyFeaturesXpath + "/span", id)));
        getSoftAssert().assertTrue(keyFeaturesText.areAllElementsCSSValueEqualsTo("font-size", "14px"), "Wrong font-size of the key features text");
        getSoftAssert().assertTrue(keyFeaturesText.areAllElementsCSSValueEqualsTo("color",
                        getTestData("key_features_text_color")),
                "Wrong color of the key features text, expected: " + getTestData("key_features_text_color")
                        + ", but found: " + keyFeaturesText.getAllCssValues("color"));
        return this;
    }

    public MultisitesOffer verifyOfferCardScoreMultisites() {
        info("Verifying offer card score");
        Label offerCardScore = new Label(By.xpath(String.format(offerCardScoreXpath, id)));
        getSoftAssert().assertTrue(offerCardScore.isDisplayed(), "Offer card score isn't displayed");
        getSoftAssert().assertTrue(Double.parseDouble(offerCardScore.getText()) > 0 && Double.parseDouble(offerCardScore.getText())
                <= 10, "Offer card score is > 10 or < 0");
        return this;
    }

    public MultisitesOffer verifyOfferCardStarRating() {
        info("Verifying offer card star rating");
        Label offerCardStarRating = new Label(By.xpath(String.format(offerCardStarRatingXpath, id)));
        getSoftAssert().assertTrue(offerCardStarRating.isDisplayed(), "Offer card star rating isn't displayed");
        return this;
    }

    public MultisitesOffer verifyOfferCardCTAButtonMultisites() {
        info("Verifying CTA button");
        Button ctaButton = new Button(By.xpath(String.format(offerCardVisitSiteBtn, id)));
        getSoftAssert().assertTrue(ctaButton.isDisplayed(), "Offer card CTA button isn't displayed");
        ctaButton.moveToElement();
        getSoftAssert().assertTrue(ctaButton.getCSSValue("background").contains(getTestData("cta_button_background_color"))
                | ctaButton.getCSSValue("background").contains("rgb(60, 179, 113)"), "Wrong CTA button background color, expected: "
                + getTestData("cta_button_background_color") + " but found: " + ctaButton.getCSSValue("background"));
        getSoftAssert().assertEquals(ctaButton.getCSSValue("font-size"), getTestData("cta_button_text_font_size"), "Wrong offer card CTA button text font-size");
        getSoftAssert().assertEquals(ctaButton.getCSSValue("color"), "rgba(255, 255, 255, 1)", "Wrong offer card CTA button text font-color");
        return this;
    }

    public MultisitesOffer verifyLike() {
        info("Verifying like");
        firstLike = new Button(By.xpath(String.format(firstOfferLike, id)));
        firstLike.click();
        Label fingerParts = new Label(By.xpath(String.format(firstFingerParts, id)));
//        fingerParts.waitUntilCSSValueIsPresent("fill");
//        getSoftAssert().assertTrue(fingerParts.getElements().stream().map(element -> element.getCssValue("fill")).collect(Collectors.toList()).contains(getTestData("finger_filling_color")),
//                "Wrong finger filling, expected value - " + getTestData("finger_filling_color") + ", but found - " + fingerParts.getAllCssValuesInWebElement("fill"));
        return this;
    }

    public MultisitesOffer verifyTooltip(List<String> youHaveAlreadyVotedText) {
        info("Verifying tooltip");
        firstLike.click();
        Label alreadyVotedNotifLabel = new Label(By.xpath(String.format(alreadyVotedNotif, id, id)));
        getSoftAssert().assertTrue(youHaveAlreadyVotedText.stream().anyMatch(x -> alreadyVotedNotifLabel.getText().contains(x)),
                "Wrong text of ajax notification, the text is: " + alreadyVotedNotifLabel.getText());
        return this;
    }
}
