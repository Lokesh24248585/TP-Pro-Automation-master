package pageobject.Administration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AutoAllocationRoundRobinPageObject {

    @FindBy(xpath = "//a[contains(text(),'Administration')]")
    public WebElement lnkAdministration;

    @FindBy(xpath = "(//*[contains(@id, 'MainMenu_270')])")
    public WebElement autoAllocationMenu;

    @FindBy(xpath = "//*[text() ='Autoallocation/Round Robin Rules']")
    public WebElement headerAutoallocationRoundRobin;

    @FindBy(xpath = "//*[text() ='Add/Edit Round Robin Rule ']")
    public WebElement headerAutoallocationRoundRobinpopup;

    @FindBy(xpath = "//*[text()=\" Add/Edit Autoallocation Rule\"]")
    public WebElement headerAddEditAutoallocation;

    @FindBy(xpath = "//label[text() = ' AI Email Extraction']")
    public WebElement workGroupDropDownValueAIEmail;

    @FindBy(xpath = "//a[normalize-space()='Add Autoallocation Rule']")
    public WebElement addAutoAllocationRule;

    @FindBy(xpath = "//*[@id='btnSubmit1'] ")
    public WebElement addNewRoundRobinRule;

    @FindBy(id = "ddlTaskWorkGroupID")
    public WebElement drpdwnWorkGroup;

    @FindBy(id = "ddlRRTaskWorkGroupID")
    public WebElement ddlRRTaskWorkGroupID;

    @FindBy(id = "ddlCriteria")
    public WebElement ddlCriteria;

    @FindBy(id = "ddlThreshold")
    public WebElement ddlThreshold;

    @FindBy(id = "rdoboth")
    public WebElement rdobothAgent;

    @FindBy(id = "rdoonln")
    public WebElement rdoonlnAgent;

    @FindBy(xpath = "//label[text()='Assigned To ']//following-sibling::div//button")
    public WebElement drpDwnSelectAssignee;

    @FindBy(xpath = "//button[@class='multiselect dropdown-toggle full-width btn btn-default']")
    public WebElement drpDwnSelectAssigneeAABasic;

    @FindBy(xpath = "//label[text() = '  Select all']")
    public WebElement selectAllAssignee;

    @FindBy(xpath = "//label[normalize-space()='Abilash alias']")   //
    public WebElement selectAbilash;

    @FindBy(xpath = "//label[normalize-space()='QA User2 Account']")
    public WebElement selectQauser2account;

    @FindBy(xpath = "//label[normalize-space()='QA User4 Account']")
    public WebElement selectQauser4account;

    @FindBy(xpath = "//label[normalize-space()='Content']")
    public WebElement contentLable;

    @FindBy(xpath = "//label[contains(text() , 'QA')]")
    public WebElement selectAssigneeByName;

    @FindBy(id = "txtRRContent")
    public WebElement txtRRContent;

    @FindBy(id = "btnRRSubmit")
    public WebElement btnRRSubmit;

    @FindBy(xpath = "//input[@id='btnSubmit']")
    public WebElement submitButton;

    @FindBy(xpath = "//input[@aria-controls=\"MasterUserTable\"]")
    public WebElement tableSearch;

    @FindBy(xpath = "//table[@id=\"MasterUserTable\"]//tr[1]/td[1]")
    public WebElement ruleTypeFirstRow;

    @FindBy(xpath = "//tr[@class ='odd']/td[text() ='No matching records found']")
    public WebElement noMatchRecords;

    @FindBy(xpath = "//table[@id=\"MasterUserTable\"]//tr[1]/td[3]")
    public WebElement contentFirstRow;

    @FindBy(xpath = "//table[@id=\"MasterUserTable\"]//tr[1]/td[5]")
    public WebElement assigneeTypeFirstRow;

    @FindBy(xpath = "//table[@id=\"MasterUserTable\"]//tr[1]/td[8]")
    public WebElement thresholdFirstRow;

    @FindBy(xpath = "//table[@id=\"MasterUserTable\"]//tr[1]/td[9]/a[@id=\"btnDelCancel\"]")
    public WebElement delFirstRow;

    @FindBy(xpath = "//table[@id=\"MasterUserTable\"]//tr[1]/td[9]/a[@id=\"btnEditSave\"]")
    public WebElement editFirstRow;

    @FindBy(xpath = "//table[@id=\"MasterUserTable\"]//tr[1]/td[9]/a[@id=\"btnDisable\"]")
    public WebElement disableFirstRow;

    @FindBy(xpath = "//table[@id=\"MasterUserTable\"]//tr[1]/td[9]/a[@id=\"btnEnable\"]")
    public WebElement enableFirstRow;

    @FindBy(xpath = "(//*[contains(@class, 'dt-button buttons-excel buttons-html5 fa fa-file-excel-o pull-right')])")
    public WebElement exportExcel;

    @FindBy(xpath = "(//*[contains(@id, 'btnEditSave')])[1]")
    public WebElement editButton;

    @FindBy(xpath = "(//*[contains(@id, 'btnDelCancel')])[1]")
    public WebElement deleteButton;

    @FindBy(xpath = "//input[@type='search']")
    public WebElement searchField;

    @FindBy(xpath = "(//*[contains(@class, 'sorting_asc')])[1]")
    public WebElement ruleCategoryLabel;

    @FindBy(xpath = "(//*[contains(@class, 'sorting')])[2]")
    public WebElement contentLabel;

    @FindBy(xpath = "(//*[contains(@class, 'sorting')])[3]")
    public WebElement taskWorkGroupLabel;

    @FindBy(xpath = "(//*[contains(@class, 'sorting')])[4]")
    public WebElement assigneeLabel;

    @FindBy(xpath = "(//*[contains(@class, 'sorting')])[5]")
    public WebElement operationsLabel;

    @FindBy(xpath = "(//span[contains(text(), 'Please')])")
    public WebElement errorMessage;

    @FindBy(xpath = "(//select[contains(@id, 'ddlCategory')])")
    public WebElement category;

    @FindBy(xpath = "(//select[contains(@id, 'ddlTaskWorkGroupID')])")
    public WebElement workgroup;

    @FindBy(xpath = "//input[@id='txtContent']")
    public WebElement content;

    @FindBy(xpath = "//label[@for='Assignee']//following-sibling::div//button")
    public WebElement assignee;

    @FindBy(xpath = "//strong[text() ='Copyright © 2015 ']")
    public WebElement footer;

    @FindBy(xpath = "//ul[@class = 'multiselect-container dropdown-menu show']")
    public List<WebElement> allAssignee;

    @FindBy(xpath = "(//*[contains(@class, 'radio')])[2]")
    public WebElement assigneeName;

    public AutoAllocationRoundRobinPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}