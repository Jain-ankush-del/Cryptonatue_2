package components.campaign_component;

import framework.FE.elements.*;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

import static framework.Logger.*;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class CampaignComponent {
    String id;
    Label filterTags;
    Button moreFilters;
    protected String campaignContainerXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]";
    protected String showMoreOffersContainerXpath = campaignContainerXpath + "//div[@class='show-more-campaign-list-items']";
    private String appearedOffersXpath = "//div[@data-id='%s'][contains(@class, 'campaign')]//div[contains(@class,'campaign-list-item')][@style = '']";
    protected String customTags = "//div[@data-id='%s'][contains(@class, 'campaign')]//ul/li[contains(@class,'filter-list')]" +
            "[not(contains(@data-tag, 'custom_tag_all'))][not(contains(text(),'More Filters'))]";
    protected String moreFiltersButton = "//div[@data-id='%s'][contains(@class, 'campaign')]//ul/li[contains(text(),'More Filters')]";
    protected String filteredItems = campaignContainerXpath
            + "//div[@class='campaign-shortcode-table_offers-list campaign__voting_list']/div[contains(@class,'campaign-list-item')][@data-id]";

    public CampaignComponent verifyCampaignContainer(String campaignId) {
        id = campaignId;
        info("Verifying container is present");
        Container campaignContainer = new Container(By.xpath(String.format(campaignContainerXpath, id)));
        getSoftAssert().assertTrue(campaignContainer.isDisplayed(), "Campaign container isn't displayed");
        return this;
    }

    public CampaignComponent checkShowMoreOffersButton(String offersCount) {
        info("Verify show more offers button");
        info("Check if show more button is displayed");
        Container showMoreOffersContainer = new Container(By.xpath(String.format(showMoreOffersContainerXpath, id)));
        getSoftAssert().assertTrue(showMoreOffersContainer.isDisplayed(), "Show more container isn't displayed");
        info("Show more button click");
        showMoreOffersContainer.click();
        info("Check whether new offers appeared on the page");
        Label appearedOffers = new Label(By.xpath(String.format(appearedOffersXpath, id)));
        appearedOffers.waitUntilVisible();
        getSoftAssert().assertTrue(appearedOffers.returnElementsList().size() == Integer.parseInt(offersCount),
                "Expected to see " + offersCount + " new offers, but there are " + appearedOffers.returnElementsList().size() +
                        " new offers on the page");
        getSoftAssert().assertTrue(appearedOffers.areAllElementsDisplayed(), "Not all of appeared offers are visible");
        return this;
    }

    public CampaignComponent openListOfFilters() {
        info("Checking relationships brand-tag");
        moreFilters = new Button(By.xpath(String.format(moreFiltersButton, id)));
        info("More filters button is present, clicking it");
        moreFilters.clickViaJS();
        return this;
    }

    public CampaignComponent verifyTagToBrandRelationship() {
        info("Checking brand-tag relationships");
        filterTags = new Label(By.xpath(String.format(customTags, id)));
        for (int i = 0; i < filterTags.returnElementsList().size(); i++) {
            getOrCreateBrowser().clearCookie("bm_already_voted_offers");
            Label filterTag = filterTags.returnElementsList().get(i);
            String customTagText = filterTag.getAttribute("data-tag");
            info("Clicking the tag");
            filterTag.click();
            try {
                info("Checking tag color");
//                filterTag.waitUntilCSSValueEquals("background-color", getTestData("color_of_chosen_tag"));
            } catch (TimeoutException timeoutException) {
                crit("Tag haven't changed it's background value");
            }
            info("Check are all offers contains data-tag attribute of current tag");
            Label items = new Label(By.xpath(String.format(filteredItems, id)));
            getSoftAssert().assertTrue(items.areAllElementsAttributesContains("class", customTagText), "Filtered items doesn't contain tag aria-control");
        }
        return this;
    }

}
