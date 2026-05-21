package pageobject.MyTasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DataImportPageObject {

    @FindBy(xpath = "(//a/span[contains(text(),'Data Import')])[1]")
    public WebElement menuDataImport;//section[contains(@class,'active')]//ul[@class='sidebar-menu']//a[contains(@onclick,'InvokeAction')]//span[text()='Bulk Upload']

    @FindBy(xpath = "//section[contains(@class,'active')]//ul[@class='sidebar-menu']//a[contains(@onclick,'InvokeAction')]//span[text()='Bulk Upload']")
    public WebElement bulkUploadMenu;

    @FindBy(xpath = "//h3[contains(text(),'Data Import')]")
    public WebElement headingDataImport;

    @FindBy(xpath = "//div[@id='RenderPage']//div[@class='page-title']//h4[text()='Bulk Upload']")
    public WebElement headingBulkUpload;

    @FindBy(xpath = "//select[@id='ddlWorkGroupList']/following-sibling::div/button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//select[@id='ddlTaskType']/following-sibling::div/button")
    public WebElement selectTasktype;


    @FindBy(xpath = "//input[@id='filesUpload']")
    public WebElement btnDataImportFile;

    @FindBy(xpath = "//a[contains(text(),'X')]")
    public WebElement btnDeleteFile;

    @FindBy(xpath = "//button[@id='btnUpdate']")
    public WebElement btnUpload;

    @FindBy(xpath = "//button[@id='send']")
    public WebElement btnCancel;

    @FindBy(xpath = "//div[@id='displayReport']")
    public WebElement tableReport;

    @FindBy(xpath = "//span[@id='TaskWorkGroupIDError']")
    public WebElement workgroupError;

    @FindBy(xpath = "//div[@id='dtHoliday_info']")
    public WebElement resultsCount;

    @FindBy(xpath = "//a[@title='Export To Excel']")
    public WebElement btnExcel;

    @FindBy(xpath = "//a[@title='Export To PDF']")
    public WebElement btnPdf;

    @FindBy(xpath = "//a[@title='Print']")
    public WebElement btnPrint;

    @FindBy(xpath = "(//label[text()='Search:']//input[@type='search'])[1]")
    public WebElement search;

    @FindBy(xpath = "//th[contains(text(), 'Task WorkGroup Name')]")
    public WebElement taskWorkgroupName;

    @FindBy(xpath = "//th[contains(text(), 'File Name')]")
    public WebElement fileName;

    @FindBy(xpath = "//th[contains(text(), 'Uploaded By')]")
    public WebElement uploadedBy;

    @FindBy(xpath = "//th[contains(text(), 'Uploaded Date')]")
    public WebElement uploadedDate;

    @FindBy(xpath = "//th[contains(text(), 'Status')]")
    public WebElement importStatus;

    @FindBy(xpath = "//th[contains(text(), 'Succeeded Records')]")
    public WebElement succeededRecords;

    @FindBy(xpath = "//th[contains(text(), 'Failed Records')]")
    public WebElement failedRecords;

    @FindBy(xpath = "//label[text() =' AIE - AI Email Extraction']")
    public WebElement workGrpAIEmail;

    @FindBy(xpath = "//tr[@role=\"row\"][1]/td[2]")
    public WebElement fileNameInTable;

    @FindBy(xpath = "//tr[@role=\"row\"][1]/td[3]")
    public WebElement userInTable;

    @FindBy(xpath = "//tr[@role=\"row\"][1]/td[4]")
    public WebElement dateInTable;

    @FindBy(xpath = "//tr[@role=\"row\"][1]/td[5]")
    public WebElement statusInTable;

    @FindBy(xpath = "//tr[@role=\"row\"][1]/td[7]/a")
    public WebElement FaiInTable;

    @FindBy(xpath = "//*[@id=\"TaskPicker_wrapper\"]//td[2]")
    public WebElement faiInTableErrorMsg;

    @FindBy(xpath = "(//*[@id=\"TaskPicker_wrapper\"]//td[2])[2]")
    public WebElement faiInTableErrorMsg2;

    @FindBy(xpath = "//*[@class=\"close\"]")
    public WebElement closeFailedPopup;

    public DataImportPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}