package components;

import framework.FE.elements.Container;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import static framework.Logger.*;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class BottomAuthorSectionComponent {

    String name;
    private Container bottomAuthorContainer = new Container(By.xpath("//div[contains(@class,'col-12 author-info-box')]"));
    private Image authorPhoto = new Image(By.xpath("//div[contains(@class,'col-12 author-info-box')]//div[contains(@class,'author-avatar')]//img[contains(@src,'gravatar') or contains(@class,avatar)]"));
    private Label authorName = new Label(By.xpath("//div[contains(@class,'col-12 author-info-box')]//div[@class='author_section__name']"));
    private Label authorExpertLabel = new Label(By.xpath("//div[contains(@class,'col-12 author-info-box')]//div[@class='author_section__label__wrapper']//div[@class='author_section__label']"));
    private Image authorExpertIcon = new Image(By.xpath("//div[contains(@class,'col-12 author-info-box')]//div[@class='author_section__label__wrapper']//div[@class='author_section__label_icon']"));


    public BottomAuthorSectionComponent checkBottomAuthorContainer(){
        info("Verifying if bottom author container is displayed");
        getSoftAssert().assertTrue(bottomAuthorContainer.isDisplayed(), "Bottom author container isn't displayed");
        return this;
    }
    public BottomAuthorSectionComponent verifyAuthorsPhoto() {
        info("Verify author avatar");
        getSoftAssert().assertTrue(authorPhoto.isDisplayed(), "Author photo isn't displayed");
        getSoftAssert().assertEquals(authorPhoto.getCSSValue("width"), getTestData("bottom_author_photo_width"), "Wrong author photo width");
        getSoftAssert().assertEquals(authorPhoto.getCSSValue("height"), getTestData("bottom_author_photo_height"), "Wrong author photo height");
        return this;
    }

    public BottomAuthorSectionComponent verifyAuthorsLink() {
        info("Verify author page link");
        getSoftAssert().assertEquals(authorName.getCSSValue("font-weight"), "700", "Wrong author name font-weight");
        getSoftAssert().assertEquals(authorName.getCSSValue("font-size"), getTestData("bottom_author_name_font-size"), "Wrong author name font-size");
        return this;
    }

    public BottomAuthorSectionComponent verifyExpertItems() {
        info("Verify author section label");
        getSoftAssert().assertTrue(authorExpertLabel.isDisplayed(), "Author section label isn't displayed");
        info("Verify author section image");
        getSoftAssert().assertTrue(authorExpertIcon.isDisplayed(), "Author section image isn't displayed");
        return this;
    }

}
