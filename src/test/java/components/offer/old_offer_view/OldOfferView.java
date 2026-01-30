package components.offer.old_offer_view;

import components.offer.Offer;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

public class OldOfferView extends Offer {

    private String offerDetailsLabelXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='metadata-deposit-method']/label";
    private String offerMetaDataFactXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//label[@class='mindepst_method']";
    private String offerRegulatedByXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='metadata-regulated']/label";
    private String offerRegulatorNameXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='metadata-regulated']/span";
    private String offerDepositMethodXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='campaign-metadata__deposit-methods metadata-deposit-method']//label";

    public OldOfferView(String campaignId, String offerId) {
        super(campaignId, offerId);
        offerDetailsLabel = new Label(By.xpath(String.format(offerDetailsLabelXpath, campaignId, offerId)));
        offerMetaDataFact = new Label(By.xpath(String.format(offerMetaDataFactXpath, campaignId, offerId)));
        offerRegulatedByLabel = new Label(By.xpath(String.format(offerRegulatedByXpath, campaignId, offerId)));
        offerRegulatorNameLabel = new Label(By.xpath(String.format(offerRegulatorNameXpath, campaignId, offerId)));
        offerDepositMethod = new Label(By.xpath(String.format(offerDepositMethodXpath, campaignId, offerId)));
    }

    public OldOfferView verifyDetailsHeaderOldView(String offerDetailsHeaderColor, String offerDetailsFontSize){
        verifyDetailsHeader(offerDetailsHeaderColor, offerDetailsFontSize);
        return this;
    }

    public OldOfferView verifyDetailsMetaDataOldView(String offerDetailsColor, String offerDetailsFontSize){
        verifyDetailsMetaData(offerDetailsColor, offerDetailsFontSize);
        return this;
    }

    public OldOfferView verifyOfferRegulatedByHeaderOldView(String regulatedByColor, String regulatedByFontSize){
        verifyOfferRegulatedByHeader(regulatedByColor, regulatedByFontSize);
        return this;
    }

    public OldOfferView verifyOfferRegulatedByNameOldView(String regulatedByNameColor, String regulatedByNameFontSize){
        verifyOfferRegulatedByName(regulatedByNameColor, regulatedByNameFontSize);
        return this;
    }

    public OldOfferView verifyOfferLearnMoreOldView(String learnMoreText){
        verifyOfferCardLearnMoreBtn(learnMoreText);
        return this;
    }
}
