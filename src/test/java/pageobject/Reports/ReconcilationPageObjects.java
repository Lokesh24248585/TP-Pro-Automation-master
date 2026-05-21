package pageobject.Reports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ReconcilationPageObjects {

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//h5[normalize-space()='Reconciliation Report']")
    public WebElement headerTxtReconciliation;

    @FindBy(xpath = "//span[text()= 'Reconcillation']")
    public WebElement lnkReconciliation;

    @FindBy(xpath = "//label[contains(text(),'Workgroup')]//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[1]")
    public WebElement allWorkgroupsSelected;

    @FindBy(xpath = "//label[contains(.,'Workgroup')]/following-sibling::div//button")
    public WebElement workGroupDropDown;

    @FindBy(xpath = "//label[text() = ' EU GDPR']")
    public WebElement workGroupDropDownValueEUGDPR;

    @FindBy(xpath = "//label[text() = ' Automation']")
    public WebElement workGroupDropDownValueAutomation;

    @FindBy(xpath = "//label[text() = ' AI Email Extraction']")
    public WebElement workGroupDropDownValueAIEmail;

    @FindBy(xpath = "//label[text() = '  Select all']")
    public WebElement selectAllworkGrp;

    @FindBy(id = "datePickerFrom")
    public WebElement fromDate;

    @FindBy(id = "datePickerTo")
    public WebElement toDate;

    @FindBy(xpath = "//input[@id='btnShowReports']")
    public WebElement btnShowReport;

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

    @FindBy(xpath = "//h5[normalize-space()='Table View']")
    public WebElement Tabular;

    @FindBy(xpath = "//input[@type= 'search']")
    public WebElement reportTableSearch;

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

    public ReconcilationPageObjects(WebDriver driver) {
        initElements(driver);
    }

    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}