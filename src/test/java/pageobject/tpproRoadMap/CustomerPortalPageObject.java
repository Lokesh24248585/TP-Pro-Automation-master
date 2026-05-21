package pageobject.tpproRoadMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CustomerPortalPageObject {

    // Login
    @FindBy(xpath = "//input[@id='Email']")
    public WebElement email;

    @FindBy(xpath = "//input[@id='Password']")
    public WebElement password;

    @FindBy(xpath = "//button[contains(text(),'Sign in')]")
    public WebElement btnSignIn;

    @FindBy(xpath = "//a[contains(text(),'Reset')]")
    public WebElement reset;

    @FindBy(xpath = "//a[contains(text(),'Sign Up')]")
    public WebElement lnksignUp;

    @FindBy(xpath = "//h4[contains(text(),'Register a new account with us')]")
    public WebElement headingRegister;

    @FindBy(xpath = "//input[@id='Firstname']")
    public WebElement firstname;

    @FindBy(xpath = "//input[@id='Lastname']")
    public WebElement lastName;

    @FindBy(xpath = "//input[@id='ConfirmPassword']")
    public WebElement confirmPassword;

    @FindBy(xpath = "//button[contains(text(),'Sign Up')]")
    public WebElement btnSignUp;

    @FindBy(xpath = "//a[contains(text(),'Forgot Password')]")
    public WebElement forgotPassword;

    @FindBy(xpath = "//input[@value='Cancel']")
    public WebElement btnCancel;

    @FindBy(xpath = "//p[contains(text(),'User created successfully. User should activate th')]")
    public WebElement msgUserRegistered;

    @FindBy(xpath = "//li[contains(text(),'User already exists.')]")
    public WebElement msgUserExists;

    @FindBy(xpath = "//h4[contains(text(),'Enter your email to reset your password.')]")
    public WebElement resetPasswordPage;

    @FindBy(xpath = "//button[contains(text(),'Submit')]")
    public WebElement btnSubmit;

    @FindBy(xpath = "//p[contains(text(),'Please check your email to reset your password.')]")
    public WebElement msgReset;

    @FindBy(xpath = "//*[@class='light-logo']")
    public WebElement logo;

    @FindBy(xpath = "//h3[contains(text(),'My Tasks')]")
    public WebElement headingMytask;

    @FindBy(xpath = "//span[contains(text(),'My Task')]")
    public WebElement lnkMyTask;

    @FindBy(xpath = "//span[contains(text(),'Knowledge Base')]")
    public WebElement lnkKnowledgeBase;

    @FindBy(xpath = "//a[contains(text(),'Create Task')]")
    public WebElement btnCreateTask;

    @FindBy(xpath = "(//label[text()='Search:']//input[@type='search'])[1]")
    public WebElement search;

    @FindBy(xpath = "//select[@name='tblMyTasks_length']")
    public WebElement searchResultDropdown;

    @FindBy(xpath = "//th[contains(text(),'Task Name')]")
    public WebElement headingTaskName;

    @FindBy(xpath = "//th[contains(text(),'Workgroup Name')]")
    public WebElement headingWGName;

    @FindBy(xpath = "//th[contains(text(),'Task Summary')]")
    public WebElement headingTaskSummary;

    @FindBy(xpath = "//th[contains(text(),'Task Description')]")
    public WebElement headingTaskDescription;

    @FindBy(xpath = "//th[contains(text(),'Status')]")
    public WebElement headingStatus;

    @FindBy(xpath = "//th[contains(text(),'Task Creation Date/Time')]")
    public WebElement headingCreation;

    @FindBy(xpath = "//td[contains(text(),'No record found')]")
    public WebElement noRecord;

    @FindBy(xpath = "//div[contains(text(),'Showing 1 to')]")
    public WebElement searchResult;

    @FindBy(xpath = "//a[@id='navbarDropdown']")
    public WebElement profile;

    @FindBy(xpath = "//*[@id='logoutForm']")
    public WebElement btnLogout;

    @FindBy(xpath = "//span[contains(text(),'Users')]")
    public WebElement lnkUsers;

    @FindBy(xpath = "//h3[contains(text(),'Manage Users')]")
    public WebElement headingManageUsers;

    @FindBy(xpath = "//table[@id='userTable']//tbody//tr[1]/td[3]")
    public WebElement userStatus;

    @FindBy(xpath = "//table[@id='userTable']//tbody//tr[1]//button[contains(text(),'Action')]")
    public WebElement btnAction;

    @FindBy(xpath = "//i[@class='fas fa-wrench']/../..//*[contains(@href,'users')]")
    public WebElement changeStatus;

    @FindBy(xpath = "//i[@class='fas fa-wrench']/../..//*[contains(@href,'userroles')]")
    public WebElement changeuserroles;

    @FindBy(xpath = "//input[@id='IsActive'][@checked='checked']")
    public WebElement checkedStatus;

    @FindBy(xpath = "//input[@id='IsActive']")
    public WebElement uncheckedStatus;

    @FindBy(xpath = "//button[@id='save']")
    public WebElement btnSave;

    @FindBy(xpath = "//div[@id='userTable_info']")
    public WebElement searchList;

    @FindBy(xpath = "//ul//li[contains(text(),'Your account is deactivated')]")
    public WebElement accountvalidationMsg;

    @FindBy(id = "ddlTaskWorkGroupID")
    public WebElement ddlTaskWorkGroupID;

    @FindBy(id = "ddlTaskType")
    public WebElement ddlTaskType;

    @FindBy(id = "txtSummary")
    public WebElement txtSummary;

    @FindBy(id = "txtEditor")
    public WebElement txtEditor;

    @FindBy(id = "txtCreateTaskAPI")
    public WebElement txtCreateTaskAPI;

    @FindBy(xpath = "//tbody//td[1]")
    public WebElement tableFirstRowTaskID;

    @FindBy(xpath = "//tbody//td[4]")
    public WebElement tableFirstRowTaskStatus;

    @FindBy(xpath = "//h3[contains(text(),'Create New Task')]")
    public WebElement headingCreateTask;

    @FindBy(xpath = "//select[@id='ddlTaskWorkGroupID']")
    public WebElement workgroup;

    @FindBy(xpath = "//input[@id='txtSummary']")
    public WebElement summary;

    @FindBy(xpath = "//select[@id='ddlTaskType']")
    public WebElement taskType;

    @FindBy(xpath = "//select[@id='ddlPriority']")
    public WebElement priority;

    @FindBy(xpath = "(//label[@for='inputPassword3'])[2]")
    public WebElement getClientName;

    @FindBy(xpath = "//textarea[@id='txtEditor']")
    public WebElement description;

    @FindBy(xpath = "//input[@id='file-3']")
    public WebElement btnChooseFile;

    @FindBy(xpath = "//button[@id='txtCreateTaskAPI']")
    public WebElement btnCreate;

    @FindBy(xpath = "//h3[contains(text(),'Popular articles')]")
    public WebElement popularArticles;

    @FindBy(xpath = "//div[@id='kbArticles']//ul/li")
    public List<WebElement> articles;

    @FindBy(xpath = "(//div[@id='kbArticles']//ul/li)[1]")
    public WebElement firstArticle;

    @FindBy(xpath = "//h3[@id='ttl']")
    public WebElement title;

    @FindBy(xpath = "//table[@id='tblMyTasks']//tbody//td[1]")
    public WebElement columnTaskIds;

    @FindBy(xpath = "//table[@id='tblMyTasks']//tbody//tr[1]//td[1]")
    public WebElement getTaskId;

    @FindBy(xpath = "//table[@id='tblMyTasks']//tbody//tr[1]")
    public WebElement getFirstTask;

    @FindBy(xpath = "//table[@id='tblMyTasks']//tbody//tr[1]//td[4]")
    public WebElement getTaskStatus;

    @FindBy(xpath = "//h3[text() ='Knowledge Base']")
    public WebElement headerKnowledgeBase;

    @FindBy(xpath = "//span[text() ='Knowledge Base']")
    public WebElement lnkMenuKnowledgeBase;

    @FindBy(xpath = "//button[contains(@class,'multiselect dropdown')]")
    public WebElement ddpWorkgrpKB;

    @FindBy(xpath = "//a[@class=\"multiselect-all\"]")
    public WebElement ddpWorkgrpKBSelectAll;

    @FindBy(xpath = "//label[text()=\" AIE - AI Email Extraction\"]")
    public WebElement ddpWorkgrpKBAIEmailExtraction;

    @FindBy(xpath = "//h4[text() ='Recent Articles']/parent::div//a")
    public WebElement recentArticleName;

    @FindBy(xpath = "//h4[text() ='All Articles']/parent::div//table//a")
    public WebElement AllArticleName;

    @FindBy(id = "search")
    public WebElement searchKB;

    public CustomerPortalPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}