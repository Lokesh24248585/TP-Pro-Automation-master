package pageobject.Reports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductivityPageObjects {

    @FindBy(xpath = "//span[contains(text(),'Productivity')]")
    public WebElement lnkProductivity;

    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//label[text() = ' AI Email Extraction']")
    public WebElement workGroupDropDownValueAIEmail;

    @FindBy(xpath = "(//*[text()='No data to display'])[1]")
    public WebElement msgNoData;

    @FindBy(xpath = "//span[@class='mandatory']")
    public WebElement asterisk;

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

    @FindBy(xpath = "//input[@id='btnShowReports']")
    public WebElement btnShowReport;

    @FindBy(xpath = "//label[contains(text(),'Workgroup')]//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//label[contains(text(),'Task Type')]//following-sibling::div//button")
    public WebElement selectTaskType;

    @FindBy(xpath = "//h5[normalize-space()='Productivity Report']")
    public WebElement headingProductivityReport;

    @FindBy(xpath = "//label[contains(text(),'Priority')]//following-sibling::div//button")
    public WebElement selectPriority;

    @FindBy(xpath = "//label[text()='Status']//following-sibling::div//button")
    public WebElement selectStatus;

    @FindBy(xpath = "//label[text()='Year']//following-sibling::div//button")
    public WebElement selectYear;

    @FindBy(xpath = "//label[contains(text(),'Drillable ')]//following-sibling::div//input")
    public WebElement selectDrillable;

    @FindBy(xpath = "(//span[contains(text(),'Please ')])")
    public WebElement errormsg;

    @FindBy(xpath = "(//label[contains(text(),'Task Type')]//following-sibling::div//button//..//label[contains(text(),'Select all')])[1]")
    public WebElement allTaskTypesSelected;

    @FindBy(xpath = "(//label[contains(text(),'Status')]//following-sibling::div//button//..//label[contains(text(),'Select all')])[1]")
    public WebElement allStatusSelected;

    @FindBy(xpath = "(//label[contains(text(),'Priority')]//following-sibling::div//button//..//label[contains(text(),'Select all')])[1]")
    public WebElement allPrioritySelected;

    @FindBy(xpath = "//h5[normalize-space()='Chart View']")
    public WebElement headingChartView;

    @FindBy(xpath = "(//*[text()='Task Count'])")
    public WebElement yaxis;

    @FindBy(xpath = "//label[contains(text(),'Search:')]//following-sibling::input")
    public WebElement txtSearch;

    public ProductivityPageObjects(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}