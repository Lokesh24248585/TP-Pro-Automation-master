package pageobject.Reports.SLAReportingPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SLAPageObjects {

    @FindBy(xpath = "//span[contains(text(),'SLA Reporting')]")
    public WebElement lnkSLAReporting;

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//a[@name='/SLAReport/SLA/']")
    public WebElement lnkSLAReport;

    @FindBy(xpath = "//input[@id='txtButtonSearch']")
    public WebElement btnShowReport;

    @FindBy(xpath = "(//*[text()='No data to display'])[1]")
    public WebElement msgNoData;

    @FindBy(xpath = "(//button[@class='close'])[3]")
    public WebElement btnCloseCreatedBy;

    @FindBy(xpath = "(//button[@class='close'])[4]")
    public WebElement btnCloseAssignedBy;

    @FindBy(xpath = "//label[contains(text(),'Created By')]/..//a[@class='img-responsive pull-right']")
    public WebElement selectCreatedBy;

    @FindBy(xpath = "//label[contains(text(),'Assignee')]/..//a[@class='img-responsive pull-right']")
    public WebElement selectAssignee;

    @FindBy(xpath = "//input[@id='txtButtonReset']")
    public WebElement btnReset;

    @FindBy(xpath = "//label[contains(text(),'Workgroup')]//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//label[text() = ' AIE - AI Email Extraction']")
    public WebElement workGroupDropDownValueAIEmail;

    @FindBy(xpath = "//label[contains(text(),'Task Type')]//following-sibling::div//button")
    public WebElement selectTaskType;

    @FindBy(xpath = "//label[contains(text(),'Resolution SLA Filter')]//following-sibling::div//button")
    public WebElement selectResolutionFilter;

    @FindBy(xpath = "//label[contains(text(),'Response SLA Filter')]//following-sibling::div//button")
    public WebElement selectResponseFilter;

    @FindBy(xpath = "(//a[@title='Export To PDF'])")
    public WebElement btnPDF;

    @FindBy(xpath = "//button[@title='Export To Excel']")
    public WebElement btnExcel;

    @FindBy(xpath = "//span[text()= 'Created To date must be greater than Created From date.']")
    public WebElement createdDateError;

    @FindBy(xpath = "//span[text()= 'Resolution Due To date must be greater than Resolution Due From date.']")
    public WebElement resolutionDateError;

    @FindBy(xpath = "//span[text()= 'Response Due To date must be greater than Response Due From date.']")
    public WebElement responseDateError;

    @FindBy(xpath = "//label[contains(text(),'Created From')]/.//..//i")
    public WebElement createdFrom;

    @FindBy(xpath = "//div[@id='Createdt']//i")
    public WebElement createdTo;

    @FindBy(xpath = "//label[contains(text(),'Priority')]//following-sibling::div//button")
    public WebElement selectPriority;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[1]")
    public WebElement allWorkgroupsSelected;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[2]")
    public WebElement allTaskTypesSelected;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[3]")
    public WebElement allPrioritiesSelected;

    @FindBy(xpath = "//h3[text()='Tabular View']")
    public WebElement headingTabularView;

    @FindBy(xpath = "//label[contains(text(),'Search:')]//following-sibling::input")
    public WebElement txtSearch;

    @FindBy(xpath = "//select[@name='TaskPicker_length']")
    public WebElement searchResults;

    @FindBy(xpath = "//input[@id='CreatedBy']")
    public WebElement txtCreatedBy;

    @FindBy(xpath = "//input[@id='AssignedBy']")
    public WebElement txtAssignedBy;

    @FindBy(xpath = "(//label[contains(text(),'Search:')]//following-sibling::input)[2]")
    public WebElement txtSearchAssignee;

    @FindBy(xpath = "//h3[@class='box-title']")
    public WebElement headingSLAReport;

    @FindBy(xpath = "//span[@style='color:red']")
    public WebElement asterisk;

    @FindBy(xpath = "//label[contains(text(),'Resolution Due From')]/.//..//i")
    public WebElement resolutionDueFrom;

    @FindBy(xpath = "//label[contains(text(),'Resolution Due To ')]/.//..//i")
    public WebElement resolutionDueTo;

    @FindBy(xpath = "//label[contains(text(),'Response Due From')]/.//..//i")
    public WebElement responseDueFrom;

    @FindBy(xpath = "//label[contains(text(),'Response Due To')]/.//..//i")
    public WebElement responseDueTo;

    @FindBy(xpath = "(//span[contains(text(),'Please ')])[5]")
    public WebElement errormsg;

    public SLAPageObjects(WebDriver driver) {
        initElements(driver);
    }

    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}