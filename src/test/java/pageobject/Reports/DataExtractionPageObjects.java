package pageobject.Reports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DataExtractionPageObjects {

    @FindBy(xpath = "//span[contains(text(),'Data Extraction')]")
    public WebElement lnkDataExtraction;

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "(//*[text()='No data to display'])[1]")
    public WebElement msgNoData;

    @FindBy(xpath = "//input[@id='btnSearch']")
    public WebElement btnShowReport;

    @FindBy(xpath = "//input[@id='btnReset']")
    public WebElement btnReset;

    @FindBy(xpath = "//button[@title='Export To Excel']")
    public WebElement btnExportExcel;

    @FindBy(xpath = "//h5[normalize-space()='Search Result']")
    public WebElement headingGridView;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[1]")
    public WebElement allWorkgroupsSelected;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[3]")
    public WebElement allTaskTypesSelected;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[2]")
    public WebElement allTaskFieldsSelected;

    @FindBy(xpath = "//label[contains(text(),'Search:')]//following-sibling::input")
    public WebElement txtSearch;

    @FindBy(xpath = "//select[@name='tbleDataExtraction_length']")
    public WebElement searchResults;

    @FindBy(xpath = "(//label[contains(text(),'Search:')]//following-sibling::input)[2]")
    public WebElement txtSearchAssignee;

    @FindBy(xpath = "//label[contains(text(),'Updated From')]/.//..//i")
    public WebElement updatedFrom;

    @FindBy(xpath = "//label[contains(text(),'Updated To')]/.//..//i")
    public WebElement updatedTo;

    @FindBy(xpath = "//label[contains(text(),'Resolution Due From')]/.//..//i")
    public WebElement resolutionDueFrom;

    @FindBy(xpath = "//label[contains(text(),'Resolution Due To ')]/.//..//i")
    public WebElement resolutionDueTo;

    @FindBy(xpath = "//label[contains(text(),'Response Due From')]/.//..//i")
    public WebElement responseDueFrom;

    @FindBy(xpath = "//label[contains(text(),'Response Due To')]/.//..//i")
    public WebElement responseDueTo;

    @FindBy(xpath = "//label[contains(text(),'Created From')]/.//..//i")
    public WebElement createdFrom;

    @FindBy(xpath = "//label[contains(text(),'Created To ')]/.//..//i")
    public WebElement createdTo;

    @FindBy(xpath = "//span[text()= 'Created To date must be greater than Created From date.']")
    public WebElement dateRangeValidationMessage;

    @FindBy(xpath = "//label[contains(text(),'Workgroup')]//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//label[contains(text(),'Created By')]/..//a[@class='img-responsive pull-right']")
    public WebElement selectCreatedBy;

    @FindBy(xpath = "//label[contains(text(),'Assignee')]/..//a[@class='img-responsive pull-right']")
    public WebElement selectAssignee;

    @FindBy(xpath = "//label[contains(text(),'Status')]//following-sibling::div//button")
    public WebElement selectStatus;

    @FindBy(xpath = "//label[contains(text(),'Status')]//following-sibling::div//label[contains(text(),'Select all')]")
    public WebElement allStatusSelected;

    @FindBy(xpath = "//label[contains(text(),'Priority')]//following-sibling::div//label[contains(text(),'Select all')]")
    public WebElement allPrioritySelected;

    @FindBy(xpath = "//label[contains(text(),'Priority')]//following-sibling::div//button")
    public WebElement selectPriority;

    @FindBy(xpath = "//label[contains(text(),'Task Type')]//following-sibling::div//button")
    public WebElement selectTaskType;

    @FindBy(xpath = "//label[contains(text(),'Task Fields')]//following-sibling::div//button")
    public WebElement selectTaskFields;

    @FindBy(xpath = "(//span[contains(text(),'Please ')])")
    public WebElement errormsg;

    @FindBy(xpath = "//span[@class='mandatory']")
    public WebElement asterisk;

    @FindBy(xpath = "//div[@id='TaskPicker_info']")
    public WebElement taskCounts;

    @FindBy(xpath = "//h3[contains(text(),'Data Extraction Report')]")
    public WebElement headingDataExtraction;

    @FindBy(xpath = "//th[contains(text(),'Hierarchy')]")
    public WebElement hierarchy;

    @FindBy(xpath = "(//table[@id='tbleDataExtraction']//tbody//td[4][not(contains(text(),'-'))]/..//td[3][contains(text(),'-')])[1]")
    public WebElement getFirstParentTask;

    public DataExtractionPageObjects(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}