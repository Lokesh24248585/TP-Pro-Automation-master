package pageobject.Administration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AutoAllocationBasicPageObject {

    @FindBy(xpath = "(//*[contains(@id, 'MainMenu_270')])")
    public WebElement autoAllocationMenu;

    @FindBy(xpath = "(//*[contains(@onclick, 'AddAutoallocationRule()')])")
    public WebElement addAutoAllocationRule;

    @FindBy(xpath = "//input[@id='btnSubmit']")
    public WebElement submitButton;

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

    @FindBy(xpath = "(//*[contains(@class, 'radio')])[2]")
    public WebElement assigneeName;

    public AutoAllocationBasicPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}