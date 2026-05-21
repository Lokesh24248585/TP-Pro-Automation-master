package pageobject.Reports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class TotalCasesPageObjects {

    @FindBy(xpath = "//span[contains(text(),'Total Cases')]")
    public WebElement lnkTotalCases;

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "(//*[text()='No data to display'])[1]")
    public WebElement msgNoData;

    @FindBy(xpath = "//h5[normalize-space()='Total Cases Report']")
    public WebElement headingTotalCasesReport;

    @FindBy(xpath = "//span[@class='medatory']")
    public WebElement asterisk;

    @FindBy(xpath = "//input[@id='btnShowReports']")
    public WebElement btnShowReport;

    @FindBy(xpath = "//label[contains(text(),'From')]//following-sibling::div//i")
    public WebElement selectFromCal;

    @FindBy(xpath = "//label[contains(text(),'To')]//following-sibling::div//i")
    public WebElement selectToCal;

    @FindBy(xpath = "//label[contains(text(),'Workgroup')]//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//label[contains(text(),'Task Type')]//following-sibling::div//button")
    public WebElement selectTaskType;

    @FindBy(xpath = "(//span[contains(text(),'Please ')])[3]")
    public WebElement errormsg;

    @FindBy(xpath = "//label[contains(text(),'Select all')]")
    public WebElement allWorkgroupsSelected;

    @FindBy(xpath = "//div[@id='TaskPicker_info']")
    public WebElement taskCounts;

    @FindBy(xpath = "(//div[@class='amcharts-export-menu amcharts-export-menu-top-right amExportButton'])[1]")
    public WebElement exportbtn;

    @FindBy(xpath = "(//span[contains(text(),'Download')])[1]")
    public WebElement download;

    @FindBy(xpath = "//i[@class='fa fa-download']")
    public WebElement btnPDF;

    @FindBy(xpath = "//i[@class='fa fa-expand']")
    public WebElement btnToggleFullscreen;

    @FindBy(xpath = "//i[@class='fa fa-expand']")
    public WebElement btnToggleFullscreenMin;

    @FindBy(xpath = "//label[contains(text(),'Search:')]//following-sibling::input")
    public WebElement txtSearch;

    @FindBy(xpath = "//h5[normalize-space()='Chart View']")
    public WebElement headingChartView;

    @FindBy(xpath = "(//*[text()='Number of Created Tasks'])")
    public WebElement yaxis;

    @FindBy(xpath = "(//*[text()='Month Wise'])")
    public WebElement xaxis;

    @FindBy(xpath = "//input[@id='btnBack']")
    public WebElement btnBack;

    @FindBy(xpath = "//span[text()= 'To date must be greater than From date.']")
    public WebElement dateRangeValidationMessage;

    @FindBy(xpath = "//input[@id='chkIsDrillable']")
    public WebElement selectDrillDown;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[2]")
    public WebElement allTaskTypesSelected;

    @FindBy(id = "txtFromDate")
    public WebElement fromDate;

    @FindBy(id = "txtToDate")
    public WebElement toDate;

    @FindBy(xpath = "//div[@class='form-group date']//div[@class='btn-group full-width']")
    public WebElement TaskTypeDropdownTotalTestCases;

    @FindBy(xpath = "//ul[@class='multiselect-container dropdown-menu show']//li")
    public WebElement listOfTasktype;

    public TotalCasesPageObjects(WebDriver driver) {
        initElements(driver);
    }

    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}