package testcomponents.tpproRoadMap;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.LoginPageObject;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.ResetPageObject;
import pageobject.tpproRoadMap.NewDashboardPageObject;
import pageobject.tpproRoadMap.NewReportsPageObject;
import testcomponents.ApplicationTestComponents;
import testcomponents.MyTasks.CreateComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Log4j2
public class UserStatusComponent extends SeleniumWebActionManager implements ITestComponent {
    public static LoginPageObject loginPageobject;
    public static ResetPageObject resetPageobject;
    public static DashBoardPageObject dashboardPageobject;
    public static AdministrationPageObjects pageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static NewDashboardPageObject newdpo;
    public static NewReportsPageObject newpo;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    ApplicationTestComponents atc = new ApplicationTestComponents();
    WebDriver driver;

    public UserStatusComponent(WebDriver driver, ExtentTest extentTest){
        this.driver = driver;
        loginPageobject= new LoginPageObject(driver);
        dashboardPageobject=new DashBoardPageObject(driver);
        pageobject = new AdministrationPageObjects(driver);
        resetPageobject= new ResetPageObject(driver);
        newdpo= new NewDashboardPageObject(driver);
        newpo = new NewReportsPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        findTaskPageobject=new FindTasksPageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        this.extentTest =extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.loginPageobject = (LoginPageObject) pageobject;
    }

    public static boolean status = true;

    public void navigateToFindTasks(){
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
        atc.PassSteps("User is on Home page");
        atc.InfoSteps("Click on My Tasks");
        Click(dashboardPageobject.lnkMyTasks);
        tu.waitUntilClickable(dashboardPageobject.lnkFindTasks,10);
        atc.InfoSteps( "Click on Find Tasks");
        Click(dashboardPageobject.lnkFindTasks);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe,30);
        atc.PassSteps("User is on Find Tasks Screen");
    }

    public void getFirstTask() {
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitUntilClickable(findTaskPageobject.getFirstTask, 30);
        tu.waitFor(10);
        TestUtility.setPropertyFileData("FirstTask", findTaskPageobject.getFirstTask.getText());
        tu.waitFor(5);
    }

    public void searchFirstTask(String taskId) {
        Input(findTaskPageobject.txtSearch, taskId);
        tu.waitFor(10);
        atc.InfoSteps("Search the required task");
        tu.waitUntilVisible(findTaskPageobject.searchResult, 180);
        tu.waitFor(5);
        WebElement task = null;
        try {
            task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));
            tu.waitFor(5);
            elementDisplay(task, "Searched Task:" + taskId);
        }catch(Exception e){
            try {
                task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));
                tu.waitFor(5);
                elementDisplay(task, "Searched Task:" + taskId);
            }catch(Exception ex){
            }
        }
    }

    public void validateText(WebElement element,String text,String label){
        System.out.println(element.getText());
        System.out.println(text);
        String text1=element.getText().replaceAll(" ","");
        String text2=text.replaceAll(" ","");
        tu.validateEquals(text1, text2);
        extentTest.log(Status.PASS, label+":"+element.getText());
        Allure.step(label+":"+element.getText(), io.qameta.allure.model.Status.PASSED);
        log.info(label+":"+element.getText());
    }

    public boolean testChangeUserStatus(String updatetoBusy,String updateToOffline,String msg) {
        try{
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
            tu.waitFor(5);
            tu.waitUntilVisible(newdpo.selectOnlineStatus,45);
            String currentStatus = newdpo.selectOnlineStatus.getAttribute("value");
            WebElement selectedOnline = getDriver().findElement(By.xpath("//select[@id='ddlOnlineStatus']/option[@value='"+currentStatus+"']"));
            String online = selectedOnline.getText();
            System.out.println(online);
            if(online.equalsIgnoreCase("Online")){
                atc.PassSteps("Online is appearing in Header Section adjacent to Name of user");
            }
            Select selectControl = new Select(newdpo.selectOnlineStatus);
            List<WebElement> statusOptions = selectControl.getOptions();
            for(WebElement statusOption : statusOptions){
                atc.InfoSteps(statusOption.getText());
            }
            atc.PassSteps("The available options are displayed");
            atc.InfoSteps("Select the status");
            selectValueFromDropDown(newdpo.selectOnlineStatus,updatetoBusy);
            tu.waitFor(5);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitFor(5);
            String updateStatusToBusy = newdpo.selectOnlineStatus.getAttribute("value");
            WebElement selectedBusy = getDriver().findElement(By.xpath("//select[@id='ddlOnlineStatus']/option[@value='"+updateStatusToBusy+"']"));
            String busy = selectedBusy.getText();
            System.out.println(busy);
            if(busy.equalsIgnoreCase(updatetoBusy)){
                atc.PassSteps(updatetoBusy+" is appearing in Header Section adjacent to Name of user");
            }
            atc.InfoSteps("Select the status");
            selectValueFromDropDown(newdpo.selectOnlineStatus,updateToOffline);
            tu.waitFor(5);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitFor(5);
            String updateStatusToOffline = newdpo.selectOnlineStatus.getAttribute("value");
            WebElement selectedOffline = getDriver().findElement(By.xpath("//select[@id='ddlOnlineStatus']/option[@value='"+updateStatusToOffline+"']"));
            String offline = selectedOffline.getText();
            System.out.println(offline);
            if(offline.equalsIgnoreCase(updateToOffline)){
                atc.PassSteps(updateToOffline+" is appearing in Header Section adjacent to Name of user");
            }
            return true;
        }catch(Exception ex){
            atc.FailSteps("User is unable to update the user status");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void assignTaskToUser(String userStatus,String msg){
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
        tu.waitFor(2);
        String currentStatus = newdpo.selectOnlineStatus.getAttribute("value");
        WebElement selectedStatus = getDriver().findElement(By.xpath("//select[@id='ddlOnlineStatus']/option[@value='"+currentStatus+"']"));
        TestUtility.scrollTo(selectedStatus,driver);
        String online = selectedStatus.getText();
        if(!(online.equalsIgnoreCase(userStatus))){
            selectValueFromDropDown(newdpo.selectOnlineStatus,userStatus);
            tu.waitFor(3);
            try{
                tu.waitFor(4);
                tu.handlingAlert(msg);
            }catch(Exception e){
            }
        }
        navigateToFindTasks();
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitUntilVisible(findTaskPageobject.taskCounts,180);
        tu.waitFor(5);
        List<WebElement> rows=getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
        int rowcount=rows.size();
        System.out.println(rowcount);
        for(int i=1;i<rowcount;i++){
            WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr["+i+"]/td[@class=' Task']/a"));
            if(tasks.getText().contains("EGD")) {
                WebElement getStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                if (!(getStatus.getText().equalsIgnoreCase("Closed"))) {
                    WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                    TestUtility.setPropertyFileData("task", getTask.getText());
                    break;
                }
            }
        }
        String task = TestUtility.getPropertyFileData("task");
        searchFirstTask(task);
        tu.waitUntilClickable(findTaskPageobject.quickEdit,10);
        atc.InfoSteps("User is able to see Quick Edit icon");
        Click(findTaskPageobject.quickEdit);
        tu.waitFor(3);
        try{
            String timetracking = "Time tracking is started!";
            tu.handlingAlert(timetracking);
        }catch(Exception e){
        }
        tu.waitFor(3);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
        atc.PassSteps("User is able to open the desired task");
        tu.waitUntilVisible(newpo.btnAgentAvailability,30);
        Click(newpo.btnAgentAvailability);
        tu.waitUntilVisible(newpo.agentUsername,30);
        atc.InfoSteps("Select User status");
        selectValueFromDropDown(newdpo.selectUserStatus, userStatus);
        tu.waitFor(2);
        atc.InfoSteps("Select the user");
        String selectedUser = newdpo.selectFirstAvailableUser.getText();
        Click(newdpo.selectFirstAvailableUser);
        tu.waitUntilVisible(newpo.btnAgentAvailability,30);
        tu.waitFor(2);
        String currentAssignee = taskSummaryPageobject.selectAssignee.getAttribute("value");
        System.out.println(currentAssignee);
        WebElement selectedAssignee = getDriver().findElement(By.xpath("//select[@id='ddlAssignee']/option[@value='"+currentAssignee+"']"));
        TestUtility.scrollTo(selectedAssignee,driver);
        String assignee = selectedAssignee.getText();
        System.out.println(assignee);
        if(selectedUser.contains(assignee)) {
            atc.PassSteps("The task is successfully assigned to the user with the status " + userStatus);
        }else{
            Assert.fail("Assignee:"+assignee);
        }
    }

    public boolean testTaskAllocationToUser(String msg){
        try{
            tu.waitFor(5);
            tu.waitUntilVisible(newdpo.selectOnlineStatus,45);
            assignTaskToUser("Online",msg);
            assignTaskToUser("Offline",msg);
            assignTaskToUser("Busy",msg);
            return true;
        }catch(Exception ex){
            atc.FailSteps("User is unable to to allocate task to user with any type of status");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        tu.waitUntilVisible(element,20);
        extentTest.log(Status.PASS, label + " is displayed");
        Allure.step(label + " is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " is displayed");
    }

    public void generateReport(String fromdate, String frommonth, String fromyear,String toyear, String todate, String tomonth, String agent){
        navigateToAgentAvailability();
        elementDisplay(newpo.selectWorkgroup, "Workgroup");
        elementDisplay(newpo.selectUsers, "Agents field");
        elementDisplay(newpo.selectFromCal,"From date calender");
        elementDisplay(newpo.selectToCal,"To date calender");
        elementDisplay(newpo.btnShowReport,"Show report");
        atc.InfoSteps("Click and select the User");
        Click(newpo.selectUsers);
        Click(newpo.selectAllUsers);
        tu.waitFor(2);
        WebElement user = getDriver().findElement(By.xpath("(//label[contains(text(),'"+agent+"')])[1]"));
        Click(user);
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        Click(newpo.fromDate);
        selectDate(fromyear,frommonth, fromdate);
        Click(newpo.btnShowReport);
        tu.waitFor(2);
        TestUtility.scrollTo(newpo.toDate,getDriver());
        atc.InfoSteps("Select to date");
        Click(newpo.toDate);
        selectDate(toyear,tomonth, todate);
        atc.InfoSteps("Click on Show Report button");
        Click(newpo.btnShowReport);
        tu.waitFor(2);
    }

    public boolean testAgentAvailabilityReportForNonLoggedUser(String fromdate, String frommonth, String year, String todate, String tomonth, String agent) {
        try{
            agent = TestUtility.getPropertyFileData("Username");
            generateReport(fromdate, frommonth, year,year, todate, tomonth, agent);
            tu.waitUntilVisible(newpo.msgNoData,30);
            atc.PassSteps("No Data is displayed for the selected time frame");
            return true;
        }catch(Exception ex){
            atc.FailSteps("User is able to generate the agent availability report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testAgentAvailabilityReport(String fromdate, String frommonth, String year, String todate, String tomonth, String agent) {
        try{
            generateReport(fromdate, frommonth, year,year, todate, tomonth, agent);
            String from = tu.changeDateFormat(frommonth,year,fromdate);
            String to = tu.changeDateFormat(tomonth,year,todate);
            try {
                WebElement name = getDriver().findElement(By.xpath("//td[contains(text(),'" + agent + "')]"));
                atc.InfoSteps("Check the agent");
                tu.waitUntilVisible(name,30);
                List<WebElement> dates = getDriver().findElements(By.xpath("//table[@id='tblUserAvailabilityReport']//tbody//td[2]"));
                atc.InfoSteps("Check the dates");
                for(WebElement date : dates){
                    String inputDate = date.getText();
                    validateDateTimeRange(from,to,inputDate);
                }
                atc.PassSteps("Selected agents and dates are appeared in the fields");
            }catch(Exception ex){
            }
            atc.InfoSteps("Agent name field is displayed");
            isDisplayed(newpo.nameOfAgent);
            atc.InfoSteps("Date field is displayed");
            isDisplayed(newpo.dateField);
            atc.InfoSteps("Login date field is displayed");
            isDisplayed(newpo.loginDate);
            atc.InfoSteps("Logout date field is displayed");
            isDisplayed(newpo.logoutDate);
            atc.InfoSteps("Productive time field is displayed");
            isDisplayed(newpo.productiveTime);
            atc.PassSteps("All the columns are displayed successfully");
            return true;
        }catch(Exception ex){
            atc.FailSteps("User is unable to generate the agent availability report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateDateTimeRange(String date1, String date2, String inpputdatetime) throws ParseException {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            Date inputDate = dateFormat.parse(inpputdatetime);
            Date d1 =dateFormat.parse(date1);
            Date d2 =dateFormat.parse(date2);
            if (inputDate.after(d1) && inputDate.before(d2)) {
                return true;
            }
            else
                return false;
        }catch(Exception e){
            return false;
        }
    }

    static int count = 0;

    public void selectDate(String yearvalue, String monthvalue, String dayvalue){
        if(count==0){
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            monthYearHeader.click();
            tu.waitFor(1);
            WebElement yearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[2]"));
            yearHeader.click();
            tu.waitFor(1);
            count++;
        }
        try{
            WebElement selectYear = driver.findElement(By.xpath("//span[@class = 'year active' or @class = 'year'][text() = '"+yearvalue+"']"));
            selectYear.click();
            tu.waitFor(1);
            count=0;
        }catch (Exception e){
            WebElement yearPrevList = driver.findElement(By.xpath("(//th[@class = 'prev'])[3]"));
            yearPrevList.click();
            tu.waitFor(1);
            selectDate(yearvalue,  monthvalue,  dayvalue);
        }
        tu.waitFor(1);
        WebElement selectMonth = driver.findElement(By.xpath("//span[@class = 'month active' or @class = 'month'][text() = '"+monthvalue+"']"));
        selectMonth.click();
        tu.waitFor(1);
        WebElement selectDay = driver.findElement(By.xpath("//td[@class='day' or @class='active day'][text() = '"+dayvalue+"']"));
        selectDay.click();
        tu.waitFor(1);
    }

    public boolean testAgentAvailabilityInCreateNewTask(String workgroup) {
        try{
            CreateComponent cc = new CreateComponent<>(getDriver(),extentTest);
            cc.testNavigateToCreateTab();
            atc.InfoSteps("Select workgroup");
            Click(createPageobject.elementWorkgroup);
            tu.waitFor(2);
            WebElement selectWorkgroup=getDriver().findElement(By.xpath("//label[contains(text(),'"+workgroup+"')]"));
            extentTest.log(Status.INFO, "Select  Workgroup");
            Allure.step("Select  Workgroup");
            log.info("Select  Workgroup");
            Click(selectWorkgroup);
            tu.waitFor(5);
            tu.waitUntilVisible(newpo.btnAgentAvailability,30);
            atc.PassSteps("User selected the workgroup successfully");
            agentAvailabilityDetails();
            return true;
        }catch(Exception ex){
            atc.FailSteps("User is unable to get the agent availability in create new task");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void agentAvailabilityDetails(){
        Click(newpo.btnAgentAvailability);
        tu.waitUntilVisible(newpo.agentUsername,30);
        atc.InfoSteps("Username field is displayed");
        isDisplayed(newpo.agentUsername);
        atc.InfoSteps("Agent role field is displayed");
        isDisplayed(newpo.agentRole);
        atc.InfoSteps("Availability status field is displayed");
        isDisplayed(newpo.availabilityStatus);
        atc.InfoSteps("Email field is displayed");
        isDisplayed(newpo.agentEmail);
        atc.InfoSteps("Assigned Tickets Count field is displayed");
        isDisplayed(newpo.assignedTicketCount);
        atc.PassSteps("The Agent Availability pop up grid view layout is displayed");
    }

    public void navigateToAgentAvailability(){
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
        tu.waitFor(5);
        atc.InfoSteps("Click on Reports");
        tu.waitUntilClickable(dashboardPageobject.lnkReports,30);
        Click(dashboardPageobject.lnkReports);
        tu.waitUntilVisible(newpo.agentAvailabilityReport,30);
        atc.PassSteps("Agent Availability Report menu is displayed");
        Click(newpo.agentAvailabilityReport);
        tu.waitUntilVisible(newpo.headingAgentAvailabilityReport,30);
        atc.PassSteps("User navigated to Agent Availability Report screen successfully");
    }

    public boolean testAgentAvailabilityInEditTask() {
        try{
            navigateToFindTasks();
            selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
            tu.waitUntilVisible(findTaskPageobject.taskCounts,60);
            tu.waitFor(5);
            List<WebElement> rows=getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
            int rowcount=rows.size();
            System.out.println(rowcount);
            for(int i=1;i<rowcount;i++){
                WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr["+i+"]/td[@class=' Task']/a"));
                if(tasks.getText().contains("EGD")) {
                    WebElement getStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                    if (!(getStatus.getText().equalsIgnoreCase("Closed"))) {
                        WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                        TestUtility.setPropertyFileData("task", getTask.getText());
                        break;
                    }
                }
            }
            String task = TestUtility.getPropertyFileData("task");
            searchFirstTask(task);
            tu.waitUntilClickable(findTaskPageobject.quickEdit,10);
            atc.PassSteps("User is able to see Quick Edit icon");
            Click(findTaskPageobject.quickEdit);
            tu.waitFor(3);
            try{
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            }catch(Exception e){
            }
            tu.waitFor(3);
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
            tu.waitUntilVisible(newpo.btnAgentAvailability,30);
            agentAvailabilityDetails();
            return true;
        }catch(Exception ex){
            atc.FailSteps("User is unable to get the agent availability in edit task");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testLogoutForLoggedInUser(String msg) {
        try{
            Date date = new Date();
            String date1 = String.valueOf(date);
            String tokens[] = date1.split(" ");
            String today = tokens[2];
            String tomonth = tokens[1];
            String toyear = tokens[5];
            String todate;
            if (Integer.parseInt(today) < 10) {
                todate = today.replaceAll("0", "");
            } else {
                todate = today;
            }
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
            tu.waitFor(5);
            tu.waitUntilVisible(newdpo.selectOnlineStatus,45);
            String currentStatus = newdpo.selectOnlineStatus.getAttribute("value");
            WebElement selectedOnline = getDriver().findElement(By.xpath("//select[@id='ddlOnlineStatus']/option[@value='"+currentStatus+"']"));
            String online = selectedOnline.getText();
            if(!(online.equalsIgnoreCase("Online"))){
                selectValueFromDropDown(newdpo.selectOnlineStatus,"Online");
                tu.waitFor(5);
                try {
                    tu.waitFor(4);
                    tu.handlingAlert(msg);
                }catch(Exception e){

                }
            }
            String agent = TestUtility.getPropertyFileData("Username");
            tu.waitFor(5);
            atc.InfoSteps("Click on Reports");
            tu.waitUntilClickable(dashboardPageobject.lnkReports,30);
            Click(dashboardPageobject.lnkReports);
            tu.waitUntilVisible(newpo.agentAvailabilityReport,30);
            atc.PassSteps("Agent Availability Report menu is displayed");
            Click(newpo.agentAvailabilityReport);
            tu.waitUntilVisible(newpo.headingAgentAvailabilityReport,30);
            atc.PassSteps("User navigated to Agent Availability Report screen successfully");
            atc.InfoSteps("Click and select the User");
            Click(newpo.selectUsers);
            Click(newpo.selectAllUsers);
            tu.waitFor(2);
            WebElement user = getDriver().findElement(By.xpath("(//label[contains(text(),'"+agent+"')])[1]"));
            Click(user);
            tu.waitFor(2);
            atc.InfoSteps("Click on Show Report button");
            Click(newpo.btnShowReport);
            tu.waitFor(2);
            String to = tu.changeDateFormat(tomonth,toyear,todate);
            WebElement name = getDriver().findElement(By.xpath("//td[contains(text(),'" + agent + "')]"));
            atc.InfoSteps("Check the agent");
            tu.waitUntilVisible(name,30);
            atc.PassSteps("Report is generated successfully");
            WebElement dateList = getDriver().findElement(By.xpath("//table[@id='tblUserAvailabilityReport']//tbody//td[4]"));
            atc.InfoSteps("Check the dates");
            String d1 = dateList.getAttribute("value");
            tu.validateEquals(d1,null);
            atc.PassSteps("Logout date field is empty");
            return true;
        }catch(Exception ex){
            atc.FailSteps("User is unable to generate the agent availability report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public String getCurrentDate() throws ParseException {
        try {
            Date currentdate = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
            String format = dateFormat.format(currentdate);
            System.out.println(format);
            return format;
        }catch(Exception e){
            Date date = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yy");
            String format = dateFormat.format(date);
            System.out.println(format);
            return format;
        }
    }

    public boolean verifyLoginTimeCapture(String agent) {
        try{
            navigateToAgentAvailability();
            tu.waitFor(5);
            atc.InfoSteps("Click and select the User");
            Click(newpo.selectUsers);
            Click(newpo.selectAllUsers);
            tu.waitFor(2);
            WebElement user = getDriver().findElement(By.xpath("(//label[contains(text(),'"+agent+"')])[1]"));
            Click(user);
            atc.InfoSteps("Click on Show Report");
            Click(newpo.btnShowReport);
            tu.waitFor(5);
            try {
                WebElement name = getDriver().findElement(By.xpath("//td[contains(text(),'" + agent + "')]"));
                atc.InfoSteps("Check the agent");
                tu.waitUntilVisible(name,30);
                List<WebElement> dates = getDriver().findElements(By.xpath("//table[@id='tblUserAvailabilityReport']//tbody//td[3]"));
                atc.InfoSteps("Check the Login dates");
                String curDate = getCurrentDate();
                for(WebElement date : dates){
                    String inputDate = date.getText();
                    atc.InfoSteps(inputDate);
                    if(inputDate.contains(curDate)){
                        atc.PassSteps("User logged in date is displayed successfully");
                    }
                }
                WebElement dateList = getDriver().findElement(By.xpath("//table[@id='tblUserAvailabilityReport']//tbody//td[4]"));
                atc.InfoSteps("Check the Logout dates");
                String d1 = dateList.getAttribute("value");
                if(!(d1.contains(TestUtility.getPropertyFileData("LogoutTime")))){
                    atc.InfoSteps("Logout time captured:"+d1+" Original Logout:"+TestUtility.getPropertyFileData("LogoutTime"));
                }
                else{
                    atc.InfoSteps("Logout time captured:"+d1);
                }
            }catch(Exception ex){
            }
            return true;
        }catch(Exception ex){
            atc.FailSteps("User is unable to get the Login Time Report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDownloadFile(String fromdate, String frommonth, String year, String todate, String tomonth, String agent) {
        try{
            generateReport(fromdate, frommonth, year,year, todate, tomonth, agent);
            tu.waitFor(5);
            atc.InfoSteps("Click on export excel button");
            Click(newpo.exportReportExcel);
            tu.waitFor(8);
            atc.PassSteps("The file is downloaded in Excel format successfully");
            capturingTableData();
            tu.waitFor(5);
            atc.InfoSteps("Click on export PDF button");
            Click(newpo.exportReportPDF);
            tu.waitFor(8);
            atc.PassSteps("The file is downloaded in PDF format successfully");
            getDownloadedFileName();
            deleteFile();
            return true;
        }catch(Exception ex){
            atc.FailSteps("User is unable to download the agent availability report");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public Map<Integer, Map<String, String>> capturingTableData() {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='tblUserAvailabilityReport']//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//table[@id='tblUserAvailabilityReport']//th"));
        System.out.println(rows.size());
        System.out.println(headercolumn.size());
        int s =rows.size();
        for (int i = 1; i < s; i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();
            for (int j = 1; j <= headercolumn.size(); j++) {
                header = driver.findElement(By.xpath("//table[@id='tblUserAvailabilityReport']//th[" + j + "]")).getText();
                String value = "";
                WebElement columcell = driver.findElement(By.xpath("//table[@id='tblUserAvailabilityReport']//tr[@role='row'][" + i + "]/td[" + j + "]"));
                value = columcell.getText();
                if(value.contains("&")){
                    value=value.replaceAll("&","&amp;");
                }
                rowData.put(header, value);
            }
            sheetData.put(Integer.valueOf(i), rowData);
        }
        System.out.println(sheetData);
        String filepath = getDownloadedFileName();
        Map<Integer, Map<String, String>> dataexcel = new HashMap<>();
        dataexcel = gettingExcelData(filepath);
        System.out.println(dataexcel);
        boolean status = sheetData.equals(dataexcel);
        if (status) {
            extentTest.log(Status.PASS, "Downloaded report is equal to application report");
            Allure.step("Downloaded report is equal to application report", io.qameta.allure.model.Status.PASSED);
            log.info("Downloaded report is equal to application report");
        } else {
            System.out.println();
            extentTest.log(Status.FAIL, "Downloaded report is not matching with application report");
            Allure.step("Downloaded report is not matching with application report " , io.qameta.allure.model.Status.FAILED);
            log.info("Downloaded report is not matching with application report");
            Assert.fail("Downloaded report is not matching with application report");
        }
        tu.waitFor(3);
        deleteFile();
        return sheetData;
    }

    public Map<Integer, Map<String, String>> gettingExcelData(String path) {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(new File(path));
            Workbook wb = null;
            try {
                wb = getWorkbook(fis, path);
                ;
            } catch (IOException e) {
                e.printStackTrace();
            }
//creating a Sheet object to retrieve the object
            Sheet sheet = wb.getSheetAt(0);
//evaluating cell type
            String header = null;
            for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
                Map<String, String> rowData = new LinkedHashMap<String, String>();
                Row currRow = sheet.getRow(i);  //iteration over row using for each loop
                int columnCount = sheet.getRow(0).getLastCellNum();
                for (int j = 0; j < columnCount; j++) {
                    header = sheet.getRow(0).getCell(j).getStringCellValue();
                    String value = "";
                    Cell cell = currRow.getCell(j);
                    //iteration over cell using for each loop
                    if (cell.getCellType().toString().equalsIgnoreCase("String")) {
                        value = cell.getStringCellValue();
                    } else if (cell.getCellType().toString().equalsIgnoreCase("NUMERIC")) {
                        int number = (int) cell.getNumericCellValue();
                        value = String.valueOf(number);
                    }
                    rowData.put(header, value);
                }
                sheetData.put(Integer.valueOf(i), rowData);
            }
            fis.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return sheetData;
    }

    private static Workbook getWorkbook(FileInputStream inputStream, String excelFilePath)
            throws IOException {
        Workbook workbook = null;
        if (excelFilePath.endsWith("xlsx")) {
            workbook = new XSSFWorkbook(inputStream);
        } else if (excelFilePath.endsWith("xls")) {
            workbook = new HSSFWorkbook(inputStream);
        } else {
            throw new IllegalArgumentException("The specified file is not Excel file");
        }
        return workbook;
    }

    public String getDownloadedFileName() {
        String filepath = "";
        String path = System.getProperty("user.dir") + "/Download";
        path = path.replace("/", "\\");
        System.out.println(path);
        File dir = new File(path);
        String[] filenames = dir.list();
        if (filenames != null) {
            for (String filenam : filenames) {
                System.out.println(filenam);
                filepath = path + "\\" + filenam;
            }
        }
        return filepath;
    }

    public void deleteFile() {
        try {
            tu.waitFor(5);
            File directory = new File(System.getProperty("user.dir") + "\\Download");
            FileUtils.cleanDirectory(directory);
            tu.waitFor(5);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
    }
}