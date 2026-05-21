package pageobject.Reports.LoginAuditPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class LastLoginPageObjects {

    @FindBy(xpath = "//span[contains(text(),'Login Audit Trail')]")
    public WebElement lnkAuditLogin;

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//a[@name='/LoginAuditTrail/LastLoginReport/']")
    public WebElement lnkLastLogin;

    @FindBy(xpath = "//input[@id='btnShowReports']")
    public WebElement btnShowReport;

    @FindBy(xpath = "(//*[text()='No Data To Display'])[1]")
    public WebElement msgNoData;

    @FindBy(xpath = "//label[contains(text(),'Created By')]/..//a[@class='img-responsive pull-right']")
    public WebElement selectCreatedBy;

    @FindBy(xpath = "//label[contains(text(),'Assignee')]/..//a[@class='img-responsive pull-right']")
    public WebElement selectAssignee;

    @FindBy(xpath = "//input[@id='txtButtonReset']")
    public WebElement btnReset;

    @FindBy(xpath = "//label[contains(text(),'Work Group')]//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "(//a[@title='Export To PDF'])")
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

    @FindBy(xpath = "//th[contains(text(),'Last Name')]")
    public WebElement lastNameColumn;

    @FindBy(xpath = "//th[contains(text(),'First Name')]")
    public WebElement firstNameColumn;

    @FindBy(xpath = "//th[contains(text(),'Username')]")
    public WebElement userNameColumn;

    @FindBy(xpath = "//th[contains(text(),'Last Login Date')]")
    public WebElement lastLoginDateColumn;

    @FindBy(xpath = "//th[contains(text(),'IP Address')]")
    public WebElement ipAddressColumn;

    @FindBy(xpath = "//h3[contains(text(),'Tabular View')]")
    public WebElement headingTabularView;

    @FindBy(xpath = "//label[contains(text(),'Search:')]//following-sibling::input")
    public WebElement txtSearch;

    @FindBy(xpath = "//select[@name='MangeWorkGroupDataTable_length']")
    public WebElement searchResults;

    @FindBy(xpath = "//i[@class='fa fa-area-chart']")
    public WebElement selectChartView;

    @FindBy(xpath = "//input[@id='txtFirstName']")
    public WebElement txtFirstName;

    @FindBy(xpath = "//input[@id='txtLastName']")
    public WebElement txtLastName;

    @FindBy(xpath = "//input[@id='txtUsername']")
    public WebElement txtUserName;

    @FindBy(xpath = "//span[@style='color:red;']")
    public List<WebElement> asterisk;

    @FindBy(xpath = "(//span[contains(text(),'Please ')])[2]")
    public WebElement errormsg;

    @FindBy(xpath = "(//span[contains(text(),'Please ')])[1]")
    public WebElement errormsgWorkgroup;

    @FindBy(xpath = "(//span[contains(text(),'Please ')])[3]")
    public WebElement errormsgToDate;

    public LastLoginPageObjects(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}