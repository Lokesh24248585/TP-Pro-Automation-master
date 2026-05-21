package pageobject.tpproRoadMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class NewDashboardPageObject {

    @FindBy(xpath = "//select[@id='ddlOnlineStatus']")
    public WebElement selectOnlineStatus;

    @FindBy(xpath = "//strong[contains(text(),'SLA Paused Since:')]")
    public WebElement textSLAPausedMsg;

    @FindBy(xpath = "//select[@id='fltrUserstatus']")
    public WebElement selectUserStatus;

    @FindBy(xpath = "(//table[@id='tblAgentAvailability']//tbody//a)[1]")
    public WebElement selectFirstAvailableUser;

    @FindBy(xpath = "//label[text()='User']//./following-sibling::div//button")
    public WebElement auditTrailUser;

    @FindBy(xpath = "//label[text()='Field']//./following-sibling::div//button")
    public WebElement auditTrailField;

    @FindBy(xpath = "//div[@id='datetimepicker1']//i")
    public WebElement auditTrailFrom;

    @FindBy(xpath = "//div[@id='datetimepicker2']//i")
    public WebElement auditTrailTo;

    @FindBy(xpath = "//strong[contains(text(),'Last Update')]")
    public WebElement lastUpdatedDate;

    @FindBy(xpath = "(//tr/th[@class= 'switch'])[2]")
    public WebElement fromYearHeader;

    @FindBy(xpath = "(//div[@class='bootstrap-datetimepicker-widget dropdown-menu pull-right'][2]//tr/th[@class= 'switch'])[1]")
    public WebElement tomonthHeader;

    @FindBy(xpath = "(//div[@class='bootstrap-datetimepicker-widget dropdown-menu pull-right'][2]//tr/th[@class= 'switch'])[2]")
    public WebElement toYearHeader;

    @FindBy(xpath = "//label[text()='Field']//./following-sibling::div//label[contains(text(),'Task.StatusID')]")
    public WebElement auditTrailStatusSelect;

    @FindBy(xpath = "//label[text()='Field']//./following-sibling::div//label[contains(text(),'Task.DueDate')]")
    public WebElement auditTrailDueDateSelect;

    @FindBy(xpath = "//table[@id='datatableAudtTrail']//tbody//tr")
    public List<WebElement> auditTrailTable;

    @FindBy(xpath = "//a[@id='datatableAudtTrail_next'][not(contains(@class,'disabled'))]")
    public WebElement btnNextpage;

    @FindBy(xpath = "//a[@id='datatableAudtTrail_next'][(contains(@class,'disabled'))]")
    public WebElement btnDisabledNextpage;

    public NewDashboardPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}