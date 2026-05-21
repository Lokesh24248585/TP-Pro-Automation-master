package pageobject.Reports;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class ReportsPageObject {

    WebDriver driver;

    @FindBy(xpath = "//a[text() = 'Reports']")
    public WebElement reportHeaderLink;

    @FindBy(xpath = "//span[text() = 'Allocation Grid']")
    public WebElement leftMenu_AllocationGrid;

    @FindBy(xpath = "//h5[contains(text(),'Allocation Grid Report')]")
    public WebElement headerAllocationGrid;

    @FindBy(xpath = "//span[text() = 'Due Date']")
    public WebElement leftMenu_DueDate;

    @FindBy(xpath = "//span[text() = 'Case Distribution']")
    public WebElement leftMenu_CaseDistribution;

    @FindBy(xpath = "//span[text() = 'Total Cases']")
    public WebElement leftMenu_TotalCases;

    @FindBy(xpath = "//span[text() = 'Productivity']")
    public WebElement leftMenu_Productivity;

    @FindBy(xpath = "//span[text() = 'Data Extraction']")
    public WebElement leftMenu_DataExtraction;

    @FindBy(xpath = "//span[text() = 'Reconcillation']")
    public WebElement leftMenu_Reconcillation;

    @FindBy(xpath = "//span[text() = 'SLA Reporting']")
    public WebElement leftMenu_SLAReporting;

    @FindBy(xpath = "//span[text() = 'Login Audit Trail']")
    public WebElement leftMenu_LoginAuditTrail;

    @FindBy(xpath = "//span[text() = 'FollowUp Reminder Report']")
    public WebElement leftMenu_FollowUpReminderReport;

    @FindBy(xpath = "//span[text() = 'Ageing Report']")
    public WebElement leftMenu_AgeingReport;

    @FindBy(xpath = "//a[@name ='/SLAReport/SLA/']")
    public WebElement leftSubMenu_SLAReport;

    @FindBy(xpath = "//a[@name ='/TimeSpentReport/TimeSpentReport']")
    public WebElement leftSubMenu_TimeSpentReport;

    @FindBy(xpath = "//a[@name ='/SLAReport/SLASummary/']")
    public WebElement leftSubMenu_SLASummary;

    @FindBy(xpath = "//a[@name ='/LoginAuditTrail/LastLoginReport/']")
    public WebElement leftSubMenu_LastLoginReport;

    @FindBy(xpath = "//a[@name ='/LoginAuditTrail/MaxUserCount/']")
    public WebElement leftSubMenu_MaxUserCount;

    @FindBy(xpath = "//a[@name ='/LoginAuditTrail/LoginAnalysis/']")
    public WebElement leftSubMenu_LoginAnalysis;

    // AllocationGrid
    @FindBy(xpath = "//select[@id='ddlTaskWorkGroupID']/following-sibling::div//button")
    public WebElement workGroupDropDown;

    @FindBy(xpath = "//label[text() = ' Automation']")
    public WebElement workGroupDropDownValueAutomation;

    @FindBy(xpath = "//label[text() = ' EU GDPR']")
    public WebElement workGroupDropDownValueEUGDPR;

    @FindBy(xpath = "//label[text() = ' AI Email Extraction']")
    public WebElement workGroupDropDownValueAIEmail;

    @FindBy(xpath = "//select[contains(@id,'TaskType')]/following-sibling::div//button")
    public WebElement taskTypeDropDown;

    @FindBy(xpath = "//span[@class=\"multiselect-native-select\"]//button[contains(@class ,'disabled')]")
    public WebElement taskTypeDropDownDisabled;

    @FindBy(xpath = "//label[text() ='Task Type']/../div//label[text() = '  Select all']")
    public WebElement taskTypeDropDownValueSelectAll;

    @FindBy(xpath = "//label[text() = ' Bug Reporting']")
    public WebElement taskTypeDropDownValueBugReporting;

    @FindBy(xpath = "//label[text() = ' SampleTest']")
    public WebElement taskTypeDropDownValueSampleTest;

    @FindBy(xpath = "//label[contains(text(),'Status')]/following-sibling::div//button")
    public WebElement statusDropDown;

    @FindBy(xpath = "//label[text() ='Status ']/../div//label[text() = '  Select all']")
    public WebElement statusDropDownValueSelectAll;

    @FindBy(xpath = "//label[text() = ' In Progress']")
    public WebElement statusDropDownValueInProgress;

    @FindBy(xpath = "//label[text() = ' On Hold']")
    public WebElement statusDropDownValueOnHold;

    @FindBy(xpath = "//label[text() = ' Open']")
    public WebElement statusDropDownValueOpen;

    @FindBy(xpath = "//label[text() = ' Reopen']")
    public WebElement statusDropDownValueReopen;

    @FindBy(xpath = "//label[text() = ' Resolved']")
    public WebElement statusDropDownValueResolved;

    @FindBy(xpath = "//label[text() = ' Waiting on Client']")
    public WebElement statusDropDownValueWaitingonClient;

    @FindBy(xpath = "//input[@id='txtFromDate']")
    public WebElement fromDate;

    @FindBy(xpath= "//input[@id='txtToDate']")
    public WebElement toDate;

    @FindBy(xpath = "//span[text()= 'Please select From Date']")
    public WebElement fromDateValidationMessage;

    @FindBy(xpath = "//span[text()= ' Please select Workgroup. ']")
    public WebElement workGroupValidationMessage;

    @FindBy(xpath = "//span[text()= 'Please select Task Type']")
    public WebElement taskTypeValidationMessage;

    @FindBy(xpath = "//span[text()= ' Please select Status. ']")
    public WebElement statusValidationMessage;

    @FindBy(xpath = "//span[text()= ' Please select To Date. ']")
    public WebElement toDateValidationMessage;

    @FindBy(xpath = "//span[text()= 'To date must be greater than From date.']")
    public WebElement dateRangeValidationMessage;

    @FindBy(id = "tbleAllocationReport")
    public WebElement reportTable;

    @FindBy(xpath = "//input[@type=\"search\"]")
    public WebElement reportTableSearch;

    @FindBy(xpath = "//button[@title='Export To Excel']")
    public WebElement exportReportExcel;

    @FindBy(xpath = "//button[@title='Export To PDF']")
    public WebElement exportReportPDF;

    @FindBy(xpath = "//a[@title=\"Print\"]")
    public WebElement printReport;

    @FindBy(xpath = "//li[@data-original-title='Chart View']/a")
    public WebElement selectChartView;

    @FindBy(xpath = "//input[@id='btnShowReports' and @value='Show Report']")
    public WebElement showReportButton;

    // Due Date
    @FindBy(xpath = "//h3[contains(text(),'Due Date Report')]")
    public WebElement headingdueDateReport;

    @FindBy(xpath = "(//span[@class='multiselect-selected-text'])[4]")
    public WebElement yearDropDown;

    @FindBy(xpath = "(//span[@class='multiselect-selected-text'])[5]")
    public WebElement monthDropDown;

    @FindBy(xpath = "//div[@class=\"media-left pad \"]/a")
    public List<WebElement> filtersFindTaskScreen;

    // chartview
    @FindBy(xpath = "//li[@data-bs-original-title=\"Chart View\"]")
    public WebElement chartviewButton;

    @FindBy(xpath = "//li[@data-bs-original-title=\"Grid View\"]")
    public WebElement gridviewButton;

    @FindBy(xpath = "//a[contains(text(),'Chart view')]")
    public WebElement chartviewHeader;

    @FindBy(xpath = "//li[@data-bs-original-title='Grid View']")
    public WebElement gridviewHeader;

    @FindBy(xpath = "//*[text() ='No data to display']")
    public WebElement noDataMsg;

    @FindBy(xpath = "//div[@id=\"TaskPicker_info\"]")
    public WebElement totaltaskcountOnTaskScreen;

    public void clickOnAssigneeNameInReportTable(String assignee) {

        WebElement we = driver.findElement(By.xpath("//table[@id = 'tbleAllocationReport']//tbody//td[2]/a[contains(text(), '" + assignee + "')]"));
        Assert.assertTrue(we.isDisplayed(), "Assignee name is not displaying");
        we.click();
    }

    public List<String> getReportTableValue(String columnname) {

        List<WebElement> rows = driver.findElements(By.xpath("//table[@id = 'tbleAllocationReport']//tbody/tr"));
        List<WebElement> columns = driver.findElements(By.xpath("//tbody/tr/td"));
        List<String> tableData = new ArrayList<String>();
        int size = rows.size();

        switch (columnname) {
            case "Username":
                tableData = iterativeValueMethod(size, 2);
                break;
            case "Critical":
                iterativeValueMethod(size, 3);
                break;
            case "Urgent":
                iterativeValueMethod(size, 4);
                break;
            case "Medium":
                iterativeValueMethod(size, 5);
                break;
            case "Low":
                iterativeValueMethod(size, 6);
                break;
            case "test":
                iterativeValueMethod(size, 7);
                break;
            case "Total":
                iterativeValueMethod(size, 8);
                break;
        }
        return tableData;
    }

    public List<String> iterativeValueMethod(int rowsize, int column) {
        List<String> columnvalue = new ArrayList<String>();
        for (int i = 1; i <= rowsize; i++) {
            WebElement we = driver.findElement(By.xpath("//table[@id = 'tbleAllocationReport']//tbody/tr[" + i + "]/td[" + column + "]/a"));
            columnvalue.add(we.getText());
        }
        return columnvalue;
    }

    public void verifyCountOfTasksInChartViewScreen(String assignee, String countofTasks) {
        List<WebElement> tasks = driver.findElements(By.xpath("//*[contains(@aria-label, '" + assignee + "')]"));
        int taskcount = 0;
        for (WebElement we : tasks) {
            String str = we.getAttribute("aria-label");
            str = str.replaceAll("[^0-9]", "");
            taskcount = taskcount + Integer.parseInt(str);
            System.out.println(taskcount);
        }
        Assert.assertEquals(String.valueOf(taskcount), countofTasks);
    }

    public String getTaskCountOfAssignee(String assignee) {
        WebElement we = driver.findElement(By.xpath("//td/a[contains(text(), 'Un-Assigned')]/ancestor::td/../td[8]/a"));
        we.getText();
        return we.getText();
    }

    public String getReportColumnValueByAssignee(String columnname, String assigneeName) {
        String cellvalue = null;
        WebElement we;

        switch (columnname) {
            case "Username":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[2]/a"));
                cellvalue = we.getText();
                break;
            case "Critical":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[3]/a"));
                cellvalue = we.getText();
                break;
            case "Urgent":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[4]/a"));
                cellvalue = we.getText();
                break;
            case "Medium":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[5]/a"));
                cellvalue = we.getText();
                break;
            case "Low":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[6]/a"));
                cellvalue = we.getText();
                break;
            case "test":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[7]/a"));
                cellvalue = we.getText();
                break;
            case "Total":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[8]/a"));
                cellvalue = we.getText();
                break;
        }
        return cellvalue;
    }

    public String clickReportOnPriorityColumnValueByAssignee(String columnname, String assigneeName) {
        String cellvalue = null;
        WebElement we;

        switch (columnname) {
            case "Username":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[2]/a"));
                cellvalue = we.getText();
                we.click();
                break;
            case "Critical":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[3]/a"));
                cellvalue = we.getText();
                we.click();
                break;
            case "Urgent":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[4]/a"));
                cellvalue = we.getText();
                we.click();
                break;
            case "Medium":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[5]/a"));
                cellvalue = we.getText();
                we.click();
                break;
            case "Low":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[6]/a"));
                cellvalue = we.getText();
                we.click();
                break;
            case "test":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[7]/a"));
                cellvalue = we.getText();
                we.click();
                break;
            case "Total":
                we = driver.findElement(By.xpath("//td/a[contains(text(), '" + assigneeName + "')]/ancestor::td/../td[8]/a"));
                cellvalue = we.getText();
                System.out.println(cellvalue + "value hello");
                we.click();
                break;
        }
        return cellvalue;
    }

    public ReportsPageObject(WebDriver driver) {
        initElements(driver);
        this.driver = driver;
    }

    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}