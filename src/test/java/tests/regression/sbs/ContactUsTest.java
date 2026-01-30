package tests.regression.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import pageobject.ContactUsPage;
import org.testng.annotations.Test;

import static constants.PageTitles.CONTACT_US_TITLE;
import static constants.PageUrls.CONTACT_US_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class ContactUsTest extends BaseTest {

    @Desktop
    @Test(description = "Verifying contact form")
    public void checkFilledContactFormSbs() {
        new ContactUsPage(CONTACT_US_PAGE_SBS, CONTACT_US_TITLE)
                .enterName("Name")
                .enterLastName("Last name")
                .enterEmail("ff@gmail.com")
                .enterPhone("+447012345678")
                .enterMessage("test message")
                .enterCompanyName("TestCompany inc.")
                .enterWebsiteUrl("http://testcompany.com")
                .clickSubmitButton()
                .checkSuccessResponseMessage();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying contact form submitting empty form")
    public void checkEmptyFormSbs() {
        new ContactUsPage(CONTACT_US_PAGE_SBS, CONTACT_US_TITLE)
                .submitEmptyFeedback()
                .checkErrorResponseMessage();
        getSoftAssert().assertAll();
    }
}
