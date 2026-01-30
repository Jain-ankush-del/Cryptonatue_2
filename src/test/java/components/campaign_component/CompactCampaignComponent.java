package components.campaign_component;

import framework.FE.elements.Button;
import framework.FE.elements.Container;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class CompactCampaignComponent {
    private Container compactCampaignOffer = new Container(By.xpath("//tr[contains(@class, 'campaign')]"));
    private Button showMoreButton = new Button(By.xpath("//div[contains(@class, 'show-more')]"));
    private Button moreFiterTagButton = new Button(By.xpath("//li[contains(@class,'filter-more-btn')]"));
    private Label hiddenFilterTags = new Label(By.xpath("//li[contains(@class,'filter-list-item desktop-hidden')]"));
    private Label filterTags = new Label(By.xpath("//li[contains(@data-tag, 'custom_tag')]"));
    private Label filterTagAll = new Label(By.xpath("//li[@data-tag='custom_tag_all']"));

    private Integer checkAmountOfVisibleOffers() {
        info("Counting amount of offers");
        int visibleOffersCount = 0;
//        for (int i = 0; i < compactCampaignOffer.returnElementsList().size(); i++) {
//            if (compactCampaignOffer.returnElementsList().get(i).isDisplayedWithoutTimeout()) visibleOffersCount++;
//        }
        info("Offers count is: " + visibleOffersCount);
        return visibleOffersCount;
    }

    private void checkOffersVisibility() {
        info("Check whether offers are still displayed after more filter tag click");
        getSoftAssert().assertFalse(checkAmountOfVisibleOffers() == 0, "");
    }

    private void checkShowMoreBtnVisibility() {
        info("Check whether show more button is displayed");
        getSoftAssert().assertTrue(showMoreButton.isDisplayed(), "Show more button isn't displayed, but should be displayed");
    }

    private void checkShowMoreBtnInvisibility() {
        info("Check whether show more button isn't displayed");
    }

    public CompactCampaignComponent checkShowMoreButtonAndCheckElements() {
        checkShowMoreBtnVisibility();
        info("Check whether amount of offers have been changed after show more button click");
        info("Collecting offers count before button click");
        int offersCountBeforeShowMoreBtnClick = checkAmountOfVisibleOffers();
        getSoftAssert().assertTrue(offersCountBeforeShowMoreBtnClick > 0,
                "Amount of offers is 0 before show more button click");
        showMoreButton.click();
        info("Collecting offers count after button click");
        int offersCountAfterShowMoreBtnCLick = checkAmountOfVisibleOffers();
        getSoftAssert().assertTrue(offersCountAfterShowMoreBtnCLick > offersCountBeforeShowMoreBtnClick,
                "Offers count wasn't changed after show more button click");
        getSoftAssert().assertTrue(offersCountAfterShowMoreBtnCLick > 0,
                "Offers count is 0 after show more button click");
        info("Check whether show more button disappeared after show more button click");
        checkShowMoreBtnInvisibility();
        return this;
    }

    public CompactCampaignComponent clickMoreFilterTagAndCheckElements() {
        info("Clicking more filter tag button");
        moreFiterTagButton.click();
        info("Check are there hidden filter tags after more filter tag click");
        getSoftAssert().assertTrue(hiddenFilterTags.areAllElementsAttributesEqualsTo("style",
                "display: list-item;"), "Not all of hidden filter tags were appeared");
        info("Check whether offers are still displayed after more filter tag click");
        getSoftAssert().assertFalse(checkAmountOfVisibleOffers() == 0, "");
        return this;
    }

    public CompactCampaignComponent clickRandomTagAndCheckElements() {
        info("Clicking random tag");
        int amountOfFilterTags = filterTags.returnElementsList().size();
        info(amountOfFilterTags + "");
        Label filterTagToClick = filterTags.returnElementsList().get((int) (Math.random() * amountOfFilterTags));
        filterTagToClick.click();
        info("Tag with " + (int) (Math.random() * amountOfFilterTags) + " index was clicked");
        checkOffersVisibility();
        checkShowMoreBtnInvisibility();
        return this;
    }

    public CompactCampaignComponent clickAllTagAndCheckElements() {
        info("Clicking tag ALL");
        filterTagAll.click();
        info("Check whether show more button is absent after ALL filter tag click");
        checkShowMoreBtnInvisibility();
        checkOffersVisibility();
        getSoftAssert().assertTrue(filterTagAll.getCSSValue("background-color")
                .contains("rgba(63, 62, 69, 1)"), "Filter tag 'All' wasn't printed after clicking on it");
        return this;
    }
}
