package pageobject.Reports.SLAReportingPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class SLASummaryPageObject {

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement reportsMenu;

    @FindBy(xpath = "(//span[contains(text(), 'SLA Reporting')])")
    public WebElement slaReportingTab;

    @FindBy(xpath = "(//a[contains(@id, 'MainMenu_256')])")
    public WebElement slaSummaryReportMenu;

    @FindBy(xpath = "//h3[contains(text(),'SLA Summary Report')]")
    public WebElement slaReportHeading;

    @FindBy(xpath = "(//*[contains(@class, 'btn btn-box-tool')])")
    public WebElement btnMinimize;

    @FindBy(xpath = "(//input[contains(@id, 'TaskNames')])")
    public WebElement quickSearchBar;

    @FindBy(xpath = "(//*[contains(@class, 'col-sm-5 control-label')])[1]")
    public WebElement workgroupLabel;

    @FindBy(xpath = "//label[contains(text(),'Workgroup')]//following-sibling::div//button")
    public WebElement workgroupDropDown;

    @FindBy(xpath = "//label[text() = ' AIE - AI Email Extraction']")
    public WebElement workGroupDropDownValueAIEmail;

    @FindBy(xpath = "(//*[contains(@class, 'col-sm-5 control-label')])[2]")
    public WebElement tasktypeLabel;

    @FindBy(xpath = "(//*[contains(@class, 'col-sm-5 control-label')])[8]")
    public WebElement createdtoLabel;

    @FindBy(xpath = "(//*[contains(@class, 'col-sm-5 control-label')])[7]")
    public WebElement createdFromLabel;

    @FindBy(xpath = "(//label[contains(@class, 'checkbox')])[1]")
    public WebElement workgroupSelectAll;

    @FindBy(xpath = "(//label[contains(@class, 'checkbox')])[2]")
    public WebElement workgroupEUGDPR;

    @FindBy(xpath = "(//label[contains(@class, 'checkbox')])[3]")
    public WebElement workgroupMKTPro;

    @FindBy(xpath = "//label[contains(text(),'Task Type')]//following-sibling::div//button")
    public WebElement taskTypeDropDown;

    @FindBy(xpath = "//span[contains(text(),'*')]")
    public List<WebElement> asterisks;

    @FindBy(xpath = "(//span[contains(text(),'*')])[2]")
    public WebElement asterisk1;

    @FindBy(xpath = "(//span[contains(text(),'*')])[3]")
    public WebElement asterisk2;

    @FindBy(xpath = "(//span[contains(text(),'*')])[4]")
    public WebElement asterisk3;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[2]")
    public WebElement taskTypeSelectAll;

    @FindBy(xpath = "(//label[contains(@class, 'checkbox')])[5]")
    public WebElement taskTypeBreachReporting;

    @FindBy(xpath = "(//label[contains(@class, 'checkbox')])[6]")
    public WebElement taskTypeComplaint;

    @FindBy(xpath = "(//label[contains(@class, 'checkbox')])[17]")
    public WebElement taskTypeTest123;

    @FindBy(xpath = "(//span[contains(@class, 'input-group-addon')])[1]")
    public WebElement btnCreatedByPicker;

    @FindBy(xpath = "//label[contains(text(),'Search:')]//following-sibling::input")
    public WebElement searchButtonUserPicker;

    @FindBy(xpath = "(//*[contains(@class, 'sorting_desc')])")
    public WebElement sortDsc;

    @FindBy(xpath = "(//*[contains(@class, 'sorting_asc')])[1]")
    public WebElement sortAsc;

    @FindBy(xpath = "(//*[contains(@id, 'myModalcreated_next')])")
    public WebElement btnNextPage;

    @FindBy(xpath = "(//span[contains(@class, 'input-group-addon')])[2]")
    public WebElement btnAssigneePicker;

    @FindBy(xpath = "(//*[contains(@id, 'rdoyear')])")
    public WebElement periodYearly;

    @FindBy(xpath = "(//*[contains(@id, 'rdomonth')])")
    public WebElement periodMonthly;

    @FindBy(xpath = "(//label[contains(text(),'Select all')])[3]")
    public WebElement prioritySelectAll;

    @FindBy(xpath = "//label[contains(text(),'Priority')]//following-sibling::div//button")
    public WebElement priorityDropDown;

    @FindBy(xpath = "(//label[contains(text(),'Critical')])")
    public WebElement priorityCritical;

    @FindBy(xpath = "(//label[contains(text(),'Medium')])")
    public WebElement priorityMedium;

    @FindBy(xpath = "(//label[contains(text(),'Urgent')])")
    public WebElement priorityUrgent;

    @FindBy(xpath = "(//label[contains(text(),'Created From')]/.//..//i)")
    public WebElement createdFromCalendar;

    @FindBy(xpath = "(//*[contains(@id, 'CreatedFrom')])[1]")
    public WebElement calendarFromField;

    @FindBy(xpath = "//label[contains(text(),' Gdpr test')]")
    public WebElement tasktypegdprtest;

    @FindBy(xpath = "//label[contains(text(),' Complaint')]")
    public WebElement tasktypeComplaint;

    @FindBy(xpath = "//b[contains(text(),'No data to display')]")
    public WebElement noData;

    @FindBy(xpath = "(//*[contains(@id, 'CreatedTo')])[1]")
    public WebElement calendarToField;

    @FindBy(xpath = "(//label[contains(text(),'Created To')]/.//..//i)")
    public WebElement createdToCalendar;

    @FindBy(xpath = "(//*[contains(@class, 'datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom')])")
    public WebElement calendarTo;

    @FindBy(xpath = "(//i[contains(@class,'fa fa-calendar')])[6]")
    public WebElement dueFrom;

    @FindBy(xpath = "//span[@id='DueGreaterToError']")
    public WebElement dueGreaterTo;

    @FindBy(xpath = "//span[@id='CreatedGreaterrror']")
    public WebElement createdGreaterTo;

    @FindBy(xpath = "(//*[contains(@class, 'amcharts-graph-column-front amcharts-graph-column-element')])[1]")
    public WebElement scroll;

    @FindBy(xpath = "//h3[text()='Tabular View']")
    public WebElement headingTabularView;

    @FindBy(xpath = "//h3[text()='Chart View']")
    public WebElement headingChartView;

    @FindBy(xpath = "//div[@id='TaskPicker_info']")
    public WebElement taskCounts;

    @FindBy(xpath = "(//*[contains(@class, 'sorting_1')])")
    public WebElement createdByUsername;

    @FindBy(xpath = "//label[contains(text(),'Search:')]//following-sibling::input")
    public WebElement txtSearch;

    @FindBy(xpath = "(//td[contains(@class, 'sorting_1')])")
    public WebElement assigneeUsername;

    @FindBy(xpath = "//span[@id='CreatedFromError']")
    public WebElement errorMessage;

    @FindBy(xpath = "(//span[contains(text(),'Please ')])")
    public WebElement errorMsg;

    @FindBy(xpath = "(//label[contains(text(),'Search:')]//following-sibling::input)[2]")
    public WebElement txtSearchAssignee;

    @FindBy(xpath = "(//i[contains(@class,'fa fa-calendar')])[7]")
    public WebElement dueTo;

    @FindBy(xpath = "(//*[contains(@id, 'btnShowReports')])")
    public WebElement btnShowReport;

    @FindBy(xpath = "(//*[contains(@id, 'txtButtonReset')])")
    public WebElement btnReset;

    @FindBy(xpath = "(//*[contains(@class, 'glyphicon glyphicon-resize-full')])")
    public WebElement toggleScreen;

    @FindBy(xpath = "(//*[contains(@class, 'amcharts-graph-column-front amcharts-graph-column-element')])[1]")
    public WebElement tabularViewChart;

    @FindBy(xpath = "(//*[contains(@class, 'amcharts-export-menu amcharts-export-menu-top-right amExportButton')])")
    public WebElement btnDnldImage;

    @FindBy(xpath = "//a[@id='MainMenu_267']")
    public WebElement followUP;

    @FindBy(xpath = "(//*[contains(@class, 'datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom')])")
    public WebElement calendarFrom;

    @FindBy(xpath = "//label[contains(text(),'Created From')]/.//..//i")
    public WebElement createdFrom;

    @FindBy(xpath = "//label[contains(text(),'Created To ')]/.//..//i")
    public WebElement createdTo;

    @FindBy(xpath = "(//span[contains(text(), 'Download')])")
    public WebElement btnTextDownload;

    @FindBy(xpath = "(//span[contains(text(), 'PDF')])")
    public WebElement btnPDF;

    public SLASummaryPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}