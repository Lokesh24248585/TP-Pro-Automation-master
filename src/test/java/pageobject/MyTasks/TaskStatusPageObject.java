package pageobject.MyTasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class TaskStatusPageObject {

    @FindBy(xpath = "//a[contains(text(),'Total Outstanding Tasks')]")
    public WebElement lnkTotalOutstandingTasks;

    @FindBy(xpath = "//a[contains(text(),'Closed')]")
    public WebElement lnkClosed;

    @FindBy(xpath = "//a[contains(text(),'In Progress')]")
    public WebElement lnkInProgress;

    @FindBy(xpath = "//a[contains(text(),'On Hold'')]")
    public WebElement lnkOnHold;

    @FindBy(xpath = "//a[contains(text(),'Open')]")
    public WebElement lnkOpen;

    @FindBy(xpath = "//a[contains(text(),'Reopen')]")
    public WebElement lnkReopen;

    @FindBy(xpath = "//a[contains(text(),'Resolved')]")
    public WebElement lnkResolved;

    @FindBy(xpath = "//a[contains(text(),'Waiting on Client')]")
    public WebElement lnkWaitingOnClient;

    @FindBy(xpath = "//a[contains(text(),'Recently Replied')]")
    public WebElement lnkRecentlyReplied;

    public TaskStatusPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}