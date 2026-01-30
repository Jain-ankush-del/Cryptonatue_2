package components.offer.new_offer_view;

import components.offer.Offer;
import framework.FE.elements.Button;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class NewOfferView extends Offer{
    private final Label offerGalleryHeader;
    private final Image offerGalleryImage;
    private final Button fullTermsBtn;
    private final Label offerCardBrandCellFullTerms;
    private final Label offerCardBrandCell;
    private String offerDetailsLabelXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='campaign-metadata__details-heading']";
    private String offerMetaDataFactXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='campaign-metadata__fact']";
    private String offerRegulatedByXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='campaign-metadata__regulated-by-heading']";
    private String offerRegulatorNameXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='campaign-metadata__regulated-by ']/span";
    private String offerDepositMethodXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='campaign-metadata__deposit-methods metadata-deposit-method']//label";
    private String offerPaymentMethodXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='campaign-metadata__deposit-methods metadata-deposit-method']//li";
    private String offerGalleryHeaderXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='brand_gallery_outer']/label";
    private String offerGalleryImageXpath = "//div[@data-id='%s']//div[contains(@data-id,'%s')]//div[@class='brand_gallery_outer']//img";
    private String offerCardBrandCellFullTermsXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']//div[@class='campaign__offer-terms-full']";
    private String offerCardBrandCellXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']//div[@class='cell_bottom']";
    private String offerCardFullTermsButton = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[@data-id='%s']//span[@class='full-terms-toggle']";
    public NewOfferView(String campaignId, String offerId) {
        super(campaignId, offerId);
        offerDetailsLabel = new Label(By.xpath(String.format(offerDetailsLabelXpath, campaignId, offerId)));
        offerMetaDataFact = new Label(By.xpath(String.format(offerMetaDataFactXpath, campaignId, offerId)));
        offerRegulatedByLabel = new Label(By.xpath(String.format(offerRegulatedByXpath, campaignId, offerId)));
        offerRegulatorNameLabel = new Label(By.xpath(String.format(offerRegulatorNameXpath, campaignId, offerId)));
        offerDepositMethod = new Label(By.xpath(String.format(offerDepositMethodXpath, campaignId, offerId)));
        offerPaymentMethod = new Label(By.xpath(String.format(offerPaymentMethodXpath, campaignId, offerId)));
        offerGalleryHeader = new Label(By.xpath(String.format(offerGalleryHeaderXpath, campaignId, offerId)));
        offerGalleryImage = new Image(By.xpath(String.format(offerGalleryImageXpath, campaignId, offerId)));
        offerCardBrandCellFullTerms = new Label(By.xpath(String.format(offerCardBrandCellFullTermsXpath, campaignId, offerId)));
        offerCardBrandCell = new Label(By.xpath(String.format(offerCardBrandCellXpath, campaignId, offerId)));
        fullTermsBtn = new Button(By.xpath(String.format(offerCardFullTermsButton, campaignId, offerId)));
    }

    public NewOfferView verifyOfferGalleryHeader(String offerGalleryHeaderColor, String offerGalleryHeaderFontSize){
        info("Checking offer Gallery header - if it's present and displayed");
        getSoftAssert().assertTrue(offerGalleryHeader.isDisplayed(), "Offer Gallery header isn't displayed");
        info("Checking offer Gallery header text");
        getSoftAssert().assertFalse(offerGalleryHeader.getText().isBlank(), "Offer Gallery header text is blank");
        info("Checking offer Gallery header font-size and color");
        getSoftAssert().assertEquals(offerGalleryHeader.getCSSValue("color"), offerGalleryHeaderColor, "Wrong offer Gallery header text color");
        getSoftAssert().assertEquals(offerGalleryHeader.getCSSValue("font-size"), offerGalleryHeaderFontSize, "Wrong offer Gallery header text font-size");
        return this;
    }

    public NewOfferView verifyOfferGalleryImages(){
        info("Checking offer gallery Images");
        getSoftAssert().assertNotEquals(offerGalleryImage.returnElementsList().size(),0, "Offer gallery Images aren't present");
        return this;
    }

    public NewOfferView verifyOfferCardFullTerms(String offerCardFullTermsColor, String offerCardFullTermsFontSize){
        info("Checking offer card Full terms button");
        getSoftAssert().assertTrue(fullTermsBtn.isDisplayed(), "Full terms button isn't displayed");
        info("Checking offer card Full terms text");
        getSoftAssert().assertFalse(fullTermsBtn.getText().isBlank(), "Full terms button text is blank");
        info("Checking offer card Full terms button text font-size and color");
        getSoftAssert().assertEquals(fullTermsBtn.getCSSValue("font-size"), offerCardFullTermsFontSize, "Wrong Full terms button text font-size");
        getSoftAssert().assertEquals(fullTermsBtn.getCSSValue("color"), offerCardFullTermsColor, "Wrong Full terms button text color");
        fullTermsBtn.click();
        return this;
    }

    public NewOfferView verifyOfferCardBrandCellFullTerms(String offerCardBrandCellFullTermsColor, String offerCardBrandCellFullTermsFontSize) {
        info("Verifying offer card brand cell");
        getSoftAssert().assertTrue(offerCardBrandCellFullTerms.isDisplayed(), "Brand cell isn't displayed");
        info("Checking offer offer card brand cell text font-size and color");
        getSoftAssert().assertEquals(offerCardBrandCellFullTerms.getCSSValue("font-size"), offerCardBrandCellFullTermsFontSize, "Wrong font-size of the cell-bottom");
        getSoftAssert().assertEquals(offerCardBrandCellFullTerms.getCSSValue("color"), offerCardBrandCellFullTermsColor, "Wrong offer card brand cell color");
        return this;
    }

    public NewOfferView verifyOfferCardBrandCell(String offerCardBrandCellColor, String offerCardBrandCellFontSize){
        info("Verifying offer card brand cell");
        getSoftAssert().assertTrue(offerCardBrandCell.isDisplayed(), "Brand cell isn't displayed");
        info("Checking offer offer card brand cell text font-size and color");
        getSoftAssert().assertEquals(offerCardBrandCell.getCSSValue("font-size"), offerCardBrandCellFontSize, "Wrong font-size of the cell-bottom");
        getSoftAssert().assertEquals(offerCardBrandCell.getCSSValue("color"), offerCardBrandCellColor, "Wrong offer card brand cell color");
        return this;
    }

    public NewOfferView verifyOfferDepositMethodHeaderNewView(){
        verifyOfferDepositMethods();
        return this;
    }

    public NewOfferView verifyOfferDepositMethodsNewView(){
        verifyOfferDepositMethods();
        return this;
    }

    public NewOfferView verifyDetailsHeaderNewView(String offerDetailsHeaderColor, String offerHeaderDetailsFontSize){
        verifyDetailsHeader(offerDetailsHeaderColor, offerHeaderDetailsFontSize);
        return this;
    }

    public NewOfferView verifyDetailsMetaDataNewView(String offerDetailsColor, String offerDetailsFontSize){
        verifyDetailsMetaData(offerDetailsColor, offerDetailsFontSize);
        return this;
    }

    public NewOfferView verifyOfferRegulatedByHeaderNewView(String regulatedByColor, String regulatedByFontSize){
        verifyOfferRegulatedByHeader(regulatedByColor, regulatedByFontSize);
        return this;
    }

    public NewOfferView verifyOfferRegulatedByNameNewView(String regulatedByNameColor, String regulatedByNameFontSize){
        verifyOfferRegulatedByName(regulatedByNameColor, regulatedByNameFontSize);
        return this;
    }

    public NewOfferView verifyOfferLearnMoreNewView(String learnMoreText){
        verifyOfferCardLearnMoreBtn(learnMoreText);
        return this;
    }

}
