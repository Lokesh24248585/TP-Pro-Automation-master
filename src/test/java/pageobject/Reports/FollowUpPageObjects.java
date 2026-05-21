package pageobject.Reports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FollowUpPageObjects {

    @FindBy(xpath = "//span[contains(text(),'FollowUp Reminder Report')]")
    public WebElement lnkFollowUp;

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//h3[contains(text(),'Followup Report')]")
    public WebElement lblHeaderFollowUp;

    @FindBy(id = "TaskId")
    public WebElement txtTaskId;

    @FindBy(id = "FollowupStatus")
    public WebElement drpFollowupStatus;

    @FindBy(id = "FollowupCount")
    public WebElement drpFollowupCount;

    @FindBy(xpath = "(//*[text()='No data to display'])[1]")
    public WebElement msgNoData;

    @FindBy(xpath = "//label[contains(text(),'Search:')]//following-sibling::input")
    public WebElement txtSearch;

    @FindBy(xpath = "(//a[@title='Export To PDF'])")
    public WebElement btnPDF;

    @FindBy(id = "btnShowReports")
    public WebElement btnShowReport;

    @FindBy(id = "btnreset")
    public WebElement btnReset;

    @FindBy(xpath = "//a[@title='Export To Excel']")
    public WebElement btnExportExcel;

    @FindBy(xpath = "//h3[text()='Search Result']")
    public WebElement headingGridView;

    @FindBy(xpath = "(//label[contains(text(),'Search:')]//following-sibling::input)[3]")
    public WebElement SearchAssignee;

    @FindBy(xpath = "(//label[contains(text(),'Search:')]//following-sibling::input)[2]")
    public WebElement SearchCreatedBy;

    @FindBy(xpath = "//div[@id ='myModalAssigned_filter']//input")
    public WebElement txtSearchAssignee;

    @FindBy(id = "NotificationFrom")
    public WebElement dateNotificationFrom;

    @FindBy(id = "NotificationTo")
    public WebElement dateNotificationTo;

    @FindBy(id = "CreatedFrom")
    public WebElement createdFrom;

    @FindBy(id = "CreatedTo")
    public WebElement createdTo;

    @FindBy(xpath = "//span[text()= 'Created To date must be greater than Created From date.']")
    public WebElement dateRangeValidationMessage;

    @FindBy(xpath = "//span[text()= 'Notification To date must be greater than Notification From date.']")
    public WebElement dateRangeValidationMessageForNotification;

    @FindBy(xpath = "//label[contains(text(),'Created By')]/..//a[@class='img-responsive pull-right']")
    public WebElement selectCreatedBy;

    @FindBy(xpath = "//label[contains(text(),'Assignee')]/..//a[@class='img-responsive pull-right']")
    public WebElement selectAssignee;

    @FindBy(xpath = "//input[@id='CreatedBy']")
    public WebElement txtCreatedBy;

    @FindBy(xpath = "(//a[@title='Export To Excel'])")
    public WebElement btnExcel;

    @FindBy(xpath = "//input[@id='AssignedBy']")
    public WebElement txtAssignedBy;

    @FindBy(xpath = "(//button[@class='close'])[3]")
    public WebElement btnCloseCreatedBy;

    @FindBy(xpath = "(//button[@class='close'])[4]")
    public WebElement btnCloseAssignedBy;

    @FindBy(xpath = "//tr[@role='row']//td[1]")
    public WebElement tblTaskId;

    @FindBy(xpath = "//tr[@role='row']//td[9]")
    public WebElement tblfollowUpStatus;

    @FindBy(xpath = "//tr[@role='row']//td[8]")
    public WebElement tblfollowUpCount;

    public FollowUpPageObjects(WebDriver driver) {
        initElements(driver);
    }

    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}