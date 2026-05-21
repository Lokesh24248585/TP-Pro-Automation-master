package pageobject.Administration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageApprovalMatrixPageObjects {

    @FindBy(xpath = "//a[contains(text(),'Administration')]")
    public WebElement lnkAdministration;

    @FindBy(xpath = "//span[contains(text(),'Manage Approval Matrix')]")
    public WebElement lnkManageApprovalMatrix;

    @FindBy(xpath = "//h3[@id='lblScreenHeader'][contains(text(),'Manage Approval Matrix')]")
    public WebElement headingManageApprovalMatrix;

    @FindBy(xpath = "//a[contains(@onclick,'AddAutoApproval')]")
    public WebElement addAutoApproval;

    @FindBy(xpath = "(//label[text()='Search:']//input[@type='search'])[1]")
    public WebElement search;

    @FindBy(xpath = "//div[contains(text(),'Showing 1 to')]")
    public WebElement searchResult;

    @FindBy(xpath = "//select[@id='ddlTaskWorkGroupID']")
    public WebElement workgroup;

    @FindBy(xpath = "//input[@id='txtApprovalEmail1Level1']")
    public WebElement approvalEmail1Level1;

    @FindBy(xpath = "//input[@id='chkIsMandatoryApproval1Level1']")
    public WebElement approvalCheckBox1Level1;

    @FindBy(xpath = "//input[@id='txtApprovalEmail2Level1']")
    public WebElement approvalEmail2Level1;

    @FindBy(xpath = "//input[@id='chkIsMandatoryApproval2Level1']")
    public WebElement approvalCheckBox2Level1;

    @FindBy(xpath = "//input[@id='txtApprovalEmail3Level1']")
    public WebElement approvalEmail3Level1;

    @FindBy(xpath = "//input[@id='chkIsMandatoryApproval3Level1']")
    public WebElement approvalCheckBox3Level1;

    @FindBy(xpath = "//input[@id='chkLevel2']")
    public WebElement showLevel2;

    @FindBy(xpath = "//input[@id='txtApprovalEmail1Level2']")
    public WebElement approvalEmail1Level2;

    @FindBy(xpath = "//input[@id='chkIsMandatoryApproval1Level2']")
    public WebElement approvalCheckBox1Level2;

    @FindBy(xpath = "//input[@id='txtApprovalEmail2Level2']")
    public WebElement approvalEmail2Level2;

    @FindBy(xpath = "//input[@id='chkIsMandatoryApproval2Level2']")
    public WebElement approvalCheckBox2Level2;

    @FindBy(xpath = "//input[@id='txtApprovalEmail3Level2']")
    public WebElement approvalEmail3Level2;

    @FindBy(xpath = "//input[@id='chkIsMandatoryApproval3Level2']")
    public WebElement approvalCheckBox3Level2;

    @FindBy(xpath = "//input[@id='chkLevel3']")
    public WebElement showLevel3;

    @FindBy(xpath = "//input[@id='txtApprovalEmail1Level3']")
    public WebElement approvalEmail1Level3;

    @FindBy(xpath = "//input[@id='chkIsMandatoryApproval1Level3']")
    public WebElement approvalCheckBox1Level3;

    @FindBy(xpath = "//input[@id='txtApprovalEmail2Level3']")
    public WebElement approvalEmail2Level3;

    @FindBy(xpath = "//input[@id='chkIsMandatoryApproval2Level3']")
    public WebElement approvalCheckBox2Level3;

    @FindBy(xpath = "//input[@id='txtApprovalEmail3Level3']")
    public WebElement approvalEmail3Level3;

    @FindBy(xpath = "//input[@id='chkIsMandatoryApproval3Level3']")
    public WebElement approvalCheckBox3Level3;

    @FindBy(xpath = "//button[@id='btnSaveApprovalMatrix']")
    public WebElement btnCreate;

    @FindBy(xpath = "//button[@id='btnCancel']")
    public WebElement btnCancel;

    @FindBy(xpath = "//button[@id='btnUpdateApprovalMatrix']")
    public WebElement btnUpdate;

    @FindBy(xpath = "//tr[1]//a[@id='btnEditSave']")
    public WebElement btnEdit;

    @FindBy(xpath = "//tr[1]//a[@id='btnDelCancel']")
    public WebElement btnDelete;

    @FindBy(xpath = "//h3[@id='lblScreenHeader'][contains(text(),'Edit Workgroup')]")
    public WebElement headingEditWorkgroup;

    @FindBy(xpath = "//th[contains(text(),'Workgroup Name')]")
    public WebElement wgname;

    @FindBy(xpath = "//th[contains(text(),'Level1 Approver Email 1')]")
    public WebElement headingApprovalEmail1Level1;

    @FindBy(xpath = "//th[contains(text(),'Level1 Approver Email 2')]")
    public WebElement headingApprovalEmail2Level1;

    @FindBy(xpath = "//th[contains(text(),'Level1 Approver Email 2')]")
    public WebElement headingApprovalEmail3Level1;

    @FindBy(xpath = "//th[contains(text(),'Level2 Approver Email 1')]")
    public WebElement headingApprovalEmail1Level2;

    @FindBy(xpath = "//th[contains(text(),'Level2 Approver Email 2')]")
    public WebElement headingApprovalEmail2Level2;

    @FindBy(xpath = "//th[contains(text(),'Level2 Approver Email 3')]")
    public WebElement headingApprovalEmail3Level2;

    @FindBy(xpath = "//th[contains(text(),'Level3 Approver Email 1')]")
    public WebElement headingApprovalEmail1Level3;

    @FindBy(xpath = "//th[contains(text(),'Level3 Approver Email 2')]")
    public WebElement headingApprovalEmail2Level3;

    @FindBy(xpath = "//th[contains(text(),'Level3 Approver Email 3')]")
    public WebElement headingApprovalEmail3Level3;

    @FindBy(xpath = "//th[contains(text(),'Mandatory Level 1 Approver 1')]")
    public WebElement headingMandatoryApprover1Level1;

    @FindBy(xpath = "//th[contains(text(),'Mandatory Level 1 Approver 2')]")
    public WebElement headingMandatoryApprover2Level1;

    @FindBy(xpath = "//th[contains(text(),'Mandatory Level 1 Approver 3')]")
    public WebElement headingMandatoryApprover3Level1;

    @FindBy(xpath = "//th[contains(text(),'Mandatory Level 2 Approver 1')]")
    public WebElement headingMandatoryApprover1Level2;

    @FindBy(xpath = "//th[contains(text(),'Mandatory Level 2 Approver 2')]")
    public WebElement headingMandatoryApprover2Level2;

    @FindBy(xpath = "//th[contains(text(),'Mandatory Level 2 Approver 3')]")
    public WebElement headingMandatoryApprover3Level2;

    @FindBy(xpath = "//th[contains(text(),'Mandatory Level 3 Approver 1')]")
    public WebElement headingMandatoryApprover1Level3;

    @FindBy(xpath = "//th[contains(text(),'Mandatory Level 3 Approver 2')]")
    public WebElement headingMandatoryApprover2Level3;

    @FindBy(xpath = "//th[contains(text(),'Mandatory Level 3 Approver 3')]")
    public WebElement headingMandatoryApprover3Level3;

    @FindBy(xpath = "//th[contains(text(),'Actions')]")
    public WebElement actions;

    @FindBy(xpath = "//table[@id='ManageApprovalMatrixDataTable']//tbody//tr[1]/td[3]")
    public WebElement getApprover2Level1;

    @FindBy(xpath = "//table[@id='ManageApprovalMatrixDataTable']//tbody//tr[1]/td[4]")
    public WebElement getApprover3Level1;

    public ManageApprovalMatrixPageObjects(WebDriver driver) {
        //PageFactory.initElements( driver, this);
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}