package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AdministrationPageObjects {

    //Manage Workgroups
    @FindBy(xpath = "//a[contains(text(),'Administration')]")
    public WebElement lnkAdministration;

    @FindBy(xpath = "//a[@id='ResolvedRecently']")
    public WebElement lnkResolvedRecently;

    @FindBy(xpath = "//button[@onclick='AddWorkGroup()']")
    public WebElement btnAddWorkGroup;

    @FindBy(xpath = "//input[@id='txtWorkGroupName']")
    public WebElement txtWorkGroupName;

    @FindBy(xpath = "//input[@id='chkCustomerPortal']")
    public WebElement btnCustomerPortal;

    @FindBy(xpath = "//input[@id='chkNotifyClient']")
    public WebElement btnNotifyClient;

    @FindBy(xpath = "//input[@id='chkEnableNotifyClient']")
    public WebElement btnEnableNotifyClient;

    @FindBy(xpath = "//input[@id='chkNotifyApprover']")
    public WebElement btnNotifyApprover;

    @FindBy(xpath = "//input[@id='chkEnableNotifyApprover']")
    public WebElement btnEnableNotifyApprover;

    @FindBy(xpath = "//label[text()='Select Workgroup Lead ']//following-sibling::div//button")
    public WebElement selectWorkgroupLead;

    @FindBy(xpath = "//input[@id='txtWorkGroupID']")
    public WebElement txtWorkGroupID;

    @FindBy(xpath = "//textarea[@id='txtDescription']")
    public WebElement txtDescription;

    @FindBy(xpath = "//button[@id='btnSaveWorkGroup']")
    public WebElement btnCreateWorkGroup;

    @FindBy(xpath = "//button[@id='send']")
    public WebElement btnCancelWorkGroup;

    @FindBy(xpath = "//span[contains(text(),'Please ')]")
    public WebElement errormsg;

    //Security Admin
    @FindBy(xpath = "//span[contains(text(),'Security Admin')]")
    public WebElement lnkSecurityAdmin;

    @FindBy(xpath = "//span[contains(text(),'Manage Workgroups')]")
    public WebElement lnkManageWorkGroups;

    @FindBy(xpath = "//tr[td[normalize-space()='EGD']]//a[contains(@class,'fa-edit')]")
    public WebElement lnkeditWorkgroup;

    @FindBy(xpath = "//a[@name='/ManageUsers/LoadManageUsers/']")
    public WebElement lnkManageUsers;

    @FindBy(xpath = "//a[@name='/ManageGroups/Index/']")
    public WebElement lnkManageGroups;

    @FindBy(xpath = "//a[@id='lnkAddNewUser']")
    public WebElement btnAddNewUser;

    @FindBy(xpath = "//strong[text()='Notepad ']")
    public WebElement btnNotepad;

    @FindBy(xpath = "//i[@class='fa fa-file']")
    public WebElement btnNotepadForAssignGroups;

    @FindBy(xpath = "//input[@id='btnCreateNote']")
    public WebElement btnCreateNote;

    @FindBy(xpath = "//input[@id='btnSearchNote']")
    public WebElement btnSearchNote;

    @FindBy(xpath = "//a[@id='btnDelCancel']")
    public WebElement btnDelete;

    @FindBy(xpath = "//label[@for='Workgroup']//following-sibling::div//button[@title='Select']")
    public WebElement selectCategory;

    @FindBy(xpath = "//textarea[@id='txtNote']")
    public WebElement txtNote;

    @FindBy(xpath = "//button[@id='btnAddNote']")
    public WebElement btnAddNote;

    @FindBy(xpath = "(//button[@class='close'])[1]")
    public WebElement btnCloseNote;

    @FindBy(xpath = "(//label[contains(text(),' User Notes')])[2]")
    public WebElement usernoteCategory;

    @FindBy(xpath = "//label[@for='ddlUserDomain']//following-sibling::div//button")
    public WebElement selectDirectory;

    @FindBy(xpath = "//label[@for='ddlSuffix']//following-sibling::div//button")
    public WebElement selectSuffix;

    @FindBy(xpath = "//label[@for='ddlTimeZone']//following-sibling::div//button")
    public WebElement selectTimeZone;

    @FindBy(xpath = "//label[@for='ddlLicense']//following-sibling::div//button")
    public WebElement selectLicenses;

    @FindBy(xpath = "(//label[contains(text(),'Unique')])[1]")
    public WebElement chooseLicense;

    @FindBy(xpath = "(//label[@class='control-label col-sm-5']//following-sibling::div//select)[5]")
    public WebElement selectIPRange;

    @FindBy(xpath = "//input[@id='txtUserName']")
    public WebElement txtUserName;

    @FindBy(xpath = "//input[@id='txtFirstName']")
    public WebElement txtFirstName;

    @FindBy(xpath = "//input[@id='txtMiddleName']")
    public WebElement txtMiddleName;

    @FindBy(xpath = "//input[@id='txtLastName']")
    public WebElement txtLastName;

    @FindBy(xpath = "//input[@id='chkMobileAccess']")
    public WebElement btnchkMobileAccess;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement txtPassword;

    @FindBy(xpath = "//input[@id='txtVerifyPassword']")
    public WebElement txtVerifyPassword;

    @FindBy(xpath = "//input[@id='txtEmail']")
    public WebElement txtEmail;

    @FindBy(xpath = "//input[@id='txtPhoneNo']")
    public WebElement txtPhoneNo;

    @FindBy(xpath = "//input[@id='btnCreate']")
    public WebElement btnCreateUser;

    @FindBy(xpath = "//label[contains(text(),'Search:')]//following-sibling::input")
    public WebElement txtSearch;

    @FindBy(xpath = "(//a[@id='btnGetMemberCount'])[1]")
    public WebElement membershipCount;

    @FindBy(xpath = "(//tbody/tr[1]/td[4]/input)[1]")
    public WebElement selectWorkgroupMember;

    @FindBy(xpath = "//input[@type = 'checkbox']")
    public List<WebElement> selectAllWorkgroupMember;

    @FindBy(xpath = "//input[@aria-controls='MangeGroupDataTable']")
    public WebElement txtSearchInManageGroups;

    @FindBy(xpath = "//table[@id='datatableNotepad']//td[3]")
    public WebElement txtCreatedBy;

    @FindBy(xpath = "(//input[@id='chkRequired'])[1]")
    public WebElement chkboxgrantAccess;

    @FindBy(xpath = "(//a[@id='lnkGetPrivilegeCount'])[1]")
    public WebElement selectWebPrivilegeCount;

    @FindBy(xpath = "//h3[contains(text(),'Manage Web Privileges For Group :')]")
    public WebElement headingManageWebPrivileges;

    @FindBy(xpath = "//h3[contains(text(),'SMTP Mail Server')]")
    public WebElement headingMailServer;

    @FindBy(xpath = "//input[@id='btnCancel']")
    public WebElement btnCancelUser;

    @FindBy(xpath = "//input[@id='btnDeactivate']")
    public WebElement btnDeactivateUser;

    @FindBy(xpath = "//label[text()='Search:']/input")
    public WebElement searchbox;

    @FindBy(xpath = "//a[@id='lnkUserName']")
    public WebElement lnkUserName;

    @FindBy(xpath = "//input[@value='Update']")
    public WebElement btnUpdate;

    @FindBy(xpath = "(//a[@id='lnkGetPrivilegeCount'])[1]")
    public WebElement lnkGetPrivilegeCount;

    @FindBy(xpath = "(//input[@id='chkRequired'])[1]")
    public WebElement btnGrantAccess;

    @FindBy(xpath = "(//a[@id='lnkUserName'])[1]")
    public WebElement selectFirstUser;

    @FindBy(xpath = "//h3[contains(text(),'Create User')]")
    public WebElement headingCreateUser;

    //Application Settings
    @FindBy(xpath = "//span[contains(text(),'Application Settings')]")
    public WebElement lnkApplicationSettings;

    @FindBy(xpath = "//li[@class=\"nav-item treeview active\"]//span[text() = 'Application Settings']")
    public WebElement lnkApplicationSettingsActive;

    @FindBy(xpath = "//a[@name='/ManageMailServer/ManageMailServers/']")
    public WebElement lnkManageMailServers;

    @FindBy(xpath = "//a[@name='/ApplicationSettings/ManageLicenses/']")
    public WebElement lnkManageLicenses;

    @FindBy(xpath = "//*[contains(text(),' Add License')]")
    public WebElement btnAddLicense;

    @FindBy(xpath = "//button[contains(text(),'Add license')]")
    public WebElement btnLicense;

    @FindBy(xpath = "//span[@class='medatory']")
    public WebElement mandatoryfields;

    @FindBy(xpath = "//a[@name='/ApplicationSettings/CompanyHolidays/']")
    public WebElement lnkManageCompanyHolidays;

    @FindBy(xpath = "//a[@id='lnkAddCompanyHoliday']")
    public WebElement btnAddCompanyHoliday;

    @FindBy(xpath = "//label[@class='control-label col-sm-3 ']//following-sibling::div//button")
    public WebElement selectWorkGroupInCompanyHoliday;

    @FindBy(xpath = "//input[@name='CompanyHolidays.Name']")
    public WebElement txtHolidayName;

    @FindBy(xpath = "//input[@id='txtDate']")
    public WebElement selectDate;

    @FindBy(xpath = "//button[@id='btnUpdate']")
    public WebElement btnAddHoliday;

    @FindBy(xpath = "//button[@class='demo-panel-ref-btn btn btn-default']")//(//i[@id='edit'])[1]
    public WebElement editHoliday;

    @FindBy(xpath = "(//i[@id='delete'])[1]")
    public WebElement deleteHoliday;

    @FindBy(xpath = "//span[contains(text(),'Email Notification')]")
    public WebElement lnkEmailNotification;

    @FindBy(xpath = "//h3[contains(text(),'Manage Notifications and Alerts')]")
    public WebElement headingEmailNotification;

    @FindBy(xpath = "//span[contains(text(),'Task Settings')]")
    public WebElement lnkTaskSettings;

    @FindBy(xpath = " //a[@name='/TaskSetting/ManageTaskPriority/']")
    public WebElement lnkManageTaskPriority;

    @FindBy(xpath = "//a[@id='lnkAddNewPriority']")
    public WebElement btnAddPriority;

    @FindBy(xpath = "//input[@id='txtColorCode']")
    public WebElement selectColor;

    @FindBy(xpath = "//i[@class='fa fa-upload']")
    public WebElement btnUploadIcon;

    @FindBy(xpath = "//button[@id='btnOk']")
    public WebElement btnOK;

    @FindBy(xpath = "//button[contains(text(),'Create')]")
    public WebElement btnCreate;

    @FindBy(xpath = "//input[@id='txtName']")
    public WebElement txtPriorityName;

    @FindBy(xpath = "(//i[@class='fa fa-edit'])[1]")
    public WebElement editPriority;

    @FindBy(xpath = "//button[contains(text(),'Update')]")
    public WebElement btnupdate;

    @FindBy(xpath = "//button[@data-bs-original-title='Delete']")
    public WebElement btnDeletePriority;

    @FindBy(xpath = "//a[@name='/TaskSetting/ManageTaskType/']")
    public WebElement lnkManageTaskType;

    @FindBy(xpath = "//a[@id='lnkAddNewTaskType']")
    public WebElement btnAddTaskType;

    @FindBy(xpath = "//input[@id='txtName']")
    public WebElement txtTaskTypeName;

    @FindBy(xpath = "//input[@id='txtMailboxName']")
    public WebElement txtMailboxName;

    @FindBy(xpath = "(//label[@for='WorkGroup']//following-sibling::div//button)[1]")
    public WebElement selectWorkGroupForTaskType;

    @FindBy(xpath = "(//label[@for='WorkGroup']//following-sibling::div//button)[2]")
    public WebElement selectDefaultPriority;

    @FindBy(xpath = "//input[@id='txtResponseSLA']")
    public WebElement txtResponseSLA;

    @FindBy(xpath = "//input[@id='txtSLA']")
    public WebElement txtResolutionSLA;

    @FindBy(xpath = "(//i[@class='fa fa-edit'])[1]")
    public WebElement editTaskType;

    @FindBy(xpath = "(//table[@id='datatable']/tbody//a[@id='lnkUserName'])")
    public List<WebElement> getUsernames;

    @FindBy(xpath = "//select[@name='datatable_length']")
    public WebElement searchResults;

    @FindBy(xpath = "(//a[@id='lnkGroupCount'])[1]")
    public WebElement grouplink;

    @FindBy(xpath = "//i[@title='Audit Trail']")
    public WebElement auditTrail;

    @FindBy(xpath = "//a[@title='Created by']")
    public WebElement usericon;

    @FindBy(xpath = "(//td[@class='sorting_1'])[1]")
    public WebElement selectUser;

    @FindBy(xpath = "//input[@id='CreatedBy']")
    public WebElement displayedUsername;

    @FindBy(xpath = "(//a[@id='lnkIndividualPrivileges'])[1]")
    public WebElement webPrivilegesLink;

    @FindBy(xpath = "//span[contains(text(),'Manage Fields')]")
    public WebElement lnkManageFields;

    @FindBy(xpath = "//a[@name='/ManagerCustomFields/ViewCustomControls/']")
    public WebElement lnkManageCustomFields;

    @FindBy(xpath = "(//table[@id='datatableCustomControl']/tbody//td[@class='sorting_1'])")
    public List<WebElement> getCustomfields;

    @FindBy(xpath = "//a[@id='lnkAddCustomControl']")
    public WebElement btnAddCustomControl;

    @FindBy(xpath = "//input[@id='txtControlName']")
    public WebElement txtControlName;

    @FindBy(xpath = "//span[contains(text(),'Manage IP Range')]")
    public WebElement lnkManageIPRange;

    @FindBy(xpath = "//span[contains(text(),'Manage Knowledge Base')]")
    public WebElement lnkManageKnowledgeBase;

    //UserAccess
    @FindBy(xpath = "//span[contains(text(),'UserAccess')]")
    public WebElement lnkUserAccess;

    @FindBy(xpath = "//select[@id='ddlUserAccessType']")
    public WebElement selectUserAccessType;

    @FindBy(xpath = "//select[@id='ddlPrevUserList']")
    public WebElement prevUserList;

    @FindBy(xpath = "//button[@id='btnSaveWorkGroup']")
    public WebElement btnSaveWorkgroup;

    @FindBy(xpath = "//select[@id='ddlUserAccountType']")
    public WebElement selectUserAccType;

    @FindBy(xpath = "//input[@id='txtPhoneNumber']")
    public WebElement txtUserPhonenum;

    @FindBy(xpath = "//select[@id='ddlUserGroup']")
    public WebElement selectUserGroup;

    @FindBy(xpath = "//select[@id='ddlWorkGroupList']")
    public WebElement selectWorkGroup;

    @FindBy(xpath = "//input[@id='btnSubmit']")
    public WebElement btnSubmit;

    @FindBy(xpath = "(//h4[normalize-space()='Edit Workgroup'])[1]")
    public WebElement headingEditWG;

    @FindBy(xpath = "//button[@data-id='ddlLeadAssignee']")
    public WebElement selectWGLead;//input[@role='combobox' and @aria-autocomplete='list']

    @FindBy(xpath = "//input[@role='combobox' and @aria-autocomplete='list']")
    public WebElement inputboxWGLead;

    @FindBy(xpath = "//button[@data-id='ddlLeadAssignee']")
    public WebElement userselection;

    @FindBy(xpath = "//button[@id='btnUpdateWorkGroup']")
    public WebElement btnUpdateWG;

    @FindBy(xpath = "//label[@for='ddlWorkgroup']//following-sibling::div//button")
    public WebElement selectWorkGroupForCustomField;

    @FindBy(xpath = "//label[@for='ddlControlType']//following-sibling::div//button")
    public WebElement selectControlType;

    @FindBy(xpath = "//textarea[@id='txtAreaDescription']")
    public WebElement description;

    @FindBy(xpath = "//input[@id='txtControlValue']")
    public WebElement controlValue;

    @FindBy(xpath = "//button[@id='btnAdd']")
    public WebElement btnAdd;

    @FindBy(xpath = "//input[@id='btnSave']")
    public WebElement btnSave;

    @FindBy(xpath = "//a[@id='lnkBackToManageControls']")
    public WebElement lnkBack;

    public AdministrationPageObjects(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}