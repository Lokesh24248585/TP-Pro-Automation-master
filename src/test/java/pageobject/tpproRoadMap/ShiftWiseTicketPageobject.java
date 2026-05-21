package pageobject.tpproRoadMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ShiftWiseTicketPageobject {

    @FindBy(xpath = "//h3[contains(text(),'Shiftwise Ticket Volume Report')]")
    public WebElement headingShiftWiseReport;

    @FindBy(xpath = "//label[@for='Channel']//following-sibling::div//button")
    public WebElement selectChannel;

    @FindBy(xpath = "//label[@for='Channel']//following-sibling::div//label[contains(text(),'Select all')]")
    public WebElement selectAllChannels;

    @FindBy(xpath = "//label[@for='Workgroup']//following-sibling::div//button/span")
    public WebElement selectWorkgroupDropdown;

    @FindBy(xpath = "//label[@for='Shift']//following-sibling::div//button/span")
    public WebElement selectShiftDropdown;

    @FindBy(xpath = "//label[@for='Channel']//following-sibling::div//button/span")
    public WebElement selectChannelDropdown;

    @FindBy(xpath = "//label[@for='Shift']//following-sibling::div//button")
    public WebElement selectShift;

    @FindBy(xpath = "//th[contains(text(),'Task ID')]")
    public WebElement headingtaskID;

    @FindBy(xpath = "//th[contains(text(),'Creation Date/Time')]")
    public WebElement headingCreationDate;

    @FindBy(xpath = "//th[contains(text(),'Channel')]")
    public WebElement headingChannel;

    @FindBy(xpath = "//th[contains(text(),'Shift Timings')]")
    public WebElement headingShiftTimings;

    @FindBy(xpath = "//th[text()='Shift']")
    public WebElement headingShift;

    @FindBy(xpath = "//th[contains(text(),'Assignee')]")
    public WebElement headingAssignee;

    @FindBy(xpath = "//th[contains(text(),'Status')]")
    public WebElement headingStatus;

    @FindBy(xpath = "//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr")
    public List<WebElement> rows;

    @FindBy(xpath = "//input[@aria-controls='ShiftwiseTicketVolumeTable']")
    public WebElement txtSearch;

    @FindBy(xpath = "//div[contains(text(),'Showing 1 to 1 of 1 entries')]")
    public WebElement searchResult;

    @FindBy(xpath = "//select[@name='ShiftwiseTicketVolumeTable_length']")
    public WebElement searchResultdropdown;

    public ShiftWiseTicketPageobject(WebDriver driver) {
        initElements(driver);
    }

    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}