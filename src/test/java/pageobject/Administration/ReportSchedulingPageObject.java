package pageobject.Administration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ReportSchedulingPageObject {

    @FindBy(xpath = "//a[contains(text(),'Administration')]")
    public WebElement lnkAdministration;

    @FindBy(xpath = "//span[text() ='Report Scheduling']")
    public WebElement lnkReportScheduling;

    @FindBy(xpath = "//h3[text() =' Manage Report Schedule ']")
    public WebElement headerReportScheduling;

    @FindBy(xpath = "//h3[text() =' Add New Schedule ']")
    public WebElement headerNewReportScheduling;

    @FindBy(id = "txtScheduleName")
    public WebElement txtScheduleName;

    @FindBy(id = "ddlReportMaster")
    public WebElement ddlReportMaster;

    @FindBy(id = "ddlTaskWorkGroup")
    public WebElement ddlTaskWorkGroup;

    @FindBy(id = "btnSearch")
    public WebElement btnSearch;

    @FindBy(id = "lnkAddNewScheduleType")
    public WebElement lnkAddNewScheduleType;

    @FindBy(id = "ddlFrequency")
    public WebElement ddlFrequency;

    @FindBy(id = "ddlTaskWorkGroupID")
    public WebElement ddlTaskWorkGroupID;

    @FindBy(id = "txtEmailTo")
    public WebElement txtEmailTo;

    @FindBy(id = "txtEmailCc")
    public WebElement txtEmailCc;

    @FindBy(id = "calIconDD")
    public WebElement txtResponseDueDate;

    @FindBy(id = "txtSenderEmailAddress")
    public WebElement txtSenderEmailAddress;

    @FindBy(id = "ddlRange")
    public WebElement ddlRange;

    @FindBy(xpath = "//button[@type=\"submit\"]")
    public WebElement btnCreateSchedule;

    @FindBy(xpath = "//input[@type=\"search\"]")
    public WebElement tableSearch;

    @FindBy(xpath = "//table[@id ='datatable_wrapper']//td[1]")
    public WebElement tableFirstRowScheduleName;

    @FindBy(xpath = "//table[@id ='datatable_wrapper']//td[2]")
    public WebElement tableFirstRowReportName;

    @FindBy(xpath = "//table[@id ='datatable_wrapper']//td[4]")
    public WebElement tableFirstRowDate;

    @FindBy(xpath = "//table[@id ='datatable_wrapper']//td[3]")
    public WebElement tableFirstRowLastRunDate;

    @FindBy(xpath = "//table[@id ='datatable_wrapper']//td[5]")
    public WebElement tableFirstRowFrequency;

    @FindBy(xpath = "//table[@id ='datatable_wrapper']//td[6]")
    public WebElement tableFirstRowLastModified;

    @FindBy(xpath = "//table[@id ='datatable_wrapper']//td[7]//a")
    public WebElement tableFirstRowDisableEnable;

    @FindBy(xpath = "//table[@id ='datatable_wrapper']//td[8]//button/i")
    public WebElement tableFirstRowEdit;

    @FindBy(xpath = "//table[@id ='datatable_wrapper']//td[8]//a")
    public WebElement tableFirstRowDelete;

    public ReportSchedulingPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}