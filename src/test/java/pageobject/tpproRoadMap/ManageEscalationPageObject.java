package pageobject.tpproRoadMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageEscalationPageObject {

    @FindBy(xpath = "//a[contains(text(),'Administration')]")
    public WebElement lnkAdministration;

    @FindBy(xpath = "//span[contains(text(),'Manage Escalation Trigger')]")
    public WebElement lnkManageTriggerEscalation;

    @FindBy(xpath = "//h3[contains(text(),' Manage Escalation ')]")
    public WebElement ManageEscalationTab;

    @FindBy(xpath = "//h3[@id='lblScreenHeader']")
    public WebElement editEscalationPage;

    @FindBy(xpath = "//i[@class='fa fa-edit']")
    public WebElement editActionBtn;

    @FindBy(xpath = "//a[@id='btnDelCancel']")
    public WebElement DeleteActionBtn;

    @FindBy(xpath = "//a[@id='lnkAddNewEscalation']")
    public WebElement addNewEscalation;

    @FindBy(xpath = "//select[@id='ddlTaskWorkGroupID']")
    public WebElement workGroupDropDown;

    @FindBy(xpath = "//select[@id='ddlTaskType']")
    public WebElement taskTypeDropDown;

    @FindBy(xpath = "//select[@id='ddlControlName']")
    public WebElement fieldNameDropDown;

    @FindBy(xpath = "//select[@id='ddlControlType']")
    public WebElement fielValueDropDown;

    @FindBy(xpath = "//input[@id='txtEmailToLevel1']")
    public WebElement txtEmailTo;

    @FindBy(xpath = "//input[@id='txtEmailCcLevel1']")
    public WebElement txtEmailCC;

    @FindBy(xpath = "//select[@id='ddlEscalationType1']")
    public WebElement escalationTypeDropDown;

    @FindBy(xpath = "//select[@id='ddlHours1']")
    public WebElement hoursDropDown;

    @FindBy(xpath = "//select[@id='ddlMinutes1']")
    public WebElement minuteDropDown;

    @FindBy(xpath = "//button[@onClick='AddEscalation(); return false;']")
    public WebElement createEscalationTriggerBtn;

    @FindBy(xpath = "//button[normalize-space()='Update']")
    public WebElement btnUpdateEscalation;

    @FindBy(xpath = "//input[@type='search']")
    public WebElement txtSearchEscalationTrigger;

    @FindBy(xpath = "//div[@class='dataTables_info']")
    public WebElement showingEntries;

    @FindBy(xpath = "//td[normalize-space()='abc@wns.com']")
    public WebElement level1Emailtrigger;

    public ManageEscalationPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}