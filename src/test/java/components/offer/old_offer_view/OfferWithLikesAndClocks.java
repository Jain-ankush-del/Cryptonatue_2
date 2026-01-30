package components.offer.old_offer_view;

import components.offer.Offer;
import framework.FE.elements.Button;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.stream.Collectors;

import static framework.Logger.crit;
import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class OfferWithLikesAndClocks extends OldOfferView {
    private final Button like;
    private final Label fingerParts;
    private final Label alreadyVotedNotifLabel;
    private final Label offerDateLabel;
    private String likeXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[contains(@data-id,'%s')]//div[contains(@class,'campaign')]//div[@class='like']";
    private String fingerPartsXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[contains(@data-id,'%s')]//div[contains(@class,'campaign')]//div[@class='like']/*/*";
    private String alreadyVotedNotifXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[contains(@data-id,'%s')]//div[@class='like']/parent::div/following-sibling::div[@class='ajax-notify']";
    private String offerUpdatedDateXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[contains(@data-id,'%s')]//div[contains(@class,'campaign__updated_date_text')]";

    public OfferWithLikesAndClocks(String campaignId, String offerId) {
        super(campaignId, offerId);
        like = new Button(By.xpath(String.format(likeXpath, campaignId, offerId)));
        fingerParts = new Label(By.xpath(String.format(fingerPartsXpath, campaignId, offerId)));
        alreadyVotedNotifLabel = new Label(By.xpath(String.format(alreadyVotedNotifXpath, campaignId, offerId)));
        offerDateLabel = new Label(By.xpath(String.format(offerUpdatedDateXpath, campaignId, offerId)));
    }

    public OfferWithLikesAndClocks verifyLike() {
        info("Verifying like");
        like.click();
//        fingerParts.waitUntilCSSValueIsPresent("fill");
//        getSoftAssert().assertTrue(fingerParts.getElements().stream().map(element -> element.getCssValue("fill")).collect(Collectors.toList()).contains(getTestData("finger_filling_color")),
//                "Wrong finger filling, expected value - " + getTestData("finger_filling_color") + ", but found - " + fingerParts.getAllCssValuesInWebElement("fill"));
        return this;
    }

    public OfferWithLikesAndClocks verifyTooltip() {
        info("Verifying tooltip");
        like.click();
        getSoftAssert().assertEquals(alreadyVotedNotifLabel.getText(), getTestData("ajax_notification_text"), "Wrong text of ajax notification");
        return this;
    }

        public OfferWithLikesAndClocks verifyOfferCardDate() {
        info("Verifying offer card date");
        getSoftAssert().assertTrue(offerDateLabel.isDisplayed(), "Offer card date isn't displayed");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yy");
        try {
            simpleDateFormat.parse(offerDateLabel.getText());
            info("Offer card date is: " + offerDateLabel.getText());
        } catch (ParseException e) {
            crit("Wrong offer card date format");
        }
        return this;
    }

}
