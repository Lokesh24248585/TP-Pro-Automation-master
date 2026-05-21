package testcomponents.tpproRoadMap;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.LoginPageObject;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.tpproRoadMap.NewDashboardPageObject;
import pageobject.tpproRoadMap.NewReportsPageObject;
import testcomponents.ApplicationTestComponents;

import java.util.Date;
import java.util.List;

@Log4j2
public class TimeTrackingComponent extends SeleniumWebActionManager implements ITestComponent {
    public static LoginPageObject loginPageobject;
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

    public TimeTrackingComponent(WebDriver driver, ExtentTest extentTest){
        this.driver = driver;
        loginPageobject= new LoginPageObject(driver);
        dashboardPageobject=new DashBoardPageObject(driver);
        pageobject = new AdministrationPageObjects(driver);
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

    public void getFirstTask() {
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitUntilClickable(findTaskPageobject.getFirstTask, 30);
        tu.waitFor(10);
        TestUtility.setPropertyFileData("FirstTask", findTaskPageobject.getFirstTask.getText());
        tu.waitFor(5);
    }

    public void searchTask(String taskId){
        tu.waitFor(3);
        Input(findTaskPageobject.txtSearch, taskId);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.searchResult,60);
        tu.waitFor(15);
        WebElement task=null;
        try {
            task = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//td[3]//a[contains(text(),'" + taskId + "')]"));
            tu.waitFor(5);
        }catch(Exception e){
            try {
                task = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//td[3]//a[contains(text(),'" + taskId + "')]"));
                tu.waitFor(5);
            }catch(Exception ex){
            }
        }
        tu.waitFor(5);
        elementDisplay(task,"Searched Task:"+taskId);
    }

    public boolean testSearchByTaskIDInFindTasksScreen(String taskId) {
        try{
            atc.InfoSteps("Click on Advanced Search");
            try {
                Click(findTaskPageobject.btnAdvancedSearch);
            }catch(Exception e){
                Click(findTaskPageobject.btnAdvancedSearch);
            }
            tu.waitUntilVisible(findTaskPageobject.btnSearch,30);

            if(isDisplayed(findTaskPageobject.btnCollapseTaskAttribute)){
                Click(findTaskPageobject.btnCollapseTaskAttribute);
            }
            tu.waitFor(2);
            atc.InfoSteps("If build filter is not expanded, click on expand");
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textTaskID,30);
            atc.InfoSteps("Enter Task ID");
            Input(findTaskPageobject.textTaskID,taskId);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild,driver);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitUntilClickable(findTaskPageobject.btnSearch,30);
            tu.waitFor(3);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(5);
            tu.waitUntilVisible(findTaskPageobject.getsearchResult,30);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        }catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by task ID. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
            return false;
        }
    }

    public void openTask(String taskId){
        testSearchByTaskIDInFindTasksScreen(taskId);
        tu.waitFor(2);
        Click(findTaskPageobject.getFirstTask);
        tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);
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

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " is displayed");
        Allure.step(label + " is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " is displayed");
    }

    public void navigateToHomePage(){
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
        atc.PassSteps("User is on Home page");
    }

    public void navigateToFindTasks(){
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
        try {
            atc.InfoSteps("Click on My Tasks");
            Click(dashboardPageobject.lnkMyTasks);
        }catch(Exception e){
        }
        tu.waitUntilClickable(dashboardPageobject.lnkFindTasks,10);
        atc.InfoSteps( "Click on Find Tasks");
        Click(dashboardPageobject.lnkFindTasks);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe,30);
        atc.PassSteps("User is on Find Tasks Screen");
    }

    public void openRequiredTask() {
        navigateToFindTasks();
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 80);
        tu.waitFor(5);
        Input(findTaskPageobject.search,"AIE-");
        tu.waitFor(10);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(5);
        WebElement wg = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody/tr/td[@class=' Task']/a[contains(text(),'-')])[1]"));
        tu.waitUntilVisible(wg,45);
        List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
        int rowcount = rows.size();
        System.out.println(rowcount);
        tu.waitFor(3);
        for (int i = 1; i < rowcount; i++) {
            WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[@class=' Task']/a"));
            WebElement hierarchy = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[4]"));
            if (tasks.getText().contains("AIE-")) {
                if(!(hierarchy.getText().contains("-"))){
                    WebElement getStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                    if (!(getStatus.getText().equalsIgnoreCase("Closed"))) {
                        WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                        String task = getTask.getText();
                        TestUtility.setPropertyFileData("task",task);
                        break;
                    }
                }
            }
        }
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        openTask(TestUtility.getPropertyFileData("task"));
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
        atc.PassSteps("User successfully navigated to Task summary screen");
    }

    public void editTask(){
        try{
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask,45);
            atc.InfoSteps("Click on Edit Task");
            Click(taskSummaryPageobject.btnEditTask);
            atc.PassSteps("Task is opened in edit mode");
        }catch(Exception e){
            atc.FailSteps("Unable to click on edit task");
            Assert.fail();
        }
    }

    public String lastUpdatedDate(){
        String s1=newdpo.lastUpdatedDate.getText();
        String date=s1.substring(s1.indexOf(":")+2,s1.lastIndexOf(":"));
        System.out.println(date);
        return date;
    }

    public void timerIcons() {
        try{
            atc.InfoSteps("Check for start icon");
            tu.waitUntilVisible(taskSummaryPageobject.startTimer,10);
            Assert.fail("Start Timer icon is displayed");
        }catch(Exception e){
            atc.InfoSteps("Start Timer icon is not displayed");
        }
        try{
            atc.InfoSteps("Check for pause icon");
            tu.waitUntilVisible(taskSummaryPageobject.pauseTimer,5);
            Assert.fail("Pause Timer icon is displayed");
        }catch(Exception e){
            atc.InfoSteps("Pause Timer icon is not displayed");
        }
        try{
            atc.InfoSteps("Check for resume icon");
            tu.waitUntilVisible(taskSummaryPageobject.resumeTimer,5);
            Assert.fail("Resume Timer icon is displayed");
        }catch(Exception e){
            atc.InfoSteps("Resume Timer icon is not displayed");
        }
        try{
            atc.InfoSteps("Check for stop icon");
            tu.waitUntilVisible(taskSummaryPageobject.stopTimer,5);
            Assert.fail("Stop Timer icon is displayed");
        }catch(Exception e){
            atc.InfoSteps("Stop Timer icon is not displayed");
        }
        atc.PassSteps("No timer icon is displayed initially");
    }

    public void verifyAlreadyRunningtimer() {
        try{
            atc.InfoSteps("Check if there is any existing timer");
            tu.waitUntilVisible(taskSummaryPageobject.pauseTimer,3);
            tu.waitFor(3);
        }catch(Exception e){
            atc.PassSteps("Currently no timer is running");
        }
    }

    public void verifytimerIsStarted(String msg) {
        tu.waitFor(4);
        tu.handlingAlert(msg);
        atc.PassSteps("Time Tracking is Started alert message is displayed successfully");
    }

    public boolean changeStatus(String msg){
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
        extentTest.log(Status.INFO, "Edit Status");
        Allure.step("Edit Status");
        log.info("Edit Status");
        selectValueFromDropDown(taskSummaryPageobject.selectStatus, "In Progress");
        TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
        tu.waitFor(2);
        atc.InfoSteps("Click on Pause Timer");
        Click(taskSummaryPageobject.pauseTimer);
        tu.waitFor(4);
        tu.handlingAlert(msg);
        tu.waitFor(10);
        return true;
    }

    public void changeDescription(String msg, String description) {
        atc.InfoSteps("Click on resume Timer");
        Click(taskSummaryPageobject.resumeTimer);
        tu.waitFor(4);
        tu.handlingAlert(msg);
        atc.InfoSteps("Edit description");
        Input(taskSummaryPageobject.editDescription,description);
    }

    public void verifytimerIsStopped(String msg,String msgEdit) {
        editTask();
        atc.InfoSteps("Click on stop Timer");
        Click(taskSummaryPageobject.stopTimer);
        tu.waitFor(4);
        tu.handlingAlert(msg);
        tu.waitFor(10);
        try {
            tu.waitUntilVisible(taskSummaryPageobject.playIcon, 10);
        }catch(Exception e){
            tu.waitUntilVisible(taskSummaryPageobject.playIcon, 10);
        }
        atc.PassSteps("The timer is stopped");
    }

    public void verifytaskIsEdited(String msg) {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 5);
            extentTest.log(Status.INFO, "Uncheck Notify Client");
            Allure.step("Uncheck Notify Client");
            log.info("Uncheck Notify Client");
            try {
                tu.waitFor(2);
                Click(taskSummaryPageobject.checkboxNotifyClient);
            } catch (Exception e) {
                Click(taskSummaryPageobject.checkboxNotifyClient);
            }
        }catch(Exception e){
        }
        TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
        tu.waitFor(2);
        atc.InfoSteps("Click on Update");
        Click(taskSummaryPageobject.btnUpdate);
        atc.InfoSteps("Check for the alert pop up");
        tu.waitFor(8);
        tu.handlingAlert(msg);
        atc.PassSteps("Task Edited successfully");
    }

    public void verifytimeTrackingTab() {
        navigateToFindTasks();
        openTask(TestUtility.getPropertyFileData("ChildTaskId"));
        atc.InfoSteps("Click on time tracking tab");
        Click(taskSummaryPageobject.tabTimeTracking);
        tu.waitUntilVisible(taskSummaryPageobject.totalTimer,30);
        atc.InfoSteps("Check if the details are present in time tracking tab");
        tu.waitUntilVisible(taskSummaryPageobject.getUser,10);
        validateText(taskSummaryPageobject.getUser,TestUtility.getPropertyFileData("Username"),"User");
        tu.waitUntilVisible(taskSummaryPageobject.actionsPerformed,10);
        tu.validateNotEquals(taskSummaryPageobject.actionsPerformed.getText(),null,"Actions tab is not updated");
        atc.InfoSteps(taskSummaryPageobject.actionsPerformed.getText());
    }

    static String pausedTime;
    static String resumedTime;

    public void testPauseTimer(String msgTimerStart, String msgTimerPaused) {
        editTask();
        try{
            verifytimerIsStarted(msgTimerStart);
        }catch(Exception e){
        }
        tu.waitFor(10);
        atc.InfoSteps("Click on pause timer");
        Click(taskSummaryPageobject.pauseTimer);
        tu.waitFor(4);
        tu.handlingAlert(msgTimerPaused);
        pausedTime=taskSummaryPageobject.stopWatch.getText();
        atc.InfoSteps("Paused Time:"+pausedTime);
        atc.PassSteps("User is able to pause the timer successfully");
    }

    public void testResumedTimer(String msgResumeTimer) {
        tu.waitFor(5);
        atc.InfoSteps("Click on resume timer");
        try {
            Click(taskSummaryPageobject.resumeTimer);
        }catch(Exception e){

        }
        try {
            clickOnIcon(taskSummaryPageobject.resumeTimer);
        }catch(Exception e){
        }
        try {
            clickOnIcon(taskSummaryPageobject.resumeTimer);
        }catch(Exception e){
            try {
                clickOnIcon(taskSummaryPageobject.playIcon);
            }catch(Exception ex){
                try {
                    clickOnIcon(taskSummaryPageobject.playIcon);
                }catch(Exception e1){
                }
                try {
                    clickOnIcon(taskSummaryPageobject.playIcon);
                }catch(Exception e2){
                }
            }
        }
        String pauseTime=pausedTime.substring(pausedTime.lastIndexOf(":")+1,pausedTime.length());
        pauseTime = String.valueOf(Integer.parseInt(pauseTime)+1);
        String pauseTime1=pausedTime.substring(0,pausedTime.lastIndexOf(":")+1);
        String pauseTime2=pauseTime1+pauseTime;
        tu.waitFor(2);
        tu.handlingAlert(msgResumeTimer);
        resumedTime=taskSummaryPageobject.stopWatch.getText();
        if(taskSummaryPageobject.stopWatch.getText().equalsIgnoreCase(pausedTime)) {
            atc.PassSteps("The timer is resumed from the paused time only");
        }else if(taskSummaryPageobject.stopWatch.getText().equalsIgnoreCase(pauseTime2)){
            atc.PassSteps("The timer is resumed from the paused time only");
        }else{
            Assert.fail("Check the resumed time:"+taskSummaryPageobject.stopWatch.getText());
        }
    }

    public void validatePauseIconAfterResumed() {
        try{
            tu.waitFor(5);
            atc.InfoSteps("Check for pause icon");
            try {
                tu.waitUntilVisible(taskSummaryPageobject.pauseTimer, 30);
            }catch(Exception e){
                tu.waitFor(5);
                tu.waitUntilVisible(taskSummaryPageobject.pauseTimer, 30);
            }
            atc.PassSteps("Pause Timer icon is displayed");
        }catch(Exception e){
            Assert.fail("Pause Timer icon is not displayed");
        }
    }

    static String parentTask;
    static String parentTasktype;
    static String parentClientEmail;
    static String parentSummary;
    static String parentDescription;

    public void getParentTaskDetails(){
        parentTask=taskSummaryPageobject.taskId.getText();
        TestUtility.setPropertyFileData("ParentTask",parentTask);
        atc.InfoSteps("Parent Task ID:"+parentTask);
        parentTasktype=taskSummaryPageobject.taskTypeName.getText();
        atc.InfoSteps("Parent Task Type:"+parentTasktype);
        try{
            parentClientEmail=taskSummaryPageobject.clientEmail.getText();
        }catch(Exception e){
            atc.InfoSteps("No client email exists");
        }
        parentSummary=taskSummaryPageobject.parentSummary.getText();
        atc.InfoSteps("Parent Summary:"+parentSummary);
        parentDescription=taskSummaryPageobject.parentDescription.getText();
        atc.InfoSteps("Parent Description:"+parentDescription);
    }

    public boolean createSubtask() {
        try{
            tu.waitUntilVisible(taskSummaryPageobject.headingTaskAttributes,45);
            atc.InfoSteps("Click on Create Sub task Icon");
            tu.waitUntilClickable(taskSummaryPageobject.createSubTask,30);
            Click(taskSummaryPageobject.createSubTask);
            tu.waitFor(2);
            tu.waitUntilVisible(taskSummaryPageobject.parentTicket,45);
            tu.waitUntilVisible(taskSummaryPageobject.childtaskId,45);
            String taskId= taskSummaryPageobject.childtaskId.getText();
            TestUtility.setPropertyFileData("ChildTaskId",taskId);
            atc.PassSteps("Sub task: "+TestUtility.getPropertyFileData("ChildTaskId")+" is created successfully for the parent task:"+ TestUtility.getPropertyFileData("ParentTask"));
            return true;
        }catch(Exception e){
            atc.FailSteps("User is unable to create the sub task");
            Assert.fail();
            return false;
        }
    }

    public void changeStatusToClosed(String status,String msg,String start) {
        editTask();
        verifytimerIsStarted(start);
        tu.waitFor(2);
        atc.InfoSteps("Edit status");
        selectValueFromDropDown(taskSummaryPageobject.selectStatus, status);
        tu.waitFor(2);
        try {
            tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 5);
            extentTest.log(Status.INFO, "Uncheck Notify Client");
            Allure.step("Uncheck Notify Client");
            log.info("Uncheck Notify Client");
            try {
                tu.waitFor(2);
                Click(taskSummaryPageobject.checkboxNotifyClient);
            } catch (Exception e) {
                Click(taskSummaryPageobject.checkboxNotifyClient);
            }
        }catch(Exception e){
        }
        atc.InfoSteps("Click on Update");
        TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,driver);
        tu.waitFor(2);
        Click(taskSummaryPageobject.btnUpdate);
        atc.InfoSteps("Check for the alert pop up");
        tu.waitFor(4);
        tu.handlingAlert(msg);
        atc.PassSteps("User updated the status to closed");
    }

    public void timerForClosedTask(String msg) {
        tu.waitUntilVisible(taskSummaryPageobject.startTimer,10);
        atc.PassSteps("Currently no timer is running");
        try{
            tu.waitFor(4);
            tu.handlingAlert(msg);
        }catch(Exception e){
            atc.PassSteps("No timer is started");
        }
    }

    public void navigateToUserTimeTrackingReport() {
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkReports,driver);
        tu.waitFor(2);
        atc.InfoSteps("Click on Reports");
        clickOnIcon(dashboardPageobject.lnkReports);
        tu.waitUntilVisible(newpo.userTimeTrackingReport,10);
        atc.InfoSteps("Click on User Time tracking report");
        Click(newpo.userTimeTrackingReport);
        tu.waitUntilVisible(newpo.headingUserTimeTrackingReport,30);
        atc.PassSteps("User is on User Time tracking report");
    }

    static String  curmonth;
    static String  curday;
    static String  curyear;

    public void getTodaysDate(){
        Date date = new Date();
        String date1 = String.valueOf(date);
        String tokens[] = date1.split(" ");
        String curday1 = tokens[2];
        curmonth = tokens[1];
        curyear = tokens[5];
        if (Integer.parseInt(curday1) < 10) {
            curday = curday1.replaceAll("0", "");
        } else {
            curday = curday1;
        }
    }

    public void verifyReportIsgenerated(String workgroup, String username) {
        getTodaysDate();
        atc.InfoSteps("Select the workgroup");
        Click(newpo.selectWorkgroup);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'"+workgroup+"')]"));
        Click(selectwrkgrp);
        tu.waitFor(2);
        atc.InfoSteps("Enter username");
        Input(newpo.username,username);
        atc.InfoSteps("Select from date");
        Click(newpo.fromDate);
        selectDate(curyear,curmonth,curday);
        tu.waitFor(3);
        atc.InfoSteps("Select to date");
        Click(newpo.toDate);
        selectDate(curyear,curmonth,curday);
        tu.waitFor(3);
        atc.InfoSteps("Click on show report button");
        Click(newpo.btnShowReport);
        tu.waitFor(5);
        tu.waitUntilVisible(newpo.timeTrackingWorkgroup,30);
        atc.PassSteps("Report is generated");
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

    public void validateDataInColumns(String wgType, String user) {
        String role=TestUtility.getPropertyFileData("Role");
        for(WebElement wg:newpo.getWGs){
            String workgroup = wg.getText();
            if(!(workgroup.contains(wgType))){
                Assert.fail("Check workgroup");
            }
        }
        for(WebElement username:newpo.getUsernames){
            String name = username.getText();
            if(!(name.contains(user))){
                Assert.fail("Check User:"+name +" is displayed");
            }
        }
        for(WebElement userRole:newpo.getUserroles){
            String name = userRole.getText();
            if(!(role.contains(name))){
                Assert.fail("Check UserRole:"+name +" is displayed");
            }
        }
        String taskId = newpo.timeTrackingTaskId.getText();
        String timer =newpo.timeTrackingTotalTime.getText();
        System.out.println(timer);
        String actions = newpo.timeTrackingActionsPerformed.getText();
        navigateToFindTasks();
        openTask(taskId);
        atc.InfoSteps("Click on time tracking tab");
        Click(taskSummaryPageobject.tabTimeTracking);
        tu.waitFor(5);
        tu.waitUntilVisible(taskSummaryPageobject.getUser,20);
        tu.waitUntilVisible(taskSummaryPageobject.totalTimer,30);
        WebElement actionsFromTableForTimer = getDriver().findElement(By.xpath("//span[contains(text(),'"+timer+"')]/../../td[7]"));
        if(!(actionsFromTableForTimer.getText().contains(actions))){
            Assert.fail("Actions mismatched");
        }
        atc.PassSteps("Data is updated correctly");
    }
}