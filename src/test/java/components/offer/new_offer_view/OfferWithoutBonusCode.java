package components.offer.new_offer_view;

import components.offer.Offer;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;

public class OfferWithoutBonusCode extends NewOfferView {
    Label noBonusCodeRequiredLabel;
    private String noBonusCodeRequiredLabelXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[contains(@class,'empty-coupon-code')]";

    public OfferWithoutBonusCode(String campaignId, String offerId) {
        super(campaignId, offerId);
        noBonusCodeRequiredLabel = new Label(By.xpath(String.format(noBonusCodeRequiredLabelXpath, campaignId, offerId)));
    }

    public OfferWithoutBonusCode verifyEmptyCouponCodeLabel(String offerCardEmptyCouponCodeColor, String offerCardEmptyCouponCodeFontSize){
        info("Checking if No Coded required label is displayed");
        getSoftAssert().assertTrue(noBonusCodeRequiredLabel.isDisplayed(), "No Code required label isn't displayed");
        info("Checking No Code required text");
        getSoftAssert().assertFalse(noBonusCodeRequiredLabel.getText().isBlank(), "No Code required label text is blank");
        info("Checking No Code required text font-size and color");
        getSoftAssert().assertEquals(noBonusCodeRequiredLabel.getCSSValue("color"), offerCardEmptyCouponCodeColor
                , "Wrong No Code required label color");
        getSoftAssert().assertEquals(noBonusCodeRequiredLabel.getCSSValue("font-size"), offerCardEmptyCouponCodeFontSize
                , "Wrong No Bonus Code required label text font-size");
        return this;
    }
}
