package pageobject.Reports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AgeingReportPageObjects {

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//h5[text() = ' Ageing Report ']")
    public WebElement headerAgeingReport;

    @FindBy(xpath = "//select[@id='ddlWorkGroupList']/following-sibling::div/button")
    public WebElement workGroupDropDown;

    @FindBy(xpath = "//label[text() = ' EGD - EU GDPR']")
    public WebElement workGroupDropDownValueEGDPR;

    @FindBy(xpath = "//label[text() = ' AIE - AI Email Extraction']")
    public WebElement workGroupDropDownValueAIEmail;

    @FindBy(xpath = "//label[text() = ' AUT - Automation']")
    public WebElement workGroupDropDownValueAutomation;

    @FindBy(xpath = "//label[text() = ' ABC - ABC test']")
    public WebElement workGroupDropDownValueABCTest;

    @FindBy(xpath = "//label[text() = ' AP - Accounts Payable']")
    public WebElement workGroupDropDownValueAccountsPayable;

    @FindBy(xpath = "//label[text()='Task Type']//following-sibling::div//button/span")
    public WebElement selectTaskType;

    @FindBy(xpath = "//label[text()='Priority ']//following-sibling::div//button/span")
    public WebElement selectPriority;

    @FindBy(xpath = "(//label[text() = '  Select all'])[1]")
    public WebElement selectAllTaskType;

    @FindBy(xpath = "(//label[text() = '  Select all'])[2]")
    public WebElement selectAllPriority;

    @FindBy(id = "CreatedFrom")
    public WebElement fromDate;

    @FindBy(id = "CreatedTo")
    public WebElement toDate;

    @FindBy(xpath = "//input[@id='btnShowReports']")
    public WebElement btnShowReport;

    @FindBy(xpath = "//input[@id='CreatedBy']/./..//span")
    public WebElement btnCreatedBy;

    @FindBy(xpath = "//input[@id='AssignedBy']/./..//span")
    public WebElement btnAssignee;

    @FindBy(xpath = "//span[text()= 'Please select Created To date.']")
    public WebElement toDateValidationMessage;

    @FindBy(xpath = "//span[text()= 'Please select Task Type.']")
    public WebElement taskTypeValidationMessage;

    @FindBy(xpath = "//span[text()= 'Created To date must be greater than Created From date.']")
    public WebElement dateRangeValidationMessage;

    @FindBy(xpath = "//span[text()= 'Please select Created From date.']")
    public WebElement fromDateValidationMessage;

    @FindBy(xpath = "//span[text()= ' Please select Workgroup. ']")
    public WebElement workGroupValidationMessage;

    @FindBy(xpath = "//span[@class=\"multiselect-native-select\"]//button[contains(@class ,'disabled')]")
    public WebElement taskTypeDropDownDisabled;

    @FindBy(xpath = "//*[text() ='No data to display' or text() ='No record found']")
    public WebElement noDataMsg;

    @FindBy(xpath = "(//h4[contains(text(),'Created By')]/./../..//label[text()='Search:']//input[@type='search'])[1]")
    public WebElement textCreatedBySearch;

    @FindBy(xpath = "(//div[@id='myModalAssigned_filter']//label[text()='Search:']//input[@type='search'])[1]")
    public WebElement textAssigneeSearch;

    @FindBy(xpath = "//input[@id=' btnreset']")
    public WebElement btnReset;

    @FindBy(xpath = "//button[@title='Export To Excel']")
    public WebElement exportReportExcel;

    @FindBy(xpath = "//button[@title='Export To Pdf']")
    public WebElement exportReportPDF;

    @FindBy(xpath = "//input[@aria-controls='TaskPicker']")
    public WebElement reportTableSearch;

    @FindBy(xpath = "//button[@title='Print']")
    public WebElement printReport;

    @FindBy(xpath = "//tr[1]//td[1]")
    public WebElement tableDateTaskID;

    @FindBy(xpath = "//tr[1]//td[4]")
    public WebElement tableDateTaskStatus;

    @FindBy(xpath = "//tr[1]//td[2]")
    public WebElement tableDateTaskType;

    @FindBy(xpath = "//td[@class='td-col-6 td-row-0-col-6']")
    public WebElement tableDateTaskPriority;

    @FindBy(xpath = "//table[@id='TaskPicker']//tbody/tr[1]/td[16]")
    public WebElement tableDateTaskAgeing;

    public AgeingReportPageObjects(WebDriver driver) {
        initElements(driver);
    }

    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}