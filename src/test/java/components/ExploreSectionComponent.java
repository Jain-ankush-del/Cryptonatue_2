package components;

import framework.FE.elements.*;
import org.openqa.selenium.By;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import static framework.FE.browser.BrowserService.getOrCreateBrowser;
import static framework.FE.elements.XpathHelper.chooseLocatorDependsOnENV;
import static framework.FE.elements.XpathHelper.modifyXpathIfMobile;
import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class ExploreSectionComponent {
    private Label exploreSectionTitle = new Label(By.xpath("//div[contains(@class,'explore-section')]//h2"));
    private Label exploreSectionItems = new Label(By.xpath("//li[@class='explore_section-shortcode_item']/a"));
    private Image exploreSectionImages = new Image(By.xpath("//li[@class='explore_section-shortcode_item']//img"));
    private Container exploreSectionInfoIntroContainer = new Container(By.xpath("//div[@class='intro-texts']"));
    private Label exploreSectionInfoIntroTitle =
            new Label(By.xpath(modifyXpathIfMobile("//div[contains(@class,'intro-info%s')]//div[@class='intro-title']", "-mobile")));
    private Label exploreSectionInfoIntroText =
            new Label(By.xpath(modifyXpathIfMobile("//div[@class='intro-text%s']", "-mobile")));
    private Label exploreSectionDropdownPlaceHolder = new Label(By.xpath(chooseLocatorDependsOnENV(
            "//select[@aria-label='Explore']/option[1]", "//div[@class='dropdown_menu_items_text']")));
    private Button exploreDropdownBtn = new Button(By.xpath(modifyXpathIfMobile(
            "//div[@class='intro-items%s']", "-mob")));
    private Container exploreSectionDropdownItemsContainer = new Container(By.xpath(chooseLocatorDependsOnENV(
            "//select[@aria-label='Explore']", "//div[@class='dropdown_menu_items_text']")));
    private Label exploreSectionDropdownItems = new Label(By.xpath(chooseLocatorDependsOnENV(
            "//select[@aria-label='Explore']/option", "//div[@class='explore_section-shortcode_item']")));

    public ExploreSectionComponent verifyExploreSectionTitle() {
        info("Verifying explore section title");
        getSoftAssert().assertTrue(exploreSectionTitle.isDisplayed(), "Explore section title isn't displayed");
        getSoftAssert().assertEquals(exploreSectionTitle.getCSSValue("font-size"), getTestData("title_font-size"), "Wrong explore section title font-size");
        getSoftAssert().assertEquals(exploreSectionTitle.getCSSValue("color"), getTestData("title_font-color"), "Wrong explore section title font-color");
        return this;
    }

    public ExploreSectionComponent verifyExploreSectionItems() {
        info("Verifying explore section items");
        getSoftAssert().assertEquals(exploreSectionItems.returnElementsList().size(), Integer.parseInt(getTestData("explore_section_items_amount")), "Wrong amount of explore section items");
        getSoftAssert().assertTrue(exploreSectionItems.areAllElementsDisplayed(), "Not all of explore section items are displayed");
        getSoftAssert().assertTrue(exploreSectionItems.areAllElementsCSSValueEqualsTo("font-size", getTestData("explore_section_items_font-size")), "Wrong explore items font-size");
        getSoftAssert().assertTrue(exploreSectionItems.areAllElementsCSSValueEqualsTo("color", getTestData("explore_section_items_font-color")), "Wrong explore items color, expected - " + getTestData("explore_section_items_font-color") +
                ", but found - " + exploreSectionItems.getAllCssValues("color"));
        return this;
    }

    public ExploreSectionComponent verifyExploreSectionImages() {
        info("Verifying explore section images");
        getSoftAssert().assertTrue(exploreSectionImages.areAllElementsDisplayed(), "Not all of explore items images are displayed");
        getSoftAssert().assertEquals(exploreSectionImages.returnElementsList().size(), Integer.parseInt(getTestData("explore_section_items_amount")), "Wrong amount of explore section items images");
        return this;
    }

    public ExploreSectionComponent verifyExploreSectionInfoContainer() {
        info("Verifying explore info intro container");
        getSoftAssert().assertTrue(exploreSectionInfoIntroContainer.isDisplayed(), "Info intro container isn't displayed");
        return this;
    }

    public ExploreSectionComponent verifyExploreSectionInfoTitle() {
        info("Verifying explore section info title");
        getSoftAssert().assertTrue(exploreSectionInfoIntroTitle.isDisplayed(), "Explore section info intro title isn't displayed");
        getSoftAssert().assertEquals(exploreSectionInfoIntroTitle.getCSSValue("font-size"), getTestData("info_intro_title_font-size"), "Wrong explore info intro title font-size");
        getSoftAssert().assertEquals(exploreSectionInfoIntroTitle.getCSSValue("color"), getTestData("info_intro_title_font-color"), "Wrong info intro title font-color");
        getSoftAssert().assertEquals(exploreSectionInfoIntroTitle.getText(), getTestData("info_intro_title_text"), "Wrong intro title text");
        return this;
    }

    public ExploreSectionComponent verifyExploreSectionInfoText() {
        info("Verifying explore section info text");
        getSoftAssert().assertTrue(exploreSectionInfoIntroText.isDisplayed(), "Explore section info intro text isn't displayed");
        getSoftAssert().assertEquals(exploreSectionInfoIntroText.getCSSValue("font-size"), getTestData("info_font-size"), "Wrong intro text font-size");
        getSoftAssert().assertEquals(exploreSectionInfoIntroText.getCSSValue("color"), getTestData("info_intro_title_color"), "Wrong info intro text font-color");
        return this;
    }
    public ExploreSectionComponent verifyExploreSectionWantLearnPlaceholder() {
        info("Verifying explore section want learn placeholder");
        getSoftAssert().assertEquals(exploreSectionDropdownPlaceHolder.getText(), getTestData("place_holder_text"), "Wrong explore section want learn placeholder");
        getSoftAssert().assertEquals(exploreSectionDropdownPlaceHolder.getCSSValue("color"), getTestData("place_holder_text_color"), "Wrong explore dropdown placeholder font-color");
        getSoftAssert().assertEquals(exploreSectionDropdownPlaceHolder.getCSSValue("font-size"), getTestData("place_holder_font-size"), "Wrong explore section dropdown placeholder font-size");
        info("Trying to open the dropdown");
        exploreDropdownBtn.click();
        return this;
    }

    public ExploreSectionComponent verifyExploreSectionDropdownContainer() {
        info("Verifying explore section dropdown items container");
        getSoftAssert().assertTrue(exploreSectionDropdownItemsContainer.isDisplayed(), "Explore section dropdown items container isn't displayed");
        return this;
    }

    public ExploreSectionComponent verifyExploreSectionDropdownItems() {
        info("Verifying explore section dropdown items");
        getSoftAssert().assertTrue(exploreSectionDropdownItems.areAllElementsDisplayed(), "Not all of explore section dropdown items are displayed");
        getSoftAssert().assertFalse(exploreSectionDropdownItems.areElementsContainEmptyText(), "Explore section dropdown contains an empty item");
        getSoftAssert().assertTrue(exploreSectionDropdownItems.areAllElementsCSSValueEqualsTo("font-size", "14px"), "Wrong font-size of explore section dropdown items");
        getSoftAssert().assertTrue(exploreSectionDropdownItems.areAllElementsCSSValueEqualsTo("color", "rgba(33, 37, 41, 1)"), "Wrong font-color of explore section dropdown items");
        return this;
    }
}
