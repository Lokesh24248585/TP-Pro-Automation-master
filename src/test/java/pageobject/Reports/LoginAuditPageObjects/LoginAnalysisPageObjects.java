package pageobject.Reports.LoginAuditPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginAnalysisPageObjects {

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//span[text()= 'Login Audit Trail']")
    public WebElement lnkLoginAuditTrail;

    @FindBy(xpath = "//h5[normalize-space()='Login Analysis Report']")
    public WebElement lbl_headerLoginAnalysis;

    @FindBy(xpath = "//a[contains(@name, 'LoginAnalysis')]")
    public WebElement lnkLoginAnalysis;

    @FindBy(xpath = "//label[contains(text(),'Work Group')]//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[1]")
    public WebElement allWorkgroupsSelected;

    @FindBy(xpath = "//select[@id='ddlTaskWorkGroupID']/following-sibling::div//button")
    public WebElement workGroupDropDown;

    @FindBy(xpath = "//label[text() = ' EU GDPR']")
    public WebElement workGroupDropDownValueEUGDPR;

    @FindBy(xpath = "//label[text() = ' Automation']")
    public WebElement workGroupDropDownValueAutomation;

    @FindBy(xpath = "//label[text() = ' ABC test']")
    public WebElement workGroupDropDownValueABCTest;

    @FindBy(xpath = "//label[text()='Task Type']//following-sibling::div//button/span")
    public WebElement selectTaskType;

    @FindBy(xpath = "//label[text()='Priority ']//following-sibling::div//button/span")
    public WebElement selectPriority;

    @FindBy(xpath = "//label[text() = '  Select all']")
    public WebElement selectAllworkGrp;

    @FindBy(id = "datePickerFrom")
    public WebElement fromDate;

    @FindBy(id = "datePickerTo")
    public WebElement toDate;

    @FindBy(xpath = "//input[@id='btnShowReports']")
    public WebElement btnShowReport;

    @FindBy(id = "txtFirstName")
    public WebElement txtFirstName;

    @FindBy(id = "txtLastName")
    public WebElement txtLastName;

    @FindBy(id = "txtUsername")
    public WebElement txtUsername;

    @FindBy(xpath = "//span[text() = 'Please select To Date.']")
    public WebElement toDateValidationMessage;

    @FindBy(xpath = "//span[text() = 'To date must be greater than From date.']")
    public WebElement dateRangeValidationMessage;

    @FindBy(xpath = "//span[text() = 'Please select From Date.']")
    public WebElement fromDateValidationMessage;

    @FindBy(xpath = "//span[text() = ' Please select Workgroup. ']")
    public WebElement workGroupValidationMessage;

    @FindBy(xpath = "//button[@title='Export To Excel']")
    public WebElement exportReportExcel;

    @FindBy(xpath = "//button[@title='Export To PDF']")
    public WebElement exportReportPDF;

    @FindBy(xpath = "//button[@title='Print']")
    public WebElement printReport;

    @FindBy(xpath = "//div[@id='displayReport']//h5[contains(text(),'Table View')]")
    public WebElement Tabular;

    @FindBy(xpath = "//input[@type= 'search']")
    public WebElement reportTableSearch;

    @FindBy(xpath = "//label[contains(text(),'From')]/.//..//i")
    public WebElement createdFrom;

    @FindBy(xpath = "//label[contains(text(),'To')]/.//..//i")
    public WebElement createdTo;

    @FindBy(xpath = "//select[@name='MangeWorkGroupDataTable_length']")
    public WebElement searchResults;

    @FindBy(xpath = "//tr[1]//td[1]")
    public WebElement tableDateTaskID;

    @FindBy(xpath = "//tr[1]//td[1]")
    public WebElement tableDateLastName;

    @FindBy(xpath = "//tr[1]//td[2]")
    public WebElement tableDateFirstName;

    @FindBy(xpath = "//*[text() ='No Data To Display']")
    public WebElement noDataMsg;

    @FindBy(xpath = "//tr[1]//td[3]")
    public WebElement tableDateUserName;

    @FindBy(xpath = "//tr[1]//td[4]")
    public WebElement tableDateLoginCount;

    public LoginAnalysisPageObjects(WebDriver driver) {
        initElements(driver);
    }

    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}