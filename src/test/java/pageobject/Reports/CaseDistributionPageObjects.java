package pageobject.Reports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class CaseDistributionPageObjects {

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//span[contains(text(),'Case Distribution')]")
    public WebElement lnkCaseDistribution;

    @FindBy(xpath = "//h3[contains(text(),'Case Distribution Report')]")
    public WebElement headingCaseDistributionReport;

    @FindBy(xpath = "//label[contains(text(),'Workgroup')]//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//label[contains(text(),'From')]//following-sibling::div//i")
    public WebElement selectFromCal;

    @FindBy(xpath = "//label[contains(text(),'To')]//following-sibling::div//i")
    public WebElement selectToCal;

    @FindBy(xpath = "//input[@id='chkIsDrillable']")
    public WebElement selectDrillable;

    @FindBy(xpath = "//input[@id='btnShowReports']")
    public WebElement btnShowReport;

    @FindBy(xpath = "//*[local-name()='text' and contains(@class, 'amcharts-pie-label')]")
    public WebElement listOfWrkGrp;

    @FindBy(xpath = "//a[normalize-space()='Pie Chart']")
    public WebElement selectPieChart;

    @FindBy(xpath = "//a[normalize-space()='Bar Chart']")
    public WebElement selectBartView;

    @FindBy(xpath = "//label[contains(text(),'Search:')]//following-sibling::input")
    public WebElement txtSearch;

    @FindBy(xpath = "//label[contains(text(),'Select all')]")
    public WebElement allWorkgroupsSelected;

    @FindBy(id = "txtFromDate")
    public WebElement fromDate;

    @FindBy(id = "txtToDate")
    public WebElement toDate;

    @FindBy(xpath = "//input[@id='btnBack1']")
    public WebElement btnBack;

    @FindBy(xpath = "//div[@id='TaskPicker_info']")
    public WebElement taskCounts;

    @FindBy(xpath = "(//*[text()='Task Count'])")
    public WebElement yaxis;

    @FindBy(xpath = "(//div[@class='amcharts-export-menu amcharts-export-menu-top-right amExportButton'])[1]")
    public WebElement exportbtn;

    @FindBy(xpath = "(//span[contains(text(),'Download')])[1]")
    public WebElement download;

    @FindBy(xpath = "//div[@id='chartdiv']//i[@class='fa fa-download']")
    public WebElement btnPDFPieChart;

    @FindBy(xpath = "(//div[@class='amcharts-export-menu amcharts-export-menu-top-right amExportButton'])[2]")
    public WebElement exportbtn2;

    @FindBy(xpath = "(//span[contains(text(),'Download')])[2]")
    public WebElement downloadbtn2;

    @FindBy(xpath = "//div[@id='barchartdiv']//i[@class='fa fa-download']")
    public WebElement btnPDFChartView;

    @FindBy(xpath = "//a[@id='panel-fullscreen']")
    public WebElement btnToggleFullscreen;

    @FindBy(xpath = "//a[@id='panel-fullscreen']")
    public WebElement btnToggleFullscreenMin;

    @FindBy(xpath = "(//*[text()='No data to display'])[1]")
    public WebElement msgNoData;

    @FindBy(xpath = "(//div[@class='fc-content'])")
    public List<WebElement> dueDatehyperlinkList;

    @FindBy(xpath = "(//span[contains(text(),'Please ')])[2]")
    public WebElement errormsg;

    @FindBy(xpath = "//span[@class='mandatory']")
    public WebElement asterisk;

    @FindBy(xpath = "//span[text()= 'To date must be greater than From date.']")
    public WebElement dateRangeValidationMessage;

    public CaseDistributionPageObjects(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}