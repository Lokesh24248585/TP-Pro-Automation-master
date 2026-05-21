package pageobject.MyTasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ManagePortletPageObject {

    @FindBy(xpath = "//td[contains(text(),'Ageing')]")
    public WebElement ageingPortlet;

    @FindBy(xpath = "//td[contains(text(),'Approaching Resolution SLA')]")
    public WebElement approachingResolutionSLAPortlet;

    @FindBy(xpath = "//td[contains(text(),'Approaching Response SLA')]")
    public WebElement approachingResponseSLAPortlet;

    @FindBy(xpath = "//td[contains(text(),'Outstanding Tasks Assigned to Me')]")
    public WebElement outstandingAssignedToMePortlet;

    @FindBy(xpath = "//td[contains(text(),'Resource wise Task Stats')]")
    public WebElement resourceWiseTaskStatsPortlet;

    @FindBy(xpath = "//td/input[@class='chkIsPortletInstanceVisibleOnDashboard'][@checked]")
    public List<WebElement> chkBoxWGLeadPortlets;

    @FindBy(xpath = "//td/input[@class='chkIsPortletInstanceVisibleOnDashboard']")
    public List<WebElement> chkBoxWGLeadPortletsUnchecked;

    @FindBy(xpath = "//h4[normalize-space()='Workgroup Lead Portlets']")
    public WebElement headingWGLeadPortlet;

    @FindBy(xpath = "//button[contains(@class,'btn') and contains(.,'Create New Portlet')]")
    public WebElement createNewPortlet;

    @FindBy(xpath = "(//div[@class='bootstrap-datetimepicker-widget dropdown-menu'][4]//tr/th[@class= 'switch'])[2]")
    public WebElement tfYearHeader;

    @FindBy(xpath = "//label[@for='Follow Up Date']/./..//i[@class='fa fa-calendar']")
    public WebElement followUpDate;

    @FindBy(xpath = "//a[contains(@class,'buttons-excel') and @aria-controls='tblManagerPortlets']")
    public WebElement btnExportExcel;

    @FindBy(xpath = "//div[@id='tblAgentPortlets_wrapper']//a[contains(@class,'buttons-excel')]")
    public WebElement btnExportExcelConsultantPortlet;

    @FindBy(xpath = "(//input[@name='portletType'])[1]")
    public WebElement btnCustomPortlet;

    @FindBy(xpath = "(//input[@name='portletType'])[2]")
    public WebElement btnWorkgroupPortlet;

    @FindBy(xpath = "//input[@id='btnAddPortletNext']")
    public WebElement btnNext;

    @FindBy(xpath = "//input[@id='btnAddPortletCancel']")
    public WebElement btnCancel;//

    @FindBy(xpath = "//select[@id='ddlWorkgroup']/following-sibling::div/button")//label[@for='SLA']//following-sibling::div//button
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//button[@id='btnAddWorkgroupPortletAdd']")
    public WebElement btnAdd;

    @FindBy(xpath = "//button[@id='btnAddWorkgroupPortletPrevious']")
    public WebElement btnPrevious;

    @FindBy(xpath = "//button[@id='btnAddWorkgroupPortletCancel']")
    public WebElement btnCancelWG;

    @FindBy(xpath = "//tbody//td[3]")
    public List<WebElement> columnActions;

    @FindBy(xpath = "//button[@id='btnEditWorkgroupPortletAdd']")
    public WebElement btnUpdateWG;

    @FindBy(xpath = "//input[@aria-controls='tblManagerPortlets']")
    public WebElement searchWGPortlet;

    @FindBy(xpath = "//div[contains(text(),'Showing 1 to 1 of 1 entries')]")
    public WebElement searchWGPortletResult;

    @FindBy(xpath = "//h4[normalize-space()='Manage Portlet']")
    public WebElement headingManagePortlet;

    @FindBy(xpath = "//input[@id='txtCaption']")
    public WebElement portletCaption;

    @FindBy(xpath = "//label[contains(text(),'Workgroup')]//following-sibling::div//button")
    public WebElement dropdownWorkgroup;

    @FindBy(xpath = "//label[contains(text(),'Task Type')]//following-sibling::div//button")
    public WebElement dropdownTaskType;

    @FindBy(xpath = "//label[text()='Priority ']//following-sibling::div//button")
    public WebElement dropdownPriority;

    @FindBy(xpath = "//label[text()='Hours to SLA']//following-sibling::div//button")
    public WebElement dropdownHrsToSLA;

    @FindBy(xpath = "//label[text()='Ticket Age']//following-sibling::div//button")
    public WebElement dropdownTicketAge;

    @FindBy(xpath = "//button[@id='btnAdd']")
    public WebElement btnAddCustomWG;

    @FindBy(xpath = "//h4[normalize-space()='Consultant Portlets']")
    public WebElement headingConsultantPortlets;

    @FindBy(xpath = "//input[@aria-controls='tblAgentPortlets']")
    public WebElement searchConsultantWGPortlet;

    public ManagePortletPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}