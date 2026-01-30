package components;

import framework.FE.elements.*;
import org.openqa.selenium.By;

import static framework.FE.browser.BrowserService.getOrCreateBrowser;
import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class WhyTrustComponent {
    private Image whyTrustIcon = new Image(By.xpath("//div[@class='hero__trust__icon']/*"));
    private Label whyTrustQuestion = new Label(By.xpath("//div[@class='hero__trust__question']"));
    private Label whyTrustLink = new Label(By.xpath("//a[@class='hero__trust']"));
    private Label whyTrustSectionTitle = new Label(By.xpath("//div[contains(@id,'trust')]//h2"));
    private Label whyTrustSectionText = new Label(By.xpath("//div[@class='summary_text']"));
    private Label whyTrustSectionGuideItems = new Label(By.xpath("//li[@class='todo-guide-shortcode_item']"));
    private Image whyTrustAuthorAdditionalImage = new Image(By.xpath("//div[contains(@id,'trust')]//a[@class='authors_group_block__author']"));
    private Image whyTrustAdditionalLogos = new Image(By.xpath("//div[contains(@id,'trust')]//img[contains(@class,'why_trust_image_logo')]"));
    private Label whyTrustMottoText = new Label(By.xpath("//div[@class='motto-text']"));
    private Button whyTrustAboutButton = new Button(By.xpath("//a[@class='about-button']"));

    public WhyTrustComponent verifyWhyTrustTextAndLogo() {
        info("Verifying Why trust question & logo");
        getSoftAssert().assertTrue(whyTrustIcon.isDisplayed(), "Why trust icon isn't displayed");
        getSoftAssert().assertTrue(whyTrustQuestion.isDisplayed(), "Why trust question isn't displayed");
        getSoftAssert().assertEquals(whyTrustQuestion.getCSSValue("font-size"), getTestData("why_trust_anchor_font-size"), "Wrong why trust question font-size");
        return this;
    }

    public WhyTrustComponent verifyWhyTrustLink() {
        info("Verifying Why trust link");
        getSoftAssert().assertTrue(whyTrustLink.getAttribute("href").contains("#why"), "Wrong why trust anchor link");
        whyTrustLink.click();
        info("Wait while first & last why trust item are in viewport");
        whyTrustSectionText.waitUntilInViewport();
        return this;
    }

    public WhyTrustComponent verifyGuideItems() {
        info("Verifying guide items");
        getSoftAssert().assertTrue(whyTrustSectionGuideItems.areAllElementsDisplayed(), "Not all of guide items are displayed");
        getSoftAssert().assertEquals(whyTrustSectionGuideItems.returnElementsList().size(), 3, "Wrong amount of guide items in why trust section");
        getSoftAssert().assertTrue(whyTrustSectionGuideItems.areAllElementsCSSValueContains("background-image", getTestData("why_trust_guide_items_images")), "Wrong why trust guide items background images, " +
                "expected it contains - " +  getTestData("why_trust_guide_items_images")
                + ", but found - " + whyTrustSectionGuideItems.getAllCssValues("background-image"));
        return this;
    }

    public WhyTrustComponent verifyAdditionalAuthorImages() {
        info("Verifying additional author images");
        getSoftAssert().assertTrue(whyTrustAuthorAdditionalImage.areAllElementsDisplayed(), "Not all of additional author images are displayed");
        getSoftAssert().assertEquals(whyTrustAuthorAdditionalImage.returnElementsList().size(), Integer.parseInt(getTestData("additional_images_count")), "Wrong amount of additional images");
        return this;
    }

    public WhyTrustComponent verifyAdditionalLogos() {
        info("Verifying additional logos");
        getSoftAssert().assertTrue(whyTrustAdditionalLogos.areAllElementsDisplayed()
                , "Not all of additional logos are displayed");
        getSoftAssert().assertEquals(whyTrustAdditionalLogos.returnElementsList().size(), 2, "Wrong amount of additional logos");
        return this;
    }

    public WhyTrustComponent verifyMottoText() {
        info("Verifying motto text");
        getSoftAssert().assertTrue(whyTrustMottoText.isDisplayed(), "Motto text isn't displayed");
        getSoftAssert().assertEquals(whyTrustMottoText.getCSSValue("font-size"), getTestData("motto_text_font-size"), "Wrong motto text font-size");
        getSoftAssert().assertEquals(whyTrustMottoText.getCSSValue("color"), getTestData("motto_text_color"), "Wrong motto text color");
        return this;
    }

    public WhyTrustComponent verifyAboutButtonClick() {
        info("Verify why trust about button");
        getSoftAssert().assertTrue(whyTrustAboutButton.isDisplayed(), "Why trust about button isn't displayed");
        getSoftAssert().assertFalse(whyTrustAboutButton.getText().isEmpty(), "Why trust about button text is absent");
        getSoftAssert().assertTrue(whyTrustAboutButton.getAttribute("href").contains(getTestData("about_button_link")), "Why trust about button link is invalid, expected it contains " + getTestData("about_button_link") + ", but found " + whyTrustAboutButton.getAttribute("href"));
        info("Verifying about button click");
        whyTrustAboutButton.clickViaJS();
        getSoftAssert().assertEquals(getOrCreateBrowser().getListOfTabs().size(), 1, "About page was opened in a new tab");
        return this;
    }
}
