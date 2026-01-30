package components;

import framework.FE.elements.*;
import org.openqa.selenium.By;
import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class HeroBannerComponent {
    private final Image heroBannerImage = new Image(By.xpath("//div[@class='hero-banner__image']"));
    private final Label heroBannerTitle = new Label(By.xpath("//div[@class='hero-banner__title']"));
    private final Label heroBannerSubtitle = new Label(By.xpath("//div[@class='hero-banner__subtitle']"));
    private final Button heroBannerButton = new Button(By.xpath("//div[@class='hero-banner__button']/a"));

    public HeroBannerComponent verifyHeroBannerImage() {
        info("Verifying Hero Banner image");
        getSoftAssert().assertTrue(heroBannerImage.isDisplayed(), "Hero Banner image isn't displayed");
        getSoftAssert().assertTrue(heroBannerImage.getAttribute("src").contains(getTestData("hero_banner_image_src")), "Wrong Hero Banner image source");
        return this;
    }

    public HeroBannerComponent verifyHeroBannerTitle() {
        info("Verifying Hero Banner title");
        getSoftAssert().assertTrue(heroBannerTitle.isDisplayed(), "Hero Banner title isn't displayed");
        getSoftAssert().assertEquals(heroBannerTitle.getCSSValue("font-size"), getTestData("hero_banner_title_font_size"), "Wrong Hero Banner title font-size");
        getSoftAssert().assertEquals(heroBannerTitle.getCSSValue("color"), getTestData("hero_banner_title_color"), "Wrong Hero Banner title color");
        return this;
    }

    public HeroBannerComponent verifyHeroBannerSubtitle() {
        info("Verifying Hero Banner subtitle");
        getSoftAssert().assertTrue(heroBannerSubtitle.isDisplayed(), "Hero Banner subtitle isn't displayed");
        getSoftAssert().assertEquals(heroBannerSubtitle.getCSSValue("font-size"), getTestData("hero_banner_subtitle_font_size"), "Wrong Hero Banner subtitle font-size");
        getSoftAssert().assertEquals(heroBannerSubtitle.getCSSValue("color"), getTestData("hero_banner_subtitle_color"), "Wrong Hero Banner subtitle color");
        return this;
    }

    public HeroBannerComponent verifyHeroBannerButton() {
        info("Verifying Hero Banner button");
        getSoftAssert().assertTrue(heroBannerButton.isDisplayed(), "Hero Banner button isn't displayed");
        getSoftAssert().assertEquals(heroBannerButton.getText(), getTestData("hero_banner_button_text"), "Wrong Hero Banner button text");
        getSoftAssert().assertTrue(heroBannerButton.getAttribute("href").contains(getTestData("hero_banner_button_link")), "Wrong Hero Banner button link");
        return this;
    }
}
