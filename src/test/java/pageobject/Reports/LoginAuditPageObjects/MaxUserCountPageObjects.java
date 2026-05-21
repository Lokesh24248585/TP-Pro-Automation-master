package pageobject.Reports.LoginAuditPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class MaxUserCountPageObjects {

    @FindBy(xpath = "//span[contains(text(),'Login Audit Trail')]")
    public WebElement lnkAuditLogin;

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//a[@name='/LoginAuditTrail/MaxUserCount/']")
    public WebElement lnkMaxUserCount;

    @FindBy(xpath = "//input[@id='btnShowReports']")
    public WebElement btnShowReport;

    @FindBy(xpath = "//b[normalize-space()='No Data To Display']")
    public WebElement msgNoData;

    @FindBy(xpath = "//label[contains(text(),'Created By')]/..//a[@class='img-responsive pull-right']")
    public WebElement selectCreatedBy;

    @FindBy(xpath = "//label[contains(text(),'Assignee')]/..//a[@class='img-responsive pull-right']")
    public WebElement selectAssignee;

    @FindBy(xpath = "//input[@id='txtButtonReset']")
    public WebElement btnReset;

    @FindBy(xpath = "//label[contains(text(),'Work Group')]//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//button[@title='Export To PDF']")
    public WebElement btnPDF;

    @FindBy(xpath = "//button[@title='Export To Excel']")
    public WebElement btnExcel;

    @FindBy(xpath = "//span[text()= 'To date must be greater than From date.']")
    public WebElement createdDateError;

    @FindBy(xpath = "//label[contains(text(),'From')]/.//..//i")
    public WebElement createdFrom;

    @FindBy(xpath = "//label[contains(text(),'To')]/.//..//i")
    public WebElement createdTo;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[1]")
    public WebElement allWorkgroupsSelected;

    @FindBy(xpath = "//table[@id='MangeWorkGroupDataTable']/thead/tr/th[contains(text(),'Last Name')]")
    public WebElement lastNameColumn;

    @FindBy(xpath = "//table[@id='MangeWorkGroupDataTable']/thead/tr/th[contains(text(),'First Name')]")
    public WebElement firstNameColumn;

    @FindBy(xpath = "//table[@id='MangeWorkGroupDataTable']/thead/tr/th[contains(text(),'Username')]")
    public WebElement userNameColumn;

    @FindBy(xpath = "//table[@id='MangeWorkGroupDataTable']/thead/tr/th[contains(text(),'Last Login Date')]")
    public WebElement lastLoginDateColumn;

    @FindBy(xpath = "//table[@id='MangeWorkGroupDataTable']/thead/tr/th[contains(text(),'IP Address')]")
    public WebElement ipAddressColumn;

    @FindBy(xpath = "//h3[contains(text(),'Tabular View')]")
    public WebElement headingTabularView;

    @FindBy(xpath = "//a[normalize-space()='Table View']")
    public WebElement selectGridView;

    @FindBy(xpath = "//select[@name='MaxUserCountDataTable_length']")
    public WebElement searchResults;

    @FindBy(xpath = "//table[@id='MaxUserCountDataTable']//tbody/tr/td[1]")
    public List<WebElement> getCountFromGrid;

    @FindBy(xpath = "//div[@id='TaskPicker_info']")
    public WebElement taskCounts;

    @FindBy(xpath = "//i[@class='fa fa-download']")
    public WebElement download;

    @FindBy(xpath = "//button[@class='close']")
    public WebElement btnClose;

    @FindBy(xpath = "//span[contains(text(),'PDF')]")
    public WebElement btnPDFChartView;

    @FindBy(xpath = "//i[@class='fa fa-download']")
    public WebElement exportbtn;

    @FindBy(xpath = "//a[normalize-space()='Chart View']")
    public WebElement selectChartView;

    @FindBy(xpath = "//i[@class='fa fa-expand']")
    public WebElement btnToggleFullscreen;

    @FindBy(xpath = "//i[@class='fa fa-expand']")
    public WebElement btnToggleFullscreenMin;

    @FindBy(xpath = "//*[contains(text(),'Month Wise')]")
    public WebElement yaxis;

    @FindBy(xpath = "//*[contains(text(),'Usercount')]")
    public WebElement xaxis;

    @FindBy(xpath = "//th[contains(text(),'Login Date')]")
    public WebElement loginDateCol;

    @FindBy(xpath = "//th[contains(text(),'Max User Count on given Date')]")
    public WebElement maxUserCol;

    @FindBy(xpath = "//input[@type='search']")
    public WebElement txtSearch;

    @FindBy(xpath = "//input[@id='txtFirstName']")
    public WebElement txtFirstName;

    @FindBy(xpath = "//input[@id='txtLastName']")
    public WebElement txtLastName;

    @FindBy(xpath = "//input[@id='txtUsername']")
    public WebElement txtUserName;

    @FindBy(xpath = "//span[@style='color:red;']")
    public List<WebElement> asterisk;

    @FindBy(xpath = "(//span[contains(text(),'Please ')])")
    public WebElement errormsg;

    public MaxUserCountPageObjects(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}