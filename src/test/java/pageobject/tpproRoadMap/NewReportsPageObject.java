package pageobject.tpproRoadMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class NewReportsPageObject {

    @FindBy(xpath = "//span[contains(text(),'Agent Availability Report')]")
    public WebElement agentAvailabilityReport;

    @FindBy(xpath = "//h3[contains(text(),'Agent Availability Report')]")
    public WebElement headingAgentAvailabilityReport;

    @FindBy(xpath = "//label[@for='Workgroup']//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//label[@for='Workgroup']//following-sibling::div//label[contains(text(),'Select all')]")
    public WebElement selectAllWorkgroups;

    @FindBy(xpath = "//label[@for='ddlUsers']//following-sibling::div//button")
    public WebElement selectUsers;

    @FindBy(xpath = "//label[@for='ddlUsers']//following-sibling::div//ul//label[contains(text(),'Select all')]")
    public WebElement selectAllUsers;

    @FindBy(xpath = "//label[contains(text(),'From')]//following-sibling::div//i")
    public WebElement selectFromCal;

    @FindBy(xpath = "//label[contains(text(),'To')]//following-sibling::div//i")
    public WebElement selectToCal;

    @FindBy(id = "datePickerFrom")
    public WebElement fromDate;

    @FindBy(id = "datePickerTo")
    public WebElement toDate;

    @FindBy(xpath = "//input[@id='btnShowReports']")
    public WebElement btnShowReport;

    @FindBy(xpath = "//th[contains(text(),'Name of Agent')]")
    public WebElement nameOfAgent;

    @FindBy(xpath = "//th[text()='Date']")
    public WebElement dateField;

    @FindBy(xpath = "//th[contains(text(),'Log in Date')]")
    public WebElement loginDate;

    @FindBy(xpath = "//th[contains(text(),'Log out Date')]")
    public WebElement logoutDate;

    @FindBy(xpath = "//th[contains(text(),'Total Productive Time (hh:mm:ss)')]")
    public WebElement productiveTime;

    @FindBy(xpath = "//input[@id='btnAgentAvailability']")
    public WebElement btnAgentAvailability;

    @FindBy(xpath = "//table[@id='tblAgentAvailability']//th[contains(text(),'User Name')]")
    public WebElement agentUsername;

    @FindBy(xpath = "//table[@id='tblAgentAvailability']//th[contains(text(),'Role')]")
    public WebElement agentRole;

    @FindBy(xpath = "//table[@id='tblAgentAvailability']//th[contains(text(),'Availability Status')]")
    public WebElement availabilityStatus;

    @FindBy(xpath = "//table[@id='tblAgentAvailability']//th[contains(text(),'Email')]")
    public WebElement agentEmail;

    @FindBy(xpath = "//table[@id='tblAgentAvailability']//th[contains(text(),'Assigned Tickets Count')]")
    public WebElement assignedTicketCount;

    @FindBy(xpath = "//a[@title='Export To Excel']")
    public WebElement exportReportExcel;

    @FindBy(xpath = "//a[@title='Export To PDF']")
    public WebElement exportReportPDF;

    @FindBy(xpath = "//b[contains(text(),'No Data To Display')]")
    public WebElement msgNoData;

    @FindBy(xpath = "//table[@id='TaskPicker']//tbody//tr[1]//td[2]")
    public WebElement taskStatus;

    @FindBy(xpath = "//table[@id='TaskPicker']//tbody//tr[1]//td[7]")
    public WebElement openStatustime;

    @FindBy(xpath = "//table[@id='TaskPicker']//tbody//tr[1]//td[8]")
    public WebElement inProgressStatustime;

    @FindBy(xpath = "//table[@id='TaskPicker']//tbody//tr[1]//td[9]")
    public WebElement reOpenStatustime;

    @FindBy(xpath = "//table[@id='TaskPicker']//tbody//tr[1]//td[10]")
    public WebElement resolvedStatustime;

    @FindBy(xpath = "//table[@id='TaskPicker']//tbody//tr[1]//td[11]")
    public WebElement waitingOnClientStatustime;

    @FindBy(xpath = "//table[@id='TaskPicker']//tbody//tr[1]//td[12]")
    public WebElement onHoldStatustime;

    @FindBy(xpath = "//span[contains(text(),'Shiftwise Ticket Volume')]")
    public WebElement shiftWiseTicketReport;

    @FindBy(xpath = "//span[contains(text(),'User Time Tracking Report')]")
    public WebElement userTimeTrackingReport;

    @FindBy(xpath = "//h3[contains(text(),'User Time Tracking Report')]")
    public WebElement headingUserTimeTrackingReport;

    @FindBy(xpath = "//input[@id='txtUsername']")
    public WebElement username;

    @FindBy(xpath = "//table[@id='tblUserRoleWiseTimeSpent']//th[contains(text(),'Workgroup')]")
    public WebElement timeTrackingWorkgroup;

    @FindBy(xpath = "//table[@id='tblUserRoleWiseTimeSpent']//tbody//td[2]")
    public WebElement timeTrackingTaskId;

    @FindBy(xpath = "//table[@id='tblUserRoleWiseTimeSpent']//tbody//td[7]")
    public WebElement timeTrackingTotalTime;

    @FindBy(xpath = "//table[@id='tblUserRoleWiseTimeSpent']//tbody//td[8]")
    public WebElement timeTrackingActionsPerformed;

    @FindBy(xpath = "//table[@id='tblUserRoleWiseTimeSpent']//tbody//td[1]")
    public List<WebElement> getWGs;

    @FindBy(xpath = "//table[@id='tblUserRoleWiseTimeSpent']//tbody//td[5]")
    public List<WebElement> getUsernames;

    @FindBy(xpath = "//table[@id='tblUserRoleWiseTimeSpent']//tbody//td[6]")
    public List<WebElement> getUserroles;

    public NewReportsPageObject(WebDriver driver) {
        initElements(driver);
    }

    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}