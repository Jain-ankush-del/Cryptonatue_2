package pageobject;

import framework.FE.BasePage;
import framework.FE.elements.Button;
import framework.FE.elements.Label;
import framework.FE.elements.TextBox;
import org.openqa.selenium.By;

import java.net.URL;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;

public class ContactUsPage extends BasePage {
    public ContactUsPage (URL url, String title){
        super(url, title);
    }
    private TextBox nameField = new TextBox(By.xpath("//input[@name='first-name']"));
    private TextBox lastNameField = new TextBox(By.xpath("//input[@name='last-name']"));
    private TextBox emailField = new TextBox(By.xpath("//input[@name='work-email']"));
    private TextBox phoneField = new TextBox(By.xpath("//input[@name='phone-number']"));
    private TextBox messageField = new TextBox(By.xpath("//textarea[@name='message']"));
    private TextBox companyNameField = new TextBox(By.xpath("//input[@name='company-name']"));
    private TextBox websiteUrlField = new TextBox(By.xpath("//input[@name='website-url']"));
    private Button sendBtn = new Button(By.xpath("//input[@value='Send Message']"));
    private Label messageElement = new Label(By.xpath("//form/div[contains(@class, 'response')]"));
    private Label tipMessage = new Label(By.xpath("//span[contains(@class, 'not-valid-tip')]"));
    private String expectedTipMessage = "Please fill out this field.";

    private int expextedNumberOfTipMessages = 6;

    private String successMessage = "Thank you for your message. It has been sent.";

    //"Cryptonaute Web Locator for contact us page"
    private TextBox firstName = new TextBox(By.xpath("//input[@name='first_name']"));
    private TextBox lastName = new TextBox(By.xpath("//input[@name='last_name']"));
    private TextBox companyName = new TextBox(By.xpath("//input[@name='company_name']"));
    private TextBox websiteURL = new TextBox(By.xpath("//input[@name='company_url']"));
    private TextBox workEmail = new TextBox(By.xpath("//input[@name='work_email']"));
    private TextBox confirmWorkEmail = new TextBox(By.xpath("//input[@name='work_email_confirm']"));
    private TextBox phoneNumber = new TextBox(By.xpath("//input[@name='phone_number']"));
    private TextBox message = new TextBox(By.xpath("//textarea[@name='your-message']"));
    private Button btnSubmit = new Button(By.xpath("//input[@value='Envoyer']"));
    private Label tipMessageCN = new Label(By.xpath("//span[contains(@class,'wpcf7-not-valid-tip')]"));
    private String expectedTipMessageCrypto = "Ce champ est obligatoire";
    private int expectedNumberOfTipMessagesCrypto = 6;

    public ContactUsPage submitEmptyFeedback() {
        info("Submit Empty Feedback.");
        sendBtn.click();
        return this;
    }

    public ContactUsPage enterName(String name) {
        info("Enter Name: " + name);
        nameField.sendKeys(name);
        return this;
    }

    public ContactUsPage enterLastName(String lastName) {
        info("Enter Last Name: " + lastName);
        lastNameField.sendKeys(lastName);
        return this;
    }

    public ContactUsPage enterEmail(String email) {
        info("Enter Email: " + email);
        emailField.sendKeys(email);
        return this;
    }

    public ContactUsPage enterPhone(String phone) {
        info("Enter Phone: " + phone);
        phoneField.sendKeys(phone);
        return this;
    }

    public ContactUsPage enterMessage(String message) {
        info("Enter Message: " + message);
        messageField.sendKeys(message);
        return this;
    }

    public ContactUsPage enterCompanyName(String companyName) {
        info("Enter company name: " + companyName);
        companyNameField.sendKeys(companyName);
        return this;
    }

    public ContactUsPage enterWebsiteUrl(String websiteUrl) {
        info("Enter company name: " + websiteUrl);
        websiteUrlField.sendKeys(websiteUrl);
        return this;
    }

    public ContactUsPage clickSubmitButton() {
        info("Click Submit Button.");
        sendBtn.click();
       return this;
    }

    //Cryptonaute convenience methods (new names)

    public ContactUsPage clickEmptyFeedbackCrypt() throws InterruptedException {
        info("Submit Empty Feedback.");

        btnSubmit.click();
        Thread.sleep(3000);
        return this;
    }

    public ContactUsPage enterFirstNameCrypt(String FirstNameCrypto) {
        info("Enter Name: " + FirstNameCrypto);
        firstName.sendKeys(FirstNameCrypto);
        return this;
    }

    public ContactUsPage enterSurNameCrypt(String SurNameCrypto) {
        info("Enter Last Name: " + SurNameCrypto);
        lastName.sendKeys(SurNameCrypto);
        return this;
    }
    public ContactUsPage enterCompanyNameCrypt(String company) {
        info("Enter company name: " + company);
        companyName.sendKeys(company);
        return this;
    }

    public ContactUsPage enterWebsiteUrlCrypt(String Url) {
        info("Enter company name: " + Url);
        websiteURL.sendKeys(Url);
        return this;
    }

    public ContactUsPage enterWorkEmailCrypt(String email) {
        info("Enter Work email" +email);
        workEmail.sendKeys(email);
        return this;
    }
    public ContactUsPage enterConfirmWorkEmailCrypt(String email) {
        info("Enter Confirm Work email" +email);
        confirmWorkEmail.sendKeys(email);
        return this;
    }
    public ContactUsPage enterPhoneCrypt(String phone) {
        info("Enter phone" +phone);
        phoneNumber.sendKeys(phone);
        return this;
    }

    public ContactUsPage enterMessageCrypt(String msg) {
        info("Enter Message: " + msg);
        message.sendKeys(msg);
        return this;
    }
    public ContactUsPage clickSubmitButtonCrypto() {
        info("Click Submit Button.");
        btnSubmit.click();
        return this;
    }


    public ContactUsPage checkSuccessResponseMessage(){
        info("Verifying success response message");
        messageElement.waitUntilVisible();
        messageElement.isDisplayed();
        String actualMessage = messageElement.getText();
        info("Message is: " + actualMessage);
        getSoftAssert().assertEquals(actualMessage, successMessage, "Invalid response message");
        return this;
    }

    public ContactUsPage checkErrorResponseMessage(){
        int numberOfMessages = tipMessage.returnElementsList().size();
        info("Actual number of tip messages is " + numberOfMessages);
        info("Actual tip message is " + tipMessage.getAllElementsText());
        getSoftAssert().assertTrue(numberOfMessages == expextedNumberOfTipMessages, "Invalid number of tip messages");
        info("Verifying tip message under the input fields");
        getSoftAssert().assertTrue(tipMessage.areAllElementsTextContains(expectedTipMessage), "Invalid tip message");
        return this;
    }

    public ContactUsPage checkErrorResponseMessageCrypto(){
        int numberOfMessages = tipMessageCN.returnElementsList().size();
        info("Actual number of tip messages is " + numberOfMessages);
        info("Actual tip message is " + tipMessageCN.getAllElementsText());
        getSoftAssert().assertTrue(numberOfMessages == expectedNumberOfTipMessagesCrypto, "Invalid number of tip messages");
        info("Verifying tip message under the input fields");
        getSoftAssert().assertTrue(tipMessageCN.areAllElementsTextContains(expectedTipMessageCrypto), "Invalid tip message");
        return this;
    }
}
