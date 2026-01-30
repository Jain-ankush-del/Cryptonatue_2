package components;

import framework.FE.elements.BaseElement;
import framework.FE.elements.Button;
import framework.FE.elements.Container;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class ShowMoreComponent {
    private final Button showMoreLessBtn = new Button(By.xpath("//span[@class='show_more_title_button']"));
    private final Label showMoreDescription = new Label(By.xpath("//div[@class='show_more__first_text']"));
    private final Label tableTitle = new Label(By.xpath("//div[@class='show_more__table_wrapper']/preceding-sibling::h2"));
    private final Container showMoreTable = new Container(By.xpath("//div[@class='show_more__section_wrapper']//table"));
    private final Container thTableContainer = new Container(By.xpath("//div[@class='show_more__section_wrapper']//table//tr[@class='row-as-th']"));
    private final Label thTableRows = new Label(By.xpath("//div[@class='show_more__section_wrapper']//table//th"));
    private final Label trTableRows = new Label(By.xpath("//div[@class='show_more__section_wrapper']" +
            "//table//tr[not(contains(@class, 'row-as-th'))][not(contains(@style, 'display'))]"));
    private final Label tableLinks = new Label(By.xpath("//div[@class='show_more__section_wrapper']//table//a"));
    private final Label rankCells = new Label(By.xpath("//td[@class='show_more__rank_cell']"));
    private final Label brandCells = new Label(By.xpath("//td[@class='show_more__brand_cell']//a"));
    private final Label ratingCells = new Label(By.xpath("//td[@class='show_more__rating_cell']"));
    private final Button buttonCells = new Button(By.xpath("//td[@class='show_more__buttons_cell']/a"));
    public ShowMoreComponent verifyShowMoreButton() {
        info("Verifying show more button");
        getSoftAssert().assertTrue(showMoreLessBtn.isDisplayed(), "Show more button isn't displayed");
        getSoftAssert().assertEquals(showMoreLessBtn.getCSSValue("color"), getTestData("usual_state_color"), "Wrong show more button color ");
        getSoftAssert().assertEquals(showMoreLessBtn.getCSSValue("font-size"), getTestData("16px_font-size"), "Wrong font-size of show more button");
        getSoftAssert().assertEquals(showMoreLessBtn.getText(), "+ Show More", "Wrong show more button text: ");
        showMoreLessBtn.click();
        new Label(By.xpath("//div[@class='show_more__second_text']")).waitUntilVisible();
        getSoftAssert().assertEquals(showMoreLessBtn.getText(), "- Show Less", "Wrong show less button text: ");
        return this;
    }

    public ShowMoreComponent verifyDescription() {
        info("Verifying description");
        getSoftAssert().assertTrue(showMoreDescription.isDisplayed(), "Description is missing");
        return this;
    }

    public ShowMoreComponent verifyTableTitle() {
        info("Verifying table title");
        getSoftAssert().assertTrue(tableTitle.isDisplayed(), "Table title is missing");
        return this;
    }

    public ShowMoreComponent verifyTable() {
        info("Verifying table");
        getSoftAssert().assertTrue(showMoreTable.isDisplayed(), "Table is missing");
        info("Verifying table items");
        getSoftAssert().assertTrue(thTableContainer.isDisplayed(), "Th container isn't displayed");
        getSoftAssert().assertEquals(thTableRows.returnElementsList().size(), 6, "Wrong th's amount: " + thTableRows.returnElementsList().size());
        getSoftAssert().assertTrue(thTableRows.areAllElementsCSSValueEqualsTo("font-weight","700"), "Wrong th's font-weight");
        getSoftAssert().assertTrue(thTableRows.areAllElementsCSSValueEqualsTo("font-size", getTestData("th_table_font-size")), "Wrong th's font-size");
        getSoftAssert().assertEquals(trTableRows.returnElementsList().size(), 10, "Wrong tr's amount: " + trTableRows.returnElementsList().size());
        for (Label trTable : trTableRows.returnElementsList()) {
            Label tdTable = new Label(By.xpath("//div[@class='show_more__section_wrapper']" +
                    "//table//tr[not(contains(@class, 'row-as-th'))][not(contains(@style, 'display'))]/td"));
            getSoftAssert().assertEquals(tdTable.returnElementsList().size(), 60, "Wrong td's amount");
        }
        for (Label tableLink : tableLinks.returnElementsList()) {
            if (tableLink.getAttribute("href").contains("/visit")) {
                getSoftAssert().assertTrue(tableLink.getAttribute("rel").equals("nofollow sponsored"), "Table links doesn't contain nofollow sponsored");
            }
        }
        return this;
    }

    public ShowMoreComponent verifyTableCells() {
        info("Verifying cells");
        info("Verifying rank cells");
        for (int i = 0; i < rankCells.returnElementsList().size(); i++) {
            getSoftAssert().assertEquals(rankCells.returnElementsList().get(i).getText(), (i + 1) + ".", "Rank cells are not in order");
        }
        info("Verifying brand cells");
        getSoftAssert().assertTrue(brandCells.areAllElementsCSSValueEqualsTo("font-size", getTestData("brand_cells_font-size")), "Wrong brand cells font-size");
        getSoftAssert().assertTrue(brandCells.areAllElementsCSSValueEqualsTo("font-weight", "700"), "Wrong brand cells font-weight");
        info("Verifying rating cells");
        getSoftAssert().assertTrue(ratingCells.returnElementsList().stream().map(ratingCell -> new Label(By.xpath("//td[@class='show_more__rating_cell']//samp"))).allMatch(BaseElement::isDisplayed)
                , "Not all of samps are displayed in rating cells");
        getSoftAssert().assertTrue(ratingCells.returnElementsList().stream().map(ratingCell -> new Label(By.xpath("//td[@class='show_more__rating_cell']//img"))).allMatch(BaseElement::isDisplayed)
                , "Not all of images are displayed in rating cells");
        info("Verifying buttons cell");
        getSoftAssert().assertTrue(buttonCells.areAllElementsAttributesContains("target", "_blank"), "Invalid buttons links");
        return this;
    }

    public ShowMoreComponent closeShowMore() {
        showMoreLessBtn.click();
        getSoftAssert().assertEquals(showMoreLessBtn.getText(), "+ Show More");
        return this;
    }
}
