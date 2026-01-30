package tests.Cryptonaute;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.ContactUsPage;

import static constants.PageTitles.CONTACT_US_TITLE_CN;
import static constants.PageUrls.CONTACT_US_PAGE_CN;
import static framework.SoftAssertService.getSoftAssert;

public class ContactUsTest extends BaseTest {

    @Desktop
    @Test(groups = "FE", description = "Verifying contact form")
    public void checkFilledContactFormCN() {
        new ContactUsPage(CONTACT_US_PAGE_CN, CONTACT_US_TITLE_CN)
                .enterFirstNameCrypt("Name")
                .enterSurNameCrypt("Last name")
                .enterCompanyNameCrypt("TestCompany inc.")
                .enterWebsiteUrlCrypt("http://testcompany.com")
                .enterWorkEmailCrypt("ff@gmail.com")
                .enterConfirmWorkEmailCrypt("ff@gmail.com")
                .enterPhoneCrypt("+447012345678")
                .enterMessageCrypt("test message")
                .clickSubmitButtonCrypto();
                //.checkSuccessResponseMessage();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(groups = "FE", description = "Verifying contact form submitting empty form")
    public void checkEmptyFormCN() throws InterruptedException {
        new ContactUsPage(CONTACT_US_PAGE_CN, CONTACT_US_TITLE_CN)
                .clickEmptyFeedbackCrypt()
                .checkErrorResponseMessageCrypto();
        getSoftAssert().assertAll();

    }
}
