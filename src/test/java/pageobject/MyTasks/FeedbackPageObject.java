package pageobject.MyTasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FeedbackPageObject {

    @FindBy(xpath = "//strong[contains(text(),'Task Summary')]")
    public WebElement pageTaskSummary;

    @FindBy(xpath = "//table[@id=\"TaskComment\"]//td[7]//a[@id='rplyAll']")
    public WebElement replyAllFirstRow;

    @FindBy(xpath = "(//a[@id=\"Reply\"])[1]")
    public WebElement replyFirstRow;

    @FindBy(id = "txtToMail")
    public WebElement txtToMail;

    @FindBy(id = "txtCcMail")
    public WebElement txtCcMail;

    @FindBy(id = "txtBCcmail")
    public WebElement txtBCcmail;

    @FindBy(id = "txtSubject")
    public WebElement txtSubject;

    @FindBy(xpath = "//input[@id='ddlCommentsTemplate']")
    public WebElement ddlCommentsTemplate;

    @FindBy(xpath = "//input[contains(@id, 'flexSwitchCheckChecked')]")
    public WebElement richTextCheckbox;

    @FindBy(xpath = "//span[text() ='Acknowledgement Email']")
    public WebElement templateAcknowledgementEmail;

    @FindBy(xpath = "//span[text() ='Out of Office']")
    public WebElement templateOutofOffice;

    @FindBy(xpath = "//span[text() ='Closure Email']")
    public WebElement templateClosureEmail;

    @FindBy(xpath = "//span[text() ='Reply with Feedback Links']")
    public WebElement templateFeedbackLinks;

    @FindBy(xpath = "//span[text() ='Capacity Issue']")
    public WebElement templateCapacityIssue;

    @FindBy(id = "txtUpdateReplyTask")
    public WebElement txtUpdateReplyTask;

    @FindBy(id = "AddComment")
    public WebElement btnUpdateAddComment;

    @FindBy(id = "txtCancelReplyTask")
    public WebElement txtCancelReplyTask;

    @FindBy(xpath = "(//div[@id='home']//table[@id='TaskComment']//td[contains(@class,'details-control')])[1]")
    public WebElement btnExpandFirstRow;

    @FindBy(xpath = "//table[@id=\"TaskComment\"]//div[@class=\"table-responsive\"]//tr[4]/td")
    public WebElement responseEmailSubject;

    @FindBy(xpath = "//label[@for = 'lblStatus']")
    public WebElement ticketStatus;

    @FindBy(xpath = "//i[@title=\"Add Comments\"]")
    public WebElement btnAddComments;

    @FindBy(id = "RetrunSearch")
    public WebElement scrollcomment;

    //Rating response
    @FindBy(id = "ddlFeedbackDurations")
    public WebElement ddlFeedbackDurations;

    @FindBy(id = "btnShowReports")
    public WebElement btnShowReports;

    @FindBy(xpath = "//input[@type='search']")
    public WebElement tableSearch;

    @FindBy(xpath = "//table[@id = 'tblClientFeedbackReport']//td[2]")
    public WebElement taskFirstRowRatingResponseTable;

    @FindBy(id = "chartdiv")
    public WebElement chartView;


    @FindBy(xpath = "//div[@id='displayReport']//div[contains(@class,'card-header')]//h5[text()='Table View']")
    public WebElement tabelView;
    //Report rating response

    @FindBy(xpath = "//span[text() ='Rating Response']")
    public WebElement lnkRatingResponseReports;

    @FindBy(id = "ddlTaskWorkGroupID")
    public WebElement ddlTaskWorkGroupID;

    @FindBy(id = "(//*[contains(@id, 'btnShowReports')])")
    public WebElement btnshow;

    @FindBy(xpath = "(//*[contains(@class, 'multiselect-selected-text')])[1]")
    public WebElement workdropdown;

    @FindBy(id = "datePickerFrom")
    public WebElement datePickerFrom;

    @FindBy(id = "MainMenu_278")
    public WebElement datePickerTo;

    @FindBy(xpath = "//input[@type='search']")
    public WebElement tableSearchReports;

    @FindBy(xpath = "//table[@id = 'tblRatingResponseReport']//td[2]")
    public WebElement taskFirstRowRatingResponseReportsTable;

    public FeedbackPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}