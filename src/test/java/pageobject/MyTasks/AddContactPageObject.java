package pageobject.MyTasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AddContactPageObject {

    @FindBy(xpath = "(//li[@class='nav-item active']//a[@id='MainMenu_232']")
    public WebElement menuAddContact;

    @FindBy(xpath = "//li[contains(@class,'nav-item') and contains(@class,'treeview')]//span[normalize-space(text())='Contact Management']")
    public WebElement contactManagement;

    @FindBy(xpath = "//ul[contains(@class,'treeview-menu') and contains(@class,'menu-open')]//a[normalize-space()='Master Contact List']")
    public WebElement menuAddMasterContact;

    @FindBy(xpath = "//a[@id='MainMenu_231']//span[text()='Contact Management']")
    public WebElement menuContactManagement;

    @FindBy(xpath = "//ul[contains(@class,'treeview-menu') and contains(@class,'menu-open')]//a[normalize-space()='Master Contact List']")
    public WebElement masterContactList;

    @FindBy(xpath = "(//a[@name='/AddContact/UserContact/'])[1]")
    public WebElement personalContactList;

    @FindBy(xpath = "//h4[@class='mb-0' and normalize-space()='Master Contact List']")
    public WebElement headingMasterContact;

    @FindBy(xpath = "//button[@onclick='AddContact()' and contains(@class,'btn-secondary')]")
    public WebElement btnAddMasterContact;

    @FindBy(xpath = "//h5[normalize-space()='Add contact details']")
    public WebElement headingAddContact;

    @FindBy(xpath = "//select[@id='ddlSuffix']")
    public WebElement dropdownSuffix;

    @FindBy(xpath = "//input[@id='txtFirstName']")
    public WebElement firstName;

    @FindBy(xpath = "//input[@id='txtMiddleName']")
    public WebElement middleName;

    @FindBy(xpath = "//input[@id='txtLastName']")
    public WebElement lastName;

    @FindBy(xpath = "//input[@id='txtCompany']")
    public WebElement company;

    @FindBy(xpath = "//select[@id='ddlTaskWorkGroupID']")
    public WebElement workgroup;

    @FindBy(xpath = "//input[@id='txtEmail']")
    public WebElement email;

    @FindBy(xpath = "//input[@id='txtBusinessPhone']")
    public WebElement businessPhone;

    @FindBy(xpath = "//input[@id='txtBusinessFax']")
    public WebElement businessFax;

    @FindBy(xpath = "//input[@id='txtHomePhone']")
    public WebElement homePhone;

    @FindBy(xpath = "//input[@id='txtMobile']")
    public WebElement mobile;

    @FindBy(xpath = "//input[contains(@class,'btn-primary') and @value='Create']")
    public WebElement btnSubmit;////input[@id='btnSubmit']

    @FindBy(xpath = "//input[@id='btnSubmit']")
    public WebElement btnUpdatePersonalCotact;////input[@id='btnSubmit']


    @FindBy(xpath = "//input[@id='btnSubmit']")
    public WebElement btnupdate;//

    @FindBy(xpath = "//input[@id='btnCancel']")
    public WebElement btnCancel;

    @FindBy(xpath = "//tbody//td[1]")
    public List<WebElement> columnActions;

    @FindBy(xpath = "//input[@aria-controls='MasterUserTable']")
    public WebElement searchMasterUserTable;

    @FindBy(xpath = "//div[contains(text(),'Showing 1 to 1 of 1 entries')]")
    public WebElement searchReportMasterUserTable;

    @FindBy(xpath = "//a[contains(@class,'buttons-excel')]")
    public WebElement btnExcel;

    @FindBy(xpath = "//span[@class='medatory'][contains(text(),'Please ')]")
    public WebElement textMandatoryField;

    @FindBy(xpath = "//th[contains(text(),'Name')]")
    public WebElement textName;

    @FindBy(xpath = "//th[contains(text(),'Email')]")
    public WebElement textEmail;

    @FindBy(xpath = "//th[contains(text(),'Company')]")
    public WebElement textCompany;

    @FindBy(xpath = "//th[contains(text(),'WorkGroup')]")
    public WebElement textWorkgroup;

    @FindBy(xpath = "//th[contains(text(),'Business Phone')]")
    public WebElement textBusinessPhone;

    @FindBy(xpath = "//th[contains(text(),'Home Phone')]")
    public WebElement textHomePhone;

    @FindBy(xpath = "//th[contains(text(),'Mobile')]")
    public WebElement textMobile;

    @FindBy(xpath = "//th[contains(text(),'Operations')]")
    public WebElement textOperations;

    @FindBy(xpath = "//a[@id='btnEditSave']")
    public WebElement editIcon;

    @FindBy(xpath = "//a[@id='btnDelCancel']")
    public WebElement deleteIcon;

    @FindBy(xpath = "//div[@id='addContact']")
    public WebElement addContactSection;

    @FindBy(xpath = "//h4[normalize-space()='Personal Contact list']")
    public WebElement headingPersonalContact;

    @FindBy(xpath = "//button[normalize-space()='Add Contact']")
    public WebElement btnAddPersonalContact;

    public AddContactPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}