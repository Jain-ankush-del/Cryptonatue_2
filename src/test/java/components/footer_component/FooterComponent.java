package components.footer_component;

import framework.FE.elements.Label;
import framework.FE.elements.TextBox;
import org.openqa.selenium.By;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import static framework.FE.elements.XpathHelper.modifyXpathIfMobile;
import static framework.Logger.*;
import static framework.PropertyReader.ENV;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class FooterComponent {

    private final TextBox footerContainer = new TextBox(By.xpath("//footer[@class='footer-info']"));
    private final Label contactUsLnkLbl = new Label(By.xpath("//div[@class='menu-footer-menu-container']//a[contains(text(), 'Contact Us')]"));
    private final Label complaintLnkBy = new Label(By.xpath("//div[@class='menu-footer-menu-container']//a[contains(text(), 'File a complaint')]"));
    private final Label aboutUsLnkBy = new Label(By.xpath("//div[@class='menu-footer-menu-container']//a[contains(text(),'About')]"));
    private final Label logoImg = new Label(By.xpath("//footer//img[contains(@src, 'logo')] | //footer//img[contains(@src, 'footer-logo')]"));
    private final Label footerIcons = new Label(By.xpath("//div[@class='footer-logo']//img"));
    private final Label copyrightSign = new Label(By.xpath("//p[contains(text(), 'All Rights Reserved ')]"));
    private final Label disclaimerNotesLabel = new Label(By.xpath("//div[contains(@class, 'footerlast')]//div[contains(@class,'textwidget')]/p"));
    private final Label footerSocialMediaIcons = new Label(By.xpath(modifyXpathIfMobile("//div[@class='footer-icons%s']//img", " mobile")));
    private final Label socialMediaIconsLinks = new Label(By.xpath("//div[@class='footer-icons']//img/parent::a"));
    protected String footerSocialMediaIconsMobile = "//div[@class='footer-icons mobile']//img";

    protected List<String> socialMediaLinksSbs = Arrays.asList("https://www.linkedin.com/company/safebettingsites/", "https://twitter.com/SafeBettingSite", "https://www.crunchbase.com/organization/safebettingsites", "https://www.youtube.com/channel/UCdlARDuLrlbTWbmnV13i-dw", "https://www.facebook.com/profile.php?id=100095662951753");
    protected List<String> socialMediaLinksWette = Arrays.asList("https://www.linkedin.com/company/wette-de/", "https://twitter.com/wettede_",
            "https://www.crunchbase.com/organization/wette-de");
    protected List<String> disclaimerLinksHref = Arrays.asList("https://policies.google.com/privacy", "https://policies.google.com/terms");
    private static final String footerMenuTitlesXpath = "//div[contains(@class,'footer')]//p[@class='widget-title']";
    protected List<String> footerMenuTitlesTextSbs = Arrays.asList("About", "Sports", "Free Bets & Bonuses", "Safe Gambling");
    protected List<String> footerMenuTitlesTextWette = Arrays.asList("Beste Anbieter", "Beliebteste Sportarten", "Zahlungsmethoden", "Über uns");
    protected List<String> footerMenuTitlesText;

    public FooterComponent isFooterDisplayed() {
        info("Checking footer container");
        getSoftAssert().assertTrue(footerContainer.isDisplayed(), "Footer container isn't displayed");
        return this;
    }

    public FooterComponent openContactUsPage() {
        info("Open Contact Us Page.");
        contactUsLnkLbl.clickViaJS();
        return this;
    }

    public FooterComponent openComplaintPage() {
        info("Open Complaint Page.");
        complaintLnkBy.clickViaJS();
        getOrCreateBrowser().navigateBackWithClosingPopup();
        return this;
    }

    public FooterComponent verifyFooterLinksIfProd() {
        if (ENV.equals("prod")) {
            HttpURLConnection huc;
            int responseCode;
            info("Verifying footer links, it's ok if the links return < 400 or 403 or 999 status code");
            String url;
            List<Label> ctaButtonsOnThePage = new Label(By.xpath("//footer//a")).returnElementsList();
            Iterator<Label> it = ctaButtonsOnThePage.iterator();
            List brokenLinks = new ArrayList();
            while (it.hasNext()) {
                try {
                    url = it.next().getAttribute("href");
                } catch (NullPointerException npe) {
                    error("Href is empty");
                    continue;
                }
                if (url == null || url.isEmpty()) {
                    error("URL is empty");
                    continue;
                }
                try {
                    huc = (HttpURLConnection) (new URL(url).openConnection());
                    huc.setRequestMethod("HEAD");
                    huc.connect();
                    responseCode = huc.getResponseCode();
                    if (responseCode >= 400 && responseCode != 403 && responseCode != 999) {
                        brokenLinks.add(url + " is a broken link - returned " + responseCode + " status code. " +
                                "The link was found at " + getOrCreateBrowser().getCurrentUrl() + ";\n");
                    }
                    info("Current url is: " + url + " returned - " + responseCode + " status code");
                } catch (IOException e) {
                    error("The url " + url + " wasn't verified because of " + e.getCause());
                }
            }
            getSoftAssert().assertTrue(brokenLinks.isEmpty(), "Broken LINKS are: " + brokenLinks);
        }
        return this;
    }


    public FooterComponent openAboutUsPage() {
        info("Open About Us Page.");
        aboutUsLnkBy.clickViaJS();
        getOrCreateBrowser().navigateBackWithClosingPopup();
        return this;
    }

    public FooterComponent checkLogoInFooter() {
        info("Check footer logo");
        getOrCreateBrowser().scrollToFooter();
        getSoftAssert().assertTrue(logoImg.isDisplayed(), "Footer logo isn't displayed");
        info("Footer logo is present");
        return this;
    }

    public FooterComponent verifyFooterMenuTitleLinks() {
        info("Verify footer menu titles");
        Label footerMenuTitles = new Label(By.xpath(footerMenuTitlesXpath));
        if (getOrCreateBrowser().getCurrentUrl().contains("safebettingsites"))
            footerMenuTitlesText = footerMenuTitlesTextSbs;
        else if (getOrCreateBrowser().getCurrentUrl().contains("wette"))
            footerMenuTitlesText = footerMenuTitlesTextWette;
        getSoftAssert().assertTrue(footerMenuTitles.returnElementsList().size() == 4, "Wrong amount of the columns");
        getSoftAssert().assertTrue(footerMenuTitles.areAllElementsTextContains(footerMenuTitlesText), "Wrong footer menu titles, expected - " + footerMenuTitlesText.toString()
                + " but found: " + footerMenuTitles.getAllElementsText());
        footerMenuTitles.returnElementsList().forEach(footerTitles -> info("Footer menu titles are: " + footerTitles.getText()));
        return this;
    }

    public FooterComponent verifyFooterSubMenuTitleLinks() {
        List<List<String>> listOfSubtitlesList = new ArrayList<>();
        info("Verify footer menu subtitles");
        Label subMenuItemsTitle = null;
        for (String nameOfTheItem : footerMenuTitlesText) {
            subMenuItemsTitle = new Label(By.xpath(String.format(footerMenuTitlesXpath + "[contains(text(), '%s')]/parent::section//li", nameOfTheItem)));
            listOfSubtitlesList.add(subMenuItemsTitle.getAllElementsText());
        }
        if (!(listOfSubtitlesList.isEmpty())) {
            listOfSubtitlesList.forEach(list -> info("Footer subtitles: " + list));
            getSoftAssert().assertTrue(subMenuItemsTitle.areAllElementsDisplayed(), "Footer subtitles are not displayed");
            getSoftAssert().assertTrue(listOfSubtitlesList.size() == 4, "Wrong amount of subtitles");
        }
        return this;
    }

    public FooterComponent verifyCopyrightSign() {
        info("Verify copyright sign");
        getSoftAssert().assertTrue(copyrightSign.isDisplayed(), "Copyright sign isn't displayed");
        return this;
    }

    public FooterComponent areFooterLogosDisplayed() {
        info("Verify footer logos");
        getSoftAssert().assertTrue(footerIcons.areAllElementsDisplayed(), "Footer icons aren't displayed");
        info("Footer logos are displayed");
        return this;
    }

    public FooterComponent verifyDisclaimerNotes() {
        info("Verify disclaimer");
        info("Verify disclaimer notes labels");
        getSoftAssert().assertTrue(disclaimerNotesLabel.areAllElementsDisplayed(), "Disclaimer elements weren't found");
        info("Verify disclaimer notes color");
        getSoftAssert().assertTrue(disclaimerNotesLabel.areAllElementsCSSValueEqualsTo("color", "rgba(255, 255, 255, 1)"),
                "Wrong color of disclaimer");
        info("Verify disclaimer notes font-size");
        getSoftAssert().assertTrue(disclaimerNotesLabel.areAllElementsCSSValueEqualsTo("font-size", getTestData("disclaimer_font-size")),
                "Wrong fontSize of disclaimer");
        info("Disclaimer is displayed correctly");
        return this;
    }

    public FooterComponent verifyRecaptcha() {
        info("Verify recaptcha");
        String recaptchaXpath = "//section//p[contains(text(), 'reCAPTCHA')]";
        Label recaptchaLinks = new Label(By.xpath(recaptchaXpath + "/a"));
        getSoftAssert().assertTrue(recaptchaLinks.returnElementsList().size() == 2, "Wrong DOM of recaptcha");
        getSoftAssert().assertTrue(recaptchaLinks.areAllElementsAttributesContains("href", disclaimerLinksHref), "Wrong links of recaptcha");
        getSoftAssert().assertTrue(recaptchaLinks.areAllElementsCSSValueEqualsTo("color", "rgba(255, 255, 255, 1)"), "Wrong links of recaptcha");
        getSoftAssert().assertTrue(recaptchaLinks.areAllElementsCSSValueEqualsTo("font-size", getTestData("recaptcha_font-size")), "Wrong fontSize of recaptcha");
        info("Recaptcha links are: " + recaptchaLinks.getAllAttributes("href"));
        return this;
    }

    public FooterComponent verifySocialMediaIcons() {
        info("Verify Social Media Icons");
        info(footerSocialMediaIcons.returnElementsList().size() + " amount of icons");
        getSoftAssert().assertTrue(footerSocialMediaIcons.areAllElementsDisplayed(), "Social media icons aren't displayed");
        return this;
    }

    // TODO: won't work 'safebettingsites' as we don't have such links at the moment (footer)
    public FooterComponent verifySocialMediaLinks() {
        info("Verify social media icons links");
        List<String> socialMediaLinks = null;
        if (getOrCreateBrowser().getCurrentUrl().contains("safebettingsites")) socialMediaLinks = socialMediaLinksSbs;
        else if (getOrCreateBrowser().getCurrentUrl().contains("wette")) socialMediaLinks = socialMediaLinksWette;
        try {
            getSoftAssert().assertTrue(socialMediaIconsLinks.areAllElementsAttributesContains("href", socialMediaLinks),
                    "Wrong social media links in footer, expected - " + socialMediaLinks + ", but found - " + socialMediaIconsLinks.getAllAttributes("href"));
        } catch (NullPointerException nullPointerException){
            crit("Social media links list in footer threw NullPointerException because url not contains neither safebettingsites nor wette");
        }
        info("Social media links are: " + socialMediaIconsLinks.getAllAttributes("href"));
        return this;
    }
}
