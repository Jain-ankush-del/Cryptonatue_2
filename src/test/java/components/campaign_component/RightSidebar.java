package components.campaign_component;

import framework.FE.elements.Container;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import static framework.Logger.crit;
import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class RightSidebar {
    private Container rightSideBarContainer = new Container(By.xpath("//div[@class='campaign-sidebar-shortcode']"));
    private Label widgetTitle = new Label(By.xpath("//div[contains(@class,'textwidget custom-html-widget')]//p[@class='widget-title']"));
    private Label offerCards = new Label(By.xpath("//div[contains(@class,'customlink view')]/div[contains(@class,'campaign-sidebar-shortcode')][not(contains(@class,'scores-section'))]"));
    private Image brandLogos = new Image(By.xpath("//div[contains(@class,'campaign-sidebar-shortcode_list')]//img[not(contains(@class, 'star'))]"));
    private Label offerDescriptions = new Label(By.xpath("//div[contains(@class,'campaign-sidebar-shortcode_list')]//p"));
    private Label starRatingScores = new Label(By.xpath("//span[@class='campaign-sidebar-shortcode_scores'] | //div[@class='rating']"));
    private Image starRatingsIcons = new Image(By.xpath("//div[contains(@class,'campaign-sidebar-shortcode_list')]//img[contains(@class,'star_rating')]"));
    private Image clockIcons = new Image(By.xpath("//div[contains(@class,'sidebar')]//div[@class='campaign__updated_date']/*/*/parent::*"));
    private Label dateStamps = new Label(By.xpath("//div[contains(@class,'sidebar')]//div[@class='campaign__updated_date']/div[contains(@class,'date_text')]"));



    public RightSidebar checkRightSidebarContainer() {
        info("Check if right sidebar container is displayed");
        getSoftAssert().assertTrue(rightSideBarContainer.isDisplayed(), "Right sidebar container isn't displayed");
        return this;
    }

    public RightSidebar checkWidgetTitleRightSidebar() {
        info("Checking right sidebar widget title");
        getSoftAssert().assertTrue(widgetTitle.isDisplayed(), "Widget title isn;t displayed in right sidebar");
        return this;
    }

    public RightSidebar checkOfferCardsRightSidebar() {
        info("Verifying if all of offer cards are visible");
        getSoftAssert().assertTrue(offerCards.areAllElementsDisplayed(), "Not all of offer cards in right sidebar are displayed");
        return this;
    }

    public RightSidebar checkBrandLogosRightSidebar() {
        info("Verifying all of brand logos are displayed");
        getSoftAssert().assertTrue(brandLogos.areAllElementsDisplayed(), "Not all of brand logos are displayed");
        info("Verifying if brand logos amount matches offer cards amount");
        getSoftAssert().assertEquals(brandLogos.returnElementsList().size(), offerCards.returnElementsList().size(),
                "Brand logos amount doesn't match offer cards amount");
        info("Verifying if brand logos sizes are equals to 83x40px");
        getSoftAssert().assertTrue(brandLogos.areAllElementsCSSValueEqualsTo("width", getTestData("brand_logos_width_right_sidebar")), "Not all of brand logos widths are equals to"
                + getTestData("brand_logos_width_right_sidebar") + ", actual widths are " + brandLogos.getAllAttributes("width"));
        getSoftAssert().assertTrue(brandLogos.areAllElementsCSSValueEqualsTo("height", getTestData("brand_logos_height_right_sidebar")), "Not all of brand logos heights are equals to"
                + getTestData("brand_logos_width_right_sidebar") + ", actual heights are " + brandLogos.getAllAttributes("height"));
        return this;
    }

    public RightSidebar checkOffersDescriptionsRightSidebar() {
        info("Verifying if offer descriptions are displayed");
        getSoftAssert().assertTrue(offerDescriptions.areAllElementsDisplayed(), "Not all of offer descriptions are displayed");
        info("Verifying offer descriptions font-color");
        getSoftAssert().assertTrue(offerDescriptions.areAllElementsCSSValueEqualsTo("color", getTestData("offer_descriptions_right_sidebar_font_color")),
                "Wrong font-colors of the offer descriptions, expected : " + getTestData("offer_descriptions_right_sidebar_font_color") + " actual: " +
                        offerDescriptions.getAllCssValues("color"));
        info("Verifying offer descriptions font-size");
        getSoftAssert().assertTrue(offerDescriptions.areAllElementsCSSValueEqualsTo("font-size", getTestData("offer_descriptions_right_sidebar_font_size")),
                "Wrong font-sizes of the offer descriptions, expected : " + getTestData("offer_descriptions_right_sidebar_font_size") + " actual: " +
                        offerDescriptions.getAllCssValues("font-size"));
        info("Verifying offer descriptions font-weight");
        getSoftAssert().assertTrue(offerDescriptions.areAllElementsCSSValueEqualsTo("font-weight", getTestData("offer_descriptions_right_sidebar_font_weight")),
                "Wrong font-weights of the offer descriptions, expected : " + getTestData("offer_descriptions_right_sidebar_font_weight") + " actual: " +
                        offerDescriptions.getAllCssValues("font-weight"));
        return this;
    }

    public RightSidebar verifyOffersRatingScoresRightSidebar() {
        info("Verifying if rating scores are displayed");
        getSoftAssert().assertTrue(starRatingScores.areAllElementsDisplayed(), "Not all of star rating scores are displayed");
        info("Verifying rating scores amount");
        getSoftAssert().assertEquals(starRatingScores.returnElementsList().size(), offerCards.returnElementsList().size(),
                "Star ratings amount doesn't match offer cards amount");
        info("Verifying rating scores font-color");
        getSoftAssert().assertTrue(starRatingScores.areAllElementsCSSValueEqualsTo("color", getTestData("rating_scores_right_sidebar_font_color")),
                "Wrong font-colors of the score ratings, expected : " + getTestData("rating_scores_right_sidebar_font_color") + " actual: " +
                        starRatingScores.getAllCssValues("color"));
        info("Verifying rating scores font-size");
        getSoftAssert().assertTrue(starRatingScores.areAllElementsCSSValueEqualsTo("font-size", getTestData("rating_scores_right_sidebar_font_size")),
                "Wrong font-sizes of the offer descriptions, expected : " + getTestData("rating_scores_right_sidebar_font_size") + " actual: " +
                        starRatingScores.getAllCssValues("font-size"));
        info("Verifying rating scores font-weight");
        getSoftAssert().assertTrue(starRatingScores.areAllElementsCSSValueEqualsTo("font-weight", getTestData("rating_scores_right_sidebar_font_weight")),
                "Wrong font-weights of the offer descriptions, expected : " + getTestData("rating_scores_right_sidebar_font_weight") + " actual: " +
                        starRatingScores.getAllCssValues("font-weight"));
        return this;
    }

    public RightSidebar verifyOfferRatingStarsRightSidebar() {
        info("Verifying star icons");
        getSoftAssert().assertTrue(starRatingsIcons.areAllElementsDisplayed(), "Not all of star rating icons are displayed");
        info("Verifying if star rating icons amount matches offer cards amount");
        getSoftAssert().assertEquals(starRatingsIcons.returnElementsList().size(), starRatingsIcons.returnElementsList().size(),
                "Star ratings icons amount doesn't match offer cards amount");
        return this;
    }

    public RightSidebar verifyClockIconsRightSidebar() {
        info("Verifying clock icons");
        info("Verifying if clock icons size equals to 12x12 px");
        getSoftAssert().assertTrue(clockIcons.areAllElementsCSSValueEqualsTo("width", getTestData("clock_icons_right_sidebar_width")),
                "Not all of clock icons width equals to " + getTestData("clock_icons_right_sidebar_width"));
        getSoftAssert().assertTrue(clockIcons.areAllElementsCSSValueEqualsTo("height", getTestData("clock_icons_right_sidebar_height")),
                "Not all of clock icons height equals to " + getTestData("clock_icons_right_sidebar_height"));
        return this;
    }

    public RightSidebar verifyDateStampsRightSidebar() {
        info("Verifying dates are displayed");
        getSoftAssert().assertTrue(dateStamps.areAllElementsDisplayed(), "Not all of date stamps are displayed");
        info("Verifying date stamp format");
        List<String> dates = dateStamps.getAllElementsText();
        for (String date : dates) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yy");
            try {
                simpleDateFormat.parse(date);
                info("Author section date: " + date);
            } catch (ParseException e) {
                crit("Wrong Author section date format, date is: " + date);
            }
        }
        info("Verifying date stamp font-color");
        getSoftAssert().assertTrue(dateStamps.areAllElementsCSSValueEqualsTo("color", getTestData("date_stamps_right_sidebar_font_color")),
                "Wrong font-colors of the date stamps, expected : " + getTestData("date_stamps_right_sidebar_font_color") + " actual: " +
                        dateStamps.getAllCssValues("color"));
        info("Verifying date stamp font-size");
        getSoftAssert().assertTrue(dateStamps.areAllElementsCSSValueEqualsTo("font-size", getTestData("date_stamps_right_sidebar_font_size")),
                "Wrong font-sizes of the date stamps, expected : " + getTestData("date_stamps_right_sidebar_font_size") + " actual: " +
                        dateStamps.getAllCssValues("font-size"));
        info("Verifying date stamp font-weight");
        getSoftAssert().assertTrue(dateStamps.areAllElementsCSSValueEqualsTo("font-weight", getTestData("date_stamps_right_sidebar_font_weight")),
                "Wrong font-weights of the date stamps, expected : " + getTestData("date_stamps_right_sidebar_font_weight") + " actual: " +
                        dateStamps.getAllCssValues("font-weight"));
        return this;
    }
}
