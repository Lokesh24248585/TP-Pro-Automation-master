package pageobject.Reports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class DueDatePageObjects {

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//span[contains(text(),'Due Date')]")
    public WebElement lnkDueDate;

    @FindBy(xpath = "//h5[normalize-space()='Due Date Report']")
    public WebElement headingDueDateReport;

    @FindBy(xpath = "//label[text()='Workgroup']//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//label[text() = ' AI Email Extraction']")
    public WebElement workGroupDropDownValueAIEmail;

    @FindBy(xpath = "//label[text()='Task Type']//following-sibling::div//button")
    public WebElement selectTaskType;

    @FindBy(xpath = "//select[@id='ddlStatus']/following-sibling::div/button")
    public WebElement selectStatus;

    @FindBy(xpath = "//label[text()='Year']//following-sibling::div//button")
    public WebElement selectYear;

    @FindBy(xpath = "//label[text()=' Month']//following-sibling::div//button")
    public WebElement selectMonth;

    @FindBy(xpath = "//input[@id='btnShowReports']")
    public WebElement btnShowReport;

    @FindBy(xpath = "//div[@class='fc-toolbar fc-header-toolbar']")
    public WebElement reportDisplayed;

    @FindBy(xpath = "(//div[@class='fc-row fc-week fc-widget-content'])[6]")
    public WebElement scrollCalendar;

    @FindBy(xpath = "//a[normalize-space()='Chart View']")
    public WebElement selectChartView;

    @FindBy(xpath = "//*[name()='path' and contains(@class,'amcharts-b')]")
    public WebElement yaxis;

    @FindBy(xpath = "(//div[@class='fc-content'])")
    public List<WebElement> dueDatehyperlinkList;

    @FindBy(xpath = "//span[contains(text(),'Please ')]")
    public WebElement errormsg;

    @FindBy(xpath = "//span[@class='mandatory']")
    public WebElement asterisk;

    @FindBy(xpath = "//a[normalize-space()='Calender View']")
    public WebElement selectCalendarView;

    @FindBy(xpath = "(//label[text()='Task Type']/.//..//li[contains(@class,'active')])[1]")
    public WebElement allTaskTypesSelected;

    @FindBy(xpath = "//select[@id='ddlStatus']/parent::span//li[contains(@class,'multiselect-all')]//input")
    public WebElement allStatusSelected;

    @FindBy(xpath = "(//div[@class='fc-content'])[1]")
    public WebElement selectFirstdueDateLink;

    @FindBy(xpath = "(//td[@class='fc-event-container']/a/div/span)")
    public List<WebElement> listOfTasks;

    @FindBy(xpath = "//table[@id='TaskPicker']/tbody/tr")
    public List<WebElement> listOfTaskIDs;

    @FindBy(xpath = "//i[@class='fa fa-file-pdf-o']")
    public WebElement btnPDFInCalendar;

    @FindBy(xpath = "//li[@class='export-main']/a[@style='cursor: default;']")
    public WebElement btnDownload;

    @FindBy(xpath = "//span[contains(text(),'Download')]")
    public WebElement download;

    @FindBy(xpath = "//span[contains(text(),'PDF')]")
    public WebElement btnPDFChartView;

    @FindBy(xpath = "//ul[@class='align-items-center d-flex list-inline m-0']//li")
    public WebElement btnToggleFullscreen;

    @FindBy(xpath = "//ul[@class='align-items-center d-flex list-inline m-0']//li")
    public WebElement btnToggleFullscreenMin;

    @FindBy(xpath = "//div[@title='Download PDF']")
    public WebElement btndownloadpdfOnchartview;

    @FindBy(xpath = "//div[@id='calendarNoData']")
    public WebElement msgNoData;

    @FindBy(xpath = "//div[@id='TaskPicker_info']")
    public WebElement taskCounts;

    @FindBy(xpath = "//a[@onclick='AddWorkGroup()']")
    public WebElement btnAddWorkGroup;

    public DueDatePageObjects(WebDriver driver) {
        initElements(driver);
    }

    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}