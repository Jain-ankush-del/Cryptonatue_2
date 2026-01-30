package components.offer.new_offer_view;

import components.offer.Offer;
import framework.FE.elements.Button;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;

public class OfferWithBonusCode extends NewOfferView {
    private Label offerCardBonusCodeLabel;
    private Button offerCardCopyBtn;
    private Label offerCardCopiedLabel;
    private Label offerCardCopiedBonusCode;

    private String offerCardBonusCodeTooltipXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]" +
            "//div[@data-id='%s']//div[contains(@class,'offer-section')]//span";
    //div[@data-id='1158'][contains(@class, 'campaign')]//div[@data-id='4067']//div[contains(@class,'offer-section')]//span/parent::div[@class='campaign-list-item__coupon']
    private String offerCardBonusCodeLabelXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]" +
            "//div[@data-id='%s']//div[contains(@class,'offer-section')]//div[@class='campaign-list-item__coupon-cta-text']";
    //div[@data-id='1158'][contains(@class, 'campaign')]//div[@data-id='4067']//div[contains(@class,'offer-section')]//div[@class='campaign-list-item__coupon-cta-text']
    private String offerCardCopyCodeBtnXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']" +
            "//div[contains(@class,'offer-section')]//span/parent::div[@class='campaign-list-item__coupon']";
    private String offerCardCopiedLabelXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']//div[contains(@class,'offer-section')]//div[contains(@class, 'copied')]//span";
    private String offerCardCopiedBonusCodeXpath = "//div[@id='app']";

    public OfferWithBonusCode(String campaignId, String offerId) {
        super(campaignId, offerId);
        offerCardBonusCodeLabel = new Label(By.xpath(String.format(offerCardBonusCodeLabelXpath, campaignId, offerId)));
        offerCardCopyBtn = new Button(By.xpath(String.format(offerCardCopyCodeBtnXpath, campaignId, offerId)));
        offerCardCopiedLabel = new Label(By.xpath(String.format(offerCardCopiedLabelXpath, campaignId, offerId)));
        offerCardCopiedBonusCode = new Label(By.xpath(offerCardCopiedBonusCodeXpath));
    }

    public OfferWithBonusCode verifyOfferCardBonusCode(String offerCardBonusCodeBackground, String offerCardBonusCodeFontSize) {
        info("Verifying offer card bonus code tooltip");
        Label offerCardBonusCode = new Label(By.xpath(String.format(offerCardBonusCodeTooltipXpath, campaignId, offerId)));
        getSoftAssert().assertTrue(offerCardBonusCode.getCSSValue("background").contains(offerCardBonusCodeBackground),
                "Wrong offer card bonus code background color, current background is: " + offerCardBonusCode.getCSSValue("background"));
        getSoftAssert().assertTrue(offerCardBonusCode.isDisplayed(), "Offer card bonus code isn't displayed");
        getSoftAssert().assertEquals(offerCardBonusCode.getCSSValue("font-size"), offerCardBonusCodeFontSize, "Wrong offer card bonus code text font-size");
        return this;
    }

    public OfferWithBonusCode verifyOfferCardBonusCodeText() {
        info("Verifying offer card bonus code");
        getSoftAssert().assertTrue(offerCardBonusCodeLabel.isDisplayed(), "Offer card bonus code isn't displayed");
        getSoftAssert().assertNotEquals(offerCardBonusCodeLabel.getAttribute("value"), "null", "Offer card bonus code value is null");
        return this;
    }

    public OfferWithBonusCode verifyCopiedLabel(String offerCardCopiedLabelText) {
        info("Verifying copied label");
        offerCardCopyBtn.click();
        offerCardCopiedLabel.waitUntilVisible();
        getSoftAssert().assertEquals(offerCardCopiedLabel.getText(), offerCardCopiedLabelText, "Wrong copied label text");
        return this;
    }

    public OfferWithBonusCode verifyCopiedBonusCode(){
        info("Checking whether correct bonus code has been copied");
        String expectedCopiedBonusCode = offerCardBonusCodeLabel.getText();
        String actualCopiedBonusCode = offerCardCopiedBonusCode.getAttribute("bm-latest-copied-coupon-code");
        info("Bonus code which has been copied - " + actualCopiedBonusCode);
        getSoftAssert().assertEquals(expectedCopiedBonusCode, actualCopiedBonusCode, "Wrong offer copied bonus code!");
        return this;
    }
}
