package pageobject.Administration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ApprovalFlowManualPageObject {

    @FindBy(xpath = "//i[@title='Add Comments']")
    public WebElement addComments;

    @FindBy(xpath = "//input[@id='chkNotifyApprover']")
    public WebElement notifyApproverUnchekedBox;

    @FindBy(xpath = "//input[@id='chkNotifyClient']")
    public WebElement notifyClientunChekedBox;

    @FindBy(xpath = "//input[@id='txtToMail']")
    public WebElement txtEmailTO;

    @FindBy(xpath = "//input[@id='txtCcMail']")
    public WebElement txtEmailCC;

    @FindBy(xpath = "//input[@id='txtBCcmail']")
    public WebElement txtEmailBCC;

    @FindBy(xpath = "//input[@id='ddlCommentsTemplate']")
    public WebElement selectTemplateDropdown;

    @FindBy(xpath = "//span[normalize-space()='Acknowledgement Email']")
    public WebElement AcknowledgementEmail;

    @FindBy(xpath = "//span[text()='Approver Mail']")
    public WebElement ApproverMail;

    @FindBy(xpath = "//div[@class='Editor-editor']//../p[text()='In case you do not have access to TrackPoint Pro, request to please reach out to your Operations Delivery Leads who will help you in getting access.']")
    public WebElement mailEditorTxt;

    @FindBy(xpath = "//div[@class='Editor-editor']")
    public WebElement mailEditorTextBox;

    @FindBy(xpath = "//button[@id='AddComment']")
    public WebElement updateCommentBtn;

    public ApprovalFlowManualPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}