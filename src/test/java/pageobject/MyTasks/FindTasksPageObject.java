package pageobject.MyTasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class FindTasksPageObject {

    @FindBy(xpath = "(//label[text()='Search:']//input[@type='search'])[1]")
    public WebElement search;

    @FindBy(xpath = "//a[@id='CreatedRecently']")
    public WebElement lnkCreatedRecently;

    @FindBy(xpath = "//a[@id='UpdatedRecently']")
    public WebElement lnkUpdatedRecently;

    @FindBy(xpath = "//a[@id='ResolvedRecently']")
    public WebElement lnkResolvedRecently;

    @FindBy(xpath = "//a[@id='CreatedByMe']")
    public WebElement lnkCreatedByMe;

    @FindBy(xpath = "//a[@id='SearchAll']")
    public WebElement lnkSearchAll;

    @FindBy(xpath = "//a[@id='AssignedByMe']")
    public WebElement lnkAssignedByMe;

    @FindBy(xpath = "//input[@aria-controls='TaskPicker']")
    public WebElement txtSearch;

    @FindBy(xpath = "//div[contains(text(),'Showing 1 to')]")
    public WebElement searchResult;

    @FindBy(xpath = "//div[contains(text(),'Showing 1 to 1 of 1 entries')]")
    public WebElement getsearchResult;

    @FindBy(xpath = "//a[@id='SearchAll']")
    public WebElement searchAll;

    @FindBy(xpath = "//select[@name='TaskPicker_length']")
    public WebElement searchResultdropdown;

    @FindBy(xpath = "//select[@name='TaskPicker_length']")
    public WebElement taskPickerTable;



    @FindBy(xpath = "//table[@id='TaskPicker']/tbody//tr")
    public List<WebElement> getRows;

    @FindBy(xpath = "//table[@id='TaskPicker']/tbody/tr[1]/td[10]/i[1]")
    public WebElement textPriority;

    @FindBy(xpath = "//td[text()='Resolved']")
    public WebElement textResolved;

    @FindBy(xpath = "(//table/tbody[1]//tr)[2]")
    public WebElement getFirstRow;

    @FindBy(xpath = "//tr[1]/td[1]/input")
    public WebElement selectTask;

    @FindBy(xpath = "//i[@title='Reassign Task within Workgroup']")
    public WebElement btnReassignWithinWG;

    @FindBy(xpath = "//div[@id='divSearchResult']//li[3]")
    public WebElement btnReassignToNewWG;

    @FindBy(xpath = "//i[@title='Change Status']")
    public WebElement btnChangeStatus;

    @FindBy(xpath = "//i[@title='DeleteTask']")
    public WebElement btnDeleteTask;

    @FindBy(xpath = "//i[@title='Export To Excel']")
    public WebElement btnExportToExcel;

    @FindBy(xpath = "(//table[@id='TaskPicker']//tbody/tr/td[@class=' Task']/a)")
    public List<WebElement> taskIDlist;

    @FindBy(xpath = "(//tbody/tr/td[@class='dt-body-center sorting_1']/input)")
    public List<WebElement> checkBoxList;

    @FindBy(xpath = "(//tbody/tr/td[@class=' text-center']/i)")
    public List<WebElement> priorityList;

    @FindBy(xpath = "//table//tbody//td[13]")
    public List<WebElement> createdDateList;

    @FindBy(xpath = "(//tbody/tr/td[12]/span)")
    public List<WebElement> AssigneeList;

    @FindBy(xpath = "//button[@id='txtUpdateRMultipleTasks']")
    public WebElement btnUpdateMultipleReassign;

    @FindBy(xpath = "//button[@id='txtCancelMultipleTask']")
    public WebElement btnCancelMultipleReassign;

    @FindBy(xpath = "//label[@for='Status']//following-sibling::div//button")
    public WebElement selectStatus;

    @FindBy(xpath = "//button[@id='btnUpdate']")
    public WebElement btnUpdateStatus;

    @FindBy(xpath = "//input[@id='btnCancel']")
    public WebElement btnCancelStatus;

    @FindBy(xpath = "//div[@class='Editor-editor']")
    public WebElement textStatusComment;

    @FindBy(xpath = "//spanstatus[contains(text(),'Status Changed')]")
    public WebElement textStatusChangedInComments;

    @FindBy(xpath = "//table[@id='TaskPicker']//td[text()='No record found']")
    public WebElement textNoRecord;

    @FindBy(xpath = "//i[contains(@class,'fa-search-plus')]")
    public WebElement btnAdvancedSearch;

    @FindBy(xpath = "//label[normalize-space()='Status']")
    public WebElement lblStatus;




    @FindBy(xpath = "//button[@class='btn-close btn-close-white']")
    public WebElement btnAdvancedSearchClose;

    @FindBy(xpath = "//button[normalize-space()='Build Filter']")
    public WebElement btnExpandBuild;

    @FindBy(xpath = "//button[normalize-space()='Build Filter']")
    public WebElement btnCollapseBuild;

    @FindBy(xpath = "//button[normalize-space()='Task Attributes']")
    public WebElement btnExpandTaskAttribute;

    @FindBy(xpath = "//button[@data-bs-target='#collapseTwo']")
    public WebElement btnCollapseTaskAttribute;

    @FindBy(xpath = "//button[normalize-space()='Date Created/Updated']")
    public WebElement btnExpandDate;

    @FindBy(xpath = "//button[normalize-space()='Date Created/Updated']")
    public WebElement btnCollapseDate;

    @FindBy(xpath = "//input[@id='txtButtonSearch']")
    public WebElement btnSearch;

    @FindBy(xpath = "//input[@id='txtButtonReset']")
    public WebElement btnReset;

    @FindBy(xpath = "//input[@id='txtTaskID']")
    public WebElement textTaskID;

    @FindBy(xpath = "//input[@id='txtClientID']")
    public WebElement textClientID;

    @FindBy(xpath = "//input[@id='txtRequestorName']")
    public WebElement textClientName;

    @FindBy(xpath = "//input[@id='ByText']")
    public WebElement textbyText;

    @FindBy(xpath = "//input[contains(@id,'Summary')]/./../..//label[1]")
    public WebElement summaryUnChecked;

    @FindBy(xpath = "//input[contains(@id,'Summary')][@checked]/./../..//label[1]")
    public WebElement summaryChecked;

    @FindBy(xpath = "//input[contains(@id,'Description')]/./../..//label[1]")
    public WebElement descriptionUnChecked;

    @FindBy(xpath = "//input[contains(@id,'Description')][@checked]/./../..//label[1]")
    public WebElement descriptionChecked;

    @FindBy(xpath = "//input[@id='CreatedBy']/./..//span")
    public WebElement btnCreatedBy;

    @FindBy(xpath = "//input[@id='AssignedBy']/./..//span")
    public WebElement btnAssignee;

    @FindBy(xpath = "(//h4[contains(text(),'Created By')]/./../..//label[text()='Search:']//input[@type='search'])[1]")
    public WebElement textCreatedBySearch;

    @FindBy(xpath = "(//div[@id='myModalAssigned_filter']//label[text()='Search:']//input[@type='search'])[1]")
    public WebElement textAssigneeSearch;

    @FindBy(xpath = "(//label[@for='Workgroup']//following-sibling::div//button)[1]")
    public WebElement dropdownWorkgroup;//label[normalize-space()='Select Workgroup']

    @FindBy(xpath = "//label[normalize-space()='Select Workgroup']")
    public WebElement dropdownWorkgroupLabel;



    @FindBy(xpath = "(//label[text()='Status']//following-sibling::div//button)[1]")
    public WebElement dropdownStatus;

    @FindBy(xpath = "(//label[text()='Task Type']//following-sibling::div//button)[1]")
    public WebElement dropdownTaskType;

    @FindBy(xpath = "(//label[text()='Priority ']//following-sibling::div//button)[1]")
    public WebElement dropdownPriority;

    @FindBy(xpath = "//div[@id='Createdf']//i")
    public WebElement createdFrom;

    @FindBy(xpath = "//div[@id='Createdf']//i")
    public WebElement lblDateCreated_Updated;

    @FindBy(xpath = "//div[@id='Createdt']//i")
    public WebElement createdTo;

    @FindBy(xpath = "//div[@id='Updatedf']//i")
    public WebElement updatedFrom;

    @FindBy(xpath = "//div[@id='Updatedt']//i")
    public WebElement updatedTo;

    @FindBy(xpath = "//div[@id='Duef']//i")
    public WebElement resolutionDueFrom;

    @FindBy(xpath = "//div[@id='DueT']//i")
    public WebElement resolutionDueTo;

    @FindBy(xpath = "//div[@id='ResponseDuef']//i")
    public WebElement responseDueFrom;

    @FindBy(xpath = "//div[@id='ResponseDueT']//i")
    public WebElement responseDueTo;

    @FindBy(xpath = "//div[@id='PlannedF']//i")
    public WebElement plannedFrom;

    @FindBy(xpath = "//div[@id='PlannedT']//i")
    public WebElement plannedTo;

    @FindBy(xpath = "//div[@class='box-body']//div[@id='PlannedT']//i")
    public WebElement aside;

    @FindBy(xpath = "//div[@class='box-body']//div[@id='DueT']//i")
    public WebElement asideresolutionTo;

    @FindBy(xpath = "//div[@class='box-body']//div[@id='ResponseDueT']//i")
    public WebElement asideresponseTo;

    @FindBy(xpath = "//div[@id='TaskPicker_info']")
    public WebElement taskCounts;

    @FindBy(xpath = "(//i[@title='Edit Task'])[1]")
    public WebElement quickEdit;

    @FindBy(xpath = "(//tbody//td[contains(@class,'Task')]/a[contains(text(),'-')])[1]")
    public WebElement getFirstTask;

    @FindBy(xpath = "//table[@id ='TaskPicker']/tbody[1]//tr[1]/td[13]")
    public WebElement getFirstCreatedDate;

    @FindBy(xpath = "//table[@id='TaskPicker']/tbody/tr[1]/td[3]/a")
    public WebElement firstRowTaskId;

    @FindBy(xpath = "//table[@id='TaskPicker']/tbody/tr[1]/td[7]")
    public WebElement firstRowClientEmail;

    @FindBy(xpath = "//table[@id='TaskPicker']/tbody/tr[1]/td[6]")
    public WebElement firstRowClientName;

    public FindTasksPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}