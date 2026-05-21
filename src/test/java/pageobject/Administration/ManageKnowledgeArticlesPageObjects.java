package pageobject.Administration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ManageKnowledgeArticlesPageObjects {

    @FindBy(xpath = "//a[contains(text(),'Administration')]")
    public WebElement lnkAdministration;

    @FindBy(xpath = "//h3[text() =' Manage Knowledge Articles ']")
    public WebElement txtHeaderKnowledgeArticles;

    @FindBy(xpath = "//span[text() ='Manage Knowledge Base']")
    public WebElement lnkKnowledgeBaseMenu;

    @FindBy(id = "MainMenu_261")
    public WebElement lnkKnowledgeBaseMenuByID;

    @FindBy(xpath = "//a[@name ='/Knowledgebase/ManageKnowledgeArticles/']")
    public WebElement lnkManageKnowledgeArticles;

    @FindBy(id = "txtTitle")
    public WebElement txtTitle;

    @FindBy(id = "ddlTaskWorkGroupID")
    public WebElement drpdwnWorkGroup;

    @FindBy(id = "ddlTaskType")
    public WebElement drpdwnTaskType;

    @FindBy(id = "ddlKBLanguage")
    public WebElement ddlKBLanguage;

    @FindBy(id = "ddlLanguage")
    public WebElement drpdwnLanguageAddNewScreen;

    @FindBy(id = "txtKBID")
    public WebElement drpdwnKB;

    @FindBy(id = "txtCreatedBy")
    public WebElement txtCreatedBy;

    @FindBy(id = "txtCreatedDate")
    public WebElement txtCreatedDate;

    @FindBy(id = "txtUpdatedDate")
    public WebElement txtUpdatedDate;

    @FindBy(id = "txtUpdatedBy")
    public WebElement txtUpdatedBy;

    @FindBy(xpath = "//div[@class='Editor-editor']")
    public WebElement txtDescription;

    @FindBy(xpath = "(//*[contains(@class, 'Editor-editor')])")
    public WebElement desctext;

    @FindBy(id = "btnUpdate")
    public WebElement btnUpdate;

    @FindBy(id = "btnSearch")
    public WebElement btnSearch;

    @FindBy(id = "btnReset")
    public WebElement btnReset;

    @FindBy(xpath = "//*[@type=\"search\"]")
    public WebElement txtTableSearch;

    @FindBy(xpath = "(//*[@class=\"fa fa-paperclip\"])[1]")
    public WebElement lnkTableAttachment;

    @FindBy(xpath = "(//*[@class=\"fa fa-edit\"])[1]")
    public WebElement lnkTableEdit;

    @FindBy(xpath = "(//*[@class=\"fa fa-solid fa-trash\"])[1]")
    public WebElement lnkTableDelete;

    @FindBy(xpath = "(//*[@class=\"fa fa-regular fa-eye-slash\"])[1]")
    public WebElement lnkTableShowHide;

    @FindBy(xpath = "(//*[@class=\"fa fa-regular fa-file\"])[1]")
    public WebElement lnkTablePublishFile;

    @FindBy(id = "UploadFile")
    public WebElement btnUploadFile;

    @FindBy(xpath = "(//*[@class=\"fa fa-edit\"])[1]")
    public WebElement btnEditScreen;

    @FindBy(xpath = "//th[text()= 'Actions & Attachments']")
    public WebElement txtActionsTableView;

    @FindBy(xpath = "//a[contains(text(),'KBART')]")
    public List<WebElement> txtKBTableViewData;

    @FindBy(xpath = "//span[contains(text(),' No ')]")
    public List<WebElement> txtNotPublished;

    @FindBy(xpath = "//*[@class=\"fa fa-solid fa-trash\"]")
    public List<WebElement> allLnkTableDelete;

    @FindBy(xpath = "//*[@class=\"fa fa-regular fa-file\"]")
    public List<WebElement> allLnkTablePublishFile;

    @FindBy(xpath = "//*[@class=\"fa fa-edit\"]")
    public List<WebElement> allLnkTableEdit;

    @FindBy(id = "lnkAddKnowledgeArticle")
    public WebElement lnkAddKnowledgeArticle;

    @FindBy(xpath = "//h3[text() =' Add Knowledge Article ']")
    public WebElement headerAddNewArticle;

    @FindBy(id = "btnCreate")
    public WebElement btnCreate;

    @FindBy(xpath = "//label[text()='Task Type ']//following-sibling::div//button")
    public WebElement selectTaskType;

    @FindBy(xpath = "//label[contains(text() , 'Full Formatting')]")
    public WebElement tasktypeFullFormatting;

    @FindBy(xpath = "//tbody/tr[1]/td[3]/a")
    public WebElement txtTitleFirstRow;

    @FindBy(xpath = "//tbody/tr[1]/td[11]/span")
    public WebElement txtPublishFirstRow;

    @FindBy(xpath = "//tbody/tr[1]/td[3]/a")
    public WebElement txtDescFirstRow;

    public ManageKnowledgeArticlesPageObjects(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}