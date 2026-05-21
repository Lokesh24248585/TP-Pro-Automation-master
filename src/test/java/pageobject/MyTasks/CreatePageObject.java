package pageobject.MyTasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CreatePageObject {

    @FindBy(xpath = "//h4[normalize-space()='Create New Task']")
    public WebElement pageCreateNewTask;

    @FindBy(xpath = "//button[@title='--Select workgroup--']")
    public WebElement elementWorkgroup;//select[@id='ddlTaskWorkGroupID1']

    @FindBy(xpath = "//select[@id='ddlTaskWorkGroupID']/following-sibling::div//button[contains(@class,'dropdown-toggle')]")
    public WebElement elementWorkgroup1;



    @FindBy(xpath = "//button[contains(@title, 'EGD - EU GDPR') or .//span[text()='EGD - EU GDPR']]")//label[@for='Workgroup']//following-sibling::div//button
    public WebElement selectedWorkgroup;



    @FindBy(xpath = "//label[@for='Workgroup']/ancestor::div[@class='form-group']//following-sibling::ul/li/a")
    public List<WebElement> workgroups;

    @FindBy(xpath = "//button[contains(@class,'multiselect')]")
    public WebElement workgroups1;

   /* @FindBy(id = "txtCreateTask")
    public WebElement btnCreateTask;*/

    @FindBy(xpath = "//input[@id='txtCreateTask']")
    public WebElement btnCreateTask;

    @FindBy(xpath = "//span[@class='field-validation-error'][contains(text(),'Please ')]")
    public WebElement textMandatoryFieldsError;

    @FindBy(xpath = "//span[@id='replicateID']")
    public WebElement btnReplicate;

    @FindBy(xpath = "//input[@aria-controls='TaskPicker']")
    public WebElement textReplicateSearch;

    @FindBy(xpath = "(//td[@class='sorting_1'])[1]")
    public WebElement columnTask;

    @FindBy(xpath = "//td[contains(text(),'Loading...')]")
    public WebElement loading;

    @FindBy(xpath = "//input[@value='Clear']")
    public WebElement btnClear;

    @FindBy (xpath = "//select[@id='ddlTaskType']/following-sibling::div//button[contains(@class,'multiselect') and contains(@class,'dropdown-toggle')]") //label[@id='lblTaskType']//following-sibling::div//button
    public WebElement taskType;

    @FindBy (xpath = "//select[@id='ddlTaskType']/following-sibling::div//button") //label[@id='lblTaskType']//following-sibling::div//button
    public WebElement taskType2;



    //button[@title='--Select--' and contains(@class,'multiselect')]
    @FindBy(xpath = "//label[@for='ddlTaskType']/following-sibling::div//button[contains(@class, 'multiselect')]") //label[@id='lblTaskType']//following-sibling::div//button
    public WebElement taskType1;

    @FindBy (xpath = "//ul[contains(@class, 'multiselect-container dropdown-menu show')]//label[normalize-space(.)='Breach Reporting']") //label[@id='lblTaskType']//following-sibling::div//button
    public WebElement BreachReporting;

    @FindBy(xpath = "//label[normalize-space(text())='Status']")
    public WebElement statuslabel;



    @FindBy(xpath = "//ul[@class='multiselect-container dropdown-menu show']//li")
    public WebElement taskTypeoptions;

    @FindBy(xpath = "//label[@id='lblTaskType']/ancestor::div[@class='form-group']//following-sibling::ul/li/a")
    public List<WebElement> taskTypes;

    @FindBy(xpath = "//select[@id='ddlTaskType']/following-sibling::div//button[contains(@class,'multiselect')]")
    public WebElement tasktypeDropdown;

    @FindBy(xpath = "//span[contains(text(),'Unassigned')]")
    public WebElement textUnassigned;

    @FindBy(xpath = "//label[@id='lblassignee']")
    public WebElement assignee;

    @FindBy(xpath = "//label[@id='lblassignee']")
    public WebElement lblAssigneeInRessigntkwithnwg;

    @FindBy(xpath = "//label[@for='Assignee']/following-sibling::div//a")
    public WebElement assignee1;

    @FindBy(xpath = "//label[normalize-space(.)='Assignee']/following-sibling::div//button[@data-bs-toggle='dropdown']")
    public WebElement assigneeDropdown;


//(//img[@src='/mandatory/img/assirnf_to.png'])[1]
    @FindBy(xpath = "//input[@id='txtSLAHrs']")
    public WebElement resolutionSLA;

    @FindBy(xpath = "//input[@id='txtDueDate']")
    public WebElement resolutionDueDate;

    @FindBy(xpath = "//select[@id='ddlTaskWorkGroupID']/following-sibling::div/button")
    public WebElement workgroup1;

    @FindBy(xpath = "//input[@id='txtResponseDueDate']")
    public WebElement responseDueDate;

    @FindBy(xpath = "//input[@id='txtResponseSLAHrs']")
    public WebElement responseSLA;

    @FindBy(xpath = "//input[@id='txtClientID']")
    public WebElement clientId;

    @FindBy(xpath = "//input[@id='txtClientName']")
    public WebElement clientName;

    @FindBy(xpath = "//input[@id='txtClientEmail']")
    public WebElement clientEmail;

    @FindBy(xpath = "//label[@id='lblFollowUp']//following-sibling::div//button")
    public WebElement followUp;

    @FindBy(xpath = "//label[text()='Show on Follow up Portlet']/following-sibling::div//button[@title='No']")
    public WebElement ShowOnfollowUpPortlet;



    @FindBy(xpath = "//input[@id='txtSummary']")
    public WebElement summary;

    @FindBy(xpath = "//span[contains(text(),'Choose file')]/./../input")
    public WebElement btnAttachFile;

    @FindBy(xpath = "//input[@type='file']") //Updated
    public WebElement btnChooseFile;

    @FindBy(xpath = "//a[contains(text(),'X')]")
    public WebElement btnDeleteFile;

    @FindBy(xpath = "//label[@for='Follow Up Date']/following-sibling::div//i[@class='fa-calendar fa']")
    public WebElement targetdate;

    @FindBy(xpath = "//label[text()='Target Follow up Date']/following-sibling::div//input[@id='txtFollowUpDate']")
    public WebElement targefollowupdate;



    @FindBy(xpath = "(//div[@class='datepicker']//th[@class='switch'])[1]")
    public WebElement currentMonth;

    @FindBy(xpath = "(//div[@class='datepicker']//th[@class='switch'])[2]")
    public WebElement currentYear;

    @FindBy(xpath = "//label[@for='ddlPriority']/following-sibling::div//button[@title='Critical']")
    public WebElement priority;

    @FindBy(xpath = "//div[@class='Editor-editor']")
    public WebElement description;

    @FindBy(xpath = "//span[contains(text(),'Sender Category')]/./../..//select")
    public WebElement senderCategory;

    @FindBy(xpath = "//span[contains(text(),'Sender Type')]/./../..//select")
    public WebElement senderType;

    @FindBy(xpath = "//span[contains(text(),'Nature of Request')]/./../..//select")
    public WebElement natureOfRequest;

    @FindBy(xpath = "//span[contains(text(),'Case ID')]/./../..//input")
    public WebElement caseID;

    @FindBy(xpath = "//span[contains(text(),'DSR Category')]/./../..//select")
    public WebElement dsrCategory;

    @FindBy(xpath = "//span[contains(text(),'Purchase request')]/./../..//input")
    public WebElement purchaseRequest;

    @FindBy(xpath = "//span[contains(text(),'Other Request')]/./../..//input")
    public WebElement otherRequest;

    @FindBy(xpath = "//span[text()='GDPR']/./../..//input")
    public WebElement gdpr;

    @FindBy(xpath = "//label[@for='Planned Start Date']/./..//i[@class='fa fa-calendar']")
    public WebElement plannedStartDate;

    @FindBy(xpath = "(//div[@class='bootstrap-datetimepicker-widget dropdown-menu'][2]//tr/th[@class= 'switch'])[1]")
    public WebElement psmonthHeader;

    @FindBy(xpath = "(//div[@class='bootstrap-datetimepicker-widget dropdown-menu'][2]//tr/th[@class= 'switch'])[2]")
    public WebElement psYearHeader;

    @FindBy(xpath = "(//div[@class='bootstrap-datetimepicker-widget dropdown-menu'][4]//tr/th[@class= 'switch'])[1]")
    public WebElement tfmonthHeader;

    @FindBy(xpath = "(//div[@class='bootstrap-datetimepicker-widget dropdown-menu'][4]//tr/th[@class= 'switch'])[2]")
    public WebElement tfYearHeader;

    @FindBy(xpath = "//label[@for='Follow Up Date']/./..//i[@class='fa fa-calendar']")
    public WebElement followUpDate;

    @FindBy(id = "btnAgentAvailability")
    public WebElement btnAgentAvailability;

    @FindBy(xpath = "(//input[@type=\"search\"])[2]")
    public WebElement seacrhAgentAvailability;

    @FindBy(xpath = "//tr[@role=\"row\"]/td[5]/span")
    public WebElement taskCountForAgent;

    @FindBy(xpath = "//tr[@role=\"row\"]/td[3]/span")
    public WebElement availabilityStatue;

    @FindBy(id = "btnCloseModalUserAvailability")
    public WebElement btnCloseModalUserAvailability;

    @FindBy(xpath = "//*[contains(text(),'Requester office location')]/../..//input")
    public WebElement requestorOfficeLocation;

    @FindBy(xpath = "//span[contains(text(),'Request type')]/../..//input")
    public WebElement requestType;

    @FindBy(xpath = "//span[contains(text(),'Request category')]/../..//input")
    public WebElement requestCategory;

    public CreatePageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}