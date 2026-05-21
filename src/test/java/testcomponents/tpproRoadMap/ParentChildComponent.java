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

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Log4j2
public class ParentChildComponent extends SeleniumWebActionManager implements ITestComponent {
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

    public ParentChildComponent(WebDriver driver, ExtentTest extentTest){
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
        atc.InfoSteps("Search the required task");
        Input(findTaskPageobject.txtSearch, taskId);
        tu.waitUntilVisible(findTaskPageobject.searchResult,60);
        tu.waitFor(10);
        WebElement task=null;
        try {
            task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));
            tu.waitFor(5);
            elementDisplay(task,"Searched Task:"+taskId);
        }catch(Exception e){
            try {
                tu.waitFor(2);
                task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));
                tu.waitFor(5);
                elementDisplay(task,"Searched Task:"+taskId);
            }catch(Exception ex){
            }
        }
    }

    public boolean openTask(String taskId){
        try {
            testSearchByTaskIDInFindTasksScreen(taskId);
            Click(findTaskPageobject.getFirstTask);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 20);
            return true;
        }catch(Exception e){
            atc.FailSteps("User is unable to open the task");
            return false;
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

    public void elementDisplay(WebElement element, String label) {
        tu.waitUntilVisible(element,10);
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
            tu.waitFor(3);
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
            tu.waitFor(6);
            Click(findTaskPageobject.btnSearch);
            tu.waitFor(4);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitUntilVisible(findTaskPageobject.getsearchResult,15);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        }catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by task ID. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
            return false;
        }
    }

    public boolean testCreateNewTask() {
        atc.InfoSteps("Validate creation of task");
        driver.navigate().refresh();
        tu.waitFor(10);
        try {
            dashboardPageobject.lnkMyTasks.click();
        }
        catch(Exception e)
        {
        }
        dashboardPageobject.lnkCreateTask.click();
        tu.waitFor(5);
        createPageobject.elementWorkgroup.click();
        tu.optionIterator(createPageobject.workgroups, "AIE - AI Email Extraction");
        tu.waitFor(5);
        createPageobject.taskType.click();
        tu.optionIterator(createPageobject.taskTypes, "Others");
        taskSummaryPageobject.email.clear();
        taskSummaryPageobject.email.sendKeys("newtask@abc.com");
        createPageobject.summary.sendKeys("summary");
        createPageobject.description.sendKeys("desc");
        tu.clickOnJS(createPageobject.btnCreateTask);
        tu.waitFor(5);
        taskId = taskSummaryPageobject.taskId.getText();
        TestUtility.setPropertyFileData("TaskID",taskId);
        System.out.println(taskId);
        Assert.assertTrue(taskId.contains("AIE-00"), "Taskid is not created");
        return true;
    }

    static String taskId;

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
            if (tasks.getText().contains("AIE")) {
                if(!(hierarchy.getText().contains("-"))){
                    WebElement getStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                    if (!(getStatus.getText().equalsIgnoreCase("Closed"))) {
                        WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                        String task = getTask.getText();
                        WebElement isSubTaskExists = null;
                        try {
                            System.out.println(task);
                            isSubTaskExists = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody//td[4][contains(text(),'" + task + "')]"));
                            tu.waitUntilVisible(isSubTaskExists, 10);
                        } catch (Exception e) {
                            taskId= task;
                            break;
                        }
                    }
                }
            }
        }
        testSearchByTaskIDInFindTasksScreen(taskId);
        tu.waitFor(5);
        Click(findTaskPageobject.getFirstTask);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
        atc.PassSteps("User successfully navigated to Task summary screen");
    }

    static String parentTask;
    static String parentTasktype;
    static String parentClientEmail;
    static String parentSummary;
    static String parentDescription;

    public void commentSection(){
        tu.waitFor(2);
        atc.InfoSteps("Parent Task Comments");
        List<WebElement> comments = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tr"));
        if(comments.size() >=2){
            for(WebElement comment : comments) {
            }
        }
    }

    public void notepadSection(){
        tu.waitFor(2);
        atc.InfoSteps("Click on Notepad");
        Click(taskSummaryPageobject.notepadTab);
        tu.waitFor(2);
        TestUtility.scrollTo(taskSummaryPageobject.btnSearchNote,getDriver());
        tu.waitFor(2);
        try {
            atc.InfoSteps("Click on Search Note");
            Click(taskSummaryPageobject.btnSearchNote);
        }catch(Exception e){
            Click(taskSummaryPageobject.btnSearchNote);
        }
        atc.InfoSteps("Parent task Notes if any are displayed");
        List<WebElement> notes = getDriver().findElements(By.xpath("//table[@id='datatableNotepad']//tr"));
        if(notes.size() >=2){
            for(WebElement note : notes) {
                atc.InfoSteps(note.getText());
            }
        }
    }

    public void auditSection(){
        atc.InfoSteps("Click on Audit Trail");
        Click(taskSummaryPageobject.auditTrailTab);
        tu.waitFor(2);
        atc.InfoSteps("Click on Search Audit");
        Click(taskSummaryPageobject.btnSearchAudit);
        tu.waitFor(2);
        atc.InfoSteps("Parent task Audit trail if any are displayed");
        List<WebElement> auditTrails = getDriver().findElements(By.xpath("//table[@id='datatableAudtTrail']//tr"));
        if(auditTrails.size() >=2){
            for(WebElement auditTrail : auditTrails) {
            }
        }
    }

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
        commentSection();
        notepadSection();
        auditSection();
        int auditCount = getCountfromAuditTrail();
    }

    public int getTasksCountfromNotepad(){
        tu.waitUntilVisible(taskSummaryPageobject.notePadCount,45);
        String total = taskSummaryPageobject.notePadCount.getText();
        String tokens[] = total.split(" ");
        String taskCount = tokens[5].replaceAll(",","");
        int rowCount = Integer.parseInt(taskCount);
        return rowCount;
    }

    public int getCountfromAuditTrail(){
        tu.waitUntilVisible(taskSummaryPageobject.auditTrailCount,45);
        String total = taskSummaryPageobject.auditTrailCount.getText();
        String tokens[] = total.split(" ");
        String taskCount = tokens[5].replaceAll(",","");
        int rowCount = Integer.parseInt(taskCount);
        return rowCount;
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
            atc.PassSteps("Sub task: "+TestUtility.getPropertyFileData("ChildTaskId")+" is created successfully for the parent task:"+parentTask);
            return true;
        }catch(Exception e){
            atc.FailSteps("User is unable to create the sub task");
            Assert.fail();
            return false;
        }
    }

    public boolean verifyClonedDetails() {
        try{
            String childTasktype = taskSummaryPageobject.getchildtasktype.getText();
            tu.validateText(childTasktype,parentTasktype,"Task Type is mismatched");
            try{
                if(!(parentClientEmail.equalsIgnoreCase(null))) {
                    validateText(taskSummaryPageobject.email, parentClientEmail, "Client Email");
                }}catch(Exception e){
            }
            tu.validateText(taskSummaryPageobject.getClonedSummary.getText(),parentSummary,"Summary is mismatched");
            tu.validateText(taskSummaryPageobject.getClonedDescription.getText(),parentDescription,"Description is mismatched");
            atc.PassSteps("Parent field details are cloned to sub task successfully");
            return true;
        }catch(Exception e){
            atc.FailSteps("Parent field details are not cloned to sub task");
            Assert.fail();
            return false;
        }
    }

    public boolean testOtherFieldsCloned() {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            String createdDate = taskSummaryPageobject.createdDate.getText();
            createdDate=createdDate.substring(createdDate.indexOf(":")+2,createdDate.length());
            System.out.println(createdDate);
            Date createdDt = null;
            Date commentsDt = null;
            Date notesDt = null;
            Date auditsDt = null;
            try {
                createdDt = dateFormat.parse(createdDate);
                System.out.println(createdDt);
            } catch (ParseException e) {
                System.out.println(createdDt);
            }
            List<WebElement> comments = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr/td[4]"));
            for (WebElement comment : comments) {
                String commentsDate = comment.getText();
                try{
                    commentsDt = dateFormat.parse(commentsDate);
                } catch (ParseException e) {
                }
                if (commentsDt.before(createdDt)) {
                    Assert.fail("Check the Comments");
                }
            }
            tu.waitFor(2);
            atc.InfoSteps("Click on Notepad");
            Click(taskSummaryPageobject.notepadTab);
            tu.waitFor(2);
            TestUtility.scrollTo(taskSummaryPageobject.btnSearchNote, getDriver());
            tu.waitFor(2);
            try {
                atc.InfoSteps("Click on Search Note");
                Click(taskSummaryPageobject.btnSearchNote);
            } catch (Exception e) {
                Click(taskSummaryPageobject.btnSearchNote);
            }
            if (getTasksCountfromNotepad() != 0) {
                List<WebElement> noteDates = getDriver().findElements(By.xpath("//table[@id='datatableNotepad']//tbody/tr/td[3]"));
                for (WebElement note : noteDates) {
                    String noteDate = note.getText();
                    try {
                        notesDt = dateFormat.parse(noteDate);
                    } catch (ParseException e) {
                    }
                    if (notesDt.before(createdDt)) {
                        Assert.fail("Check the note");
                    }
                }
            }
            atc.InfoSteps("Click on Audit Trail");
            Click(taskSummaryPageobject.auditTrailTab);
            tu.waitFor(2);
            atc.InfoSteps("Click on Search Audit");
            Click(taskSummaryPageobject.btnSearchAudit);
            tu.waitFor(2);
            if (getCountfromAuditTrail() != 0) {
                List<WebElement> auditDates = getDriver().findElements(By.xpath("//table[@id='datatableAudtTrail']//tbody/tr/td[1]"));
                for (WebElement audit : auditDates) {
                    String auditDate = audit.getText();
                    try {
                        auditsDt = dateFormat.parse(auditDate);
                    } catch (ParseException e) {
                    }
                    if (auditsDt.before(createdDt)) {
                        Assert.fail("Check the audit note");
                    }
                }
            }
            atc.InfoSteps("Parent task comments,notes and audit trails are not cloned to sub task");
            return true;
        }catch(Exception e){
            atc.FailSteps("Parent task comments are cloned to sub task");
            Assert.fail();
            return false;
        }
    }

    public boolean changeStatusToClosed(String msg){
        try {
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);
            atc.InfoSteps("Click on Edit Task");
            Click(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try {
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            } catch (Exception e) {
            }
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            extentTest.log(Status.INFO, "Edit Status");
            Allure.step("Edit Status");
            log.info("Edit Status");
            selectValueFromDropDown(taskSummaryPageobject.selectStatus, "Closed");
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
                if(!(taskSummaryPageobject.textClientEmail.getText().contains("@"))){
                    Input(taskSummaryPageobject.textClientEmail,"");
                }
            }catch(Exception e){
            }
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully", io.qameta.allure.model.Status.PASSED);
            log.info("Task Edited successfully");
            return isDisplayed(taskSummaryPageobject.status);
        }catch(Exception e){
            atc.FailSteps("User is unable to update the status to closed");
            return false;
        }
    }

    public boolean verifyStatusOfTask(){
        try {
            tu.waitUntilVisible(taskSummaryPageobject.status, 30);
            validateText(taskSummaryPageobject.status, "Closed", "Status");
            atc.PassSteps("The task is autoclosed successfully");
            return true;
        }catch(Exception e){
            atc.FailSteps("Check if the closure logic is set in DB");
            return false;
        }
    }

    public boolean editTaskDetails(String clientemail,String msg){
        try{
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask,45);
            atc.InfoSteps("Click on Edit Task");
            Click(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try{
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            }catch(Exception e){
            }
            tu.waitFor(3);
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
            atc.InfoSteps("Edit Client email");
            Input(taskSummaryPageobject.email, clientemail);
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
                if(!(taskSummaryPageobject.textClientEmail.getText().contains("@"))){
                    Input(taskSummaryPageobject.textClientEmail,"");
                }
            }catch(Exception e){
            }
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            tu.waitFor(6);
            Click(taskSummaryPageobject.btnUpdate);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(7);
            try {
                tu.handlingAlert(msg);
            }catch(Exception e){
                Click(taskSummaryPageobject.btnUpdate);
                tu.waitFor(5);
                tu.handlingAlert(msg);
            }
            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully",io.qameta.allure.model.Status.PASSED);
            log.info("Task Edited successfully");
            tu.waitUntilVisible(taskSummaryPageobject.resolutionDueDate,30);
            return true;
        }catch(Exception e){
            atc.FailSteps("Unable to edit the details of task");
            Assert.fail();
            return false;
        }
    }

    public boolean verifyIfanychangesAreReflectedIntask(String email){
        tu.waitUntilVisible(taskSummaryPageobject.status,30);
        try {
            tu.waitUntilVisible(taskSummaryPageobject.clientEmail, 20);
            if (taskSummaryPageobject.clientEmail.getText().equalsIgnoreCase(email)) {
                Assert.fail("The changes are reflected");
                return false;
            } else {
                atc.PassSteps("The changes are not reflected ");
                return true;
            }
        }catch(Exception e){
            return true;
        }
    }

    public boolean editTasktype(String tasktype,String msg){
        try{
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask,45);
            atc.InfoSteps("Click on Edit Task");
            Click(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try{
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            }catch(Exception e){
            }
            tu.waitFor(3);
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
            atc.InfoSteps("Edit Tasktype");
            selectValueFromDropDown(taskSummaryPageobject.tasktype, tasktype);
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
                if(!(taskSummaryPageobject.textClientEmail.getText().contains("@"))){
                    Input(taskSummaryPageobject.textClientEmail,"");
                }
            }catch(Exception e){
            }
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
            tu.waitFor(5);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully",io.qameta.allure.model.Status.PASSED);
            log.info("Task Edited successfully");
            tu.waitUntilVisible(taskSummaryPageobject.resolutionDueDate,30);
            return true;
        }catch(Exception e){
            atc.FailSteps("Unable to edit the task type of sub task");
            Assert.fail();
            return false;
        }
    }

    public void resolutionSLAcheck(String sla){
        String resolutionSLA =taskSummaryPageobject.textResolutionSLA.getText();
        if(sla.equalsIgnoreCase(resolutionSLA)){
            atc.PassSteps("Resolution SLA is updated based on the selected tasktype successfully");
        }
    }

    public void resolutionDueDateCheck() throws ParseException {
        String requestedDate = taskSummaryPageobject.textRequestReceivedDate.getText();
        String responseSLA =taskSummaryPageobject.textResponseSLA.getText();
        String resolutionSLA =taskSummaryPageobject.textResolutionSLA.getText();
        System.out.println("Resolution SLA From task screen:"+taskSummaryPageobject.resolutionDueDate.getText());
        ApplicationTestComponents atc = new ApplicationTestComponents();
        String updatedResolutionDate = atc.getDateTime(requestedDate,resolutionSLA);
        atc.InfoSteps("Updated Based on New Tasktype Resolution"+updatedResolutionDate);
        if(updatedResolutionDate.equalsIgnoreCase(taskSummaryPageobject.resolutionDueDate.getText())){
            atc.PassSteps("Updated Based on New Tasktype Resolution:"+taskSummaryPageobject.resolutionDueDate.getText());
        }else{
            Assert.fail("Mismatch of due dates. Required:"+updatedResolutionDate+" Obtained:"+taskSummaryPageobject.resolutionDueDate.getText());
        }
    }

    public void verifyaddCommentSection(){
        tu.waitUntilVisible(taskSummaryPageobject.commentsTab,30);
        atc.InfoSteps("Comments tab is displayed");
        tu.waitUntilVisible(taskSummaryPageobject.notepadTab,30);
        atc.InfoSteps("Notepad tab is displayed");
        tu.waitUntilVisible(taskSummaryPageobject.auditTrailTab,30);
        atc.InfoSteps("Audit trail tab is displayed");
        atc.PassSteps("Add comment section is displayed successfully");
    }

    public boolean testCommentSectionCloned() {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            String createdDate = taskSummaryPageobject.createdDate.getText();
            createdDate=createdDate.substring(createdDate.indexOf(":")+2,createdDate.length());
            System.out.println(createdDate);
            Date createdDt = null;
            Date commentsDt = null;
            Date notesDt = null;
            Date auditsDt = null;
            try {
                createdDt = dateFormat.parse(createdDate);
                System.out.println(createdDt);
            } catch (ParseException e) {
                System.out.println(createdDt);
            }
            List<WebElement> comments = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr/td[4]"));
            for (WebElement comment : comments) {
                String commentsDate = comment.getText();
                try{
                    commentsDt = dateFormat.parse(commentsDate);
                } catch (ParseException e) {
                }
                if (commentsDt.before(createdDt)) {
                    Assert.fail("Check the Comments");
                }
            }
            atc.InfoSteps("Parent task comments are not cloned to sub task");
            return true;
        }catch(Exception e){
            atc.FailSteps("Parent task comments are cloned to sub task");
            Assert.fail();
            return false;
        }
    }

    public boolean testsubtaskCreationCommentsInCommentsSection() {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            String createdDate = taskSummaryPageobject.createdDate.getText();
            createdDate=createdDate.substring(createdDate.indexOf(":")+2,createdDate.length());
            System.out.println(createdDate);
            Date createdDt = null;
            try {
                createdDt = dateFormat.parse(createdDate);
                System.out.println(createdDt);
            } catch (ParseException e) {
                System.out.println(createdDt);
            }
            WebElement commentDt = getDriver().findElement(By.xpath("//table[@id='TaskComment']//tbody//tr//td[4]/*[contains(text(),'"+createdDate+"')]"));
            try {
                tu.waitUntilVisible(commentDt, 30);
            }catch (Exception e){
                Assert.fail("Created date is not present");
            }
            try{
                tu.waitUntilVisible(taskSummaryPageobject.taskcreated,30);
            }catch (Exception e){
                Assert.fail("Task created message is not displayed in comments");
            }
            atc.PassSteps("Sub task created comments are displayed");
            return true;
        }catch(Exception e){
            atc.FailSteps("Sub task created comments are not displayed");
            Assert.fail();
            return false;
        }
    }

    public boolean testaddCommentsInCommentsSection(String msg) {
        try {
            String description="test automation 1 edited comment";
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask,30);
            atc.InfoSteps("Click on Edit Task");
            Click(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try{
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            }catch(Exception e){
            }
            tu.waitFor(3);
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
            atc.InfoSteps( "Edit Description");
            Input(taskSummaryPageobject.taskdescription, description);
            if(isDisplayed(taskSummaryPageobject.notifyClientChecked)){
                extentTest.log(Status.INFO, "Uncheck Notify Client");
                Allure.step("Uncheck Notify Client");
                log.info("Uncheck Notify Client");
                try {
                    tu.waitFor(2);
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                }catch(Exception e){
                    Click(taskSummaryPageobject.checkboxNotifyClient);
                }
                if(!(taskSummaryPageobject.textClientEmail.getText().contains("@"))){
                    Input(taskSummaryPageobject.textClientEmail,"");
                }
            }
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
            tu.waitFor(2);
            extentTest.log(Status.INFO, "Click on Update");
            Allure.step("Click on Update");
            log.info("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            extentTest.log(Status.INFO, "Check for the alert pop up");
            Allure.step("Check for the alert pop up");
            log.info("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully",io.qameta.allure.model.Status.PASSED);
            log.info("Task Edited successfully");
            tu.waitUntilVisible(taskSummaryPageobject.commentsTab,30);
            tu.waitFor(5);
            tu.waitUntilVisible(taskSummaryPageobject.taskedited,30);
            atc.PassSteps("Comment added in comments section");
            return true;
        }catch(Exception e){
            atc.FailSteps("Newly Added comments are not displayed");
            Assert.fail();
            return false;
        }
    }

    public String lastUpdatedDate(){
        String s1=newdpo.lastUpdatedDate.getText();
        String date=s1.substring(s1.indexOf(":")+2,s1.lastIndexOf(":"));
        System.out.println(date);
        return date;

    }

    public void testDeleteIconDisplay(){
        String lastUpdatedDate = lastUpdatedDate();
        WebElement del= getDriver().findElement(By.xpath("//table[@id='TaskComment']//td[4]//span[contains(text(),'"+lastUpdatedDate+"')]/../..//td[7]//i[@class='fa fa-fw fa-trash']"));
        try {
            tu.waitUntilVisible(del, 30);
            atc.PassSteps("Delete icon is displayed for the newly added comment");
        }catch(Exception e){
            Assert.fail("Delete icon is not displayed");
        }
    }

    public void testDeleteComment(String msg,String confirm){
        List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr"));
        atc.InfoSteps("Total number of comments before deletion:"+rows.size());
        String lastUpdatedDate = lastUpdatedDate();
        WebElement del= getDriver().findElement(By.xpath("//table[@id='TaskComment']//td[4]//span[contains(text(),'"+lastUpdatedDate+"')]/../..//td[7]//i[@class='fa fa-fw fa-trash']"));
        atc.InfoSteps("Click on delete");
        Click(del);
        tu.waitFor(3);
        tu.waitFor(4);
        tu.handlingAlert(msg);
        tu.waitFor(3);
        tu.handlingAlert(confirm);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,45);
        tu.waitFor(2);
        TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails,getDriver());
        List<WebElement> rowsAfterDeletion = getDriver().findElements(By.xpath("//table[@id='TaskComment']//tbody/tr"));
        atc.InfoSteps("Total number of comments after deletion:"+rowsAfterDeletion.size());
        atc.PassSteps("Comments deleted successfully");
    }

    public void verifyDeleteIconOfParentTask(){
        atc.InfoSteps("Check if delete task icon is displayed or not");
        tu.waitUntilVisible(taskSummaryPageobject.btnDeleteTask,30);
        atc.PassSteps("Delete task icon is displayed successfully");
    }

    public void verifyDeletingParentTask(String msg,String confirmmsg){
        atc.InfoSteps("Click on Delete Task");
        Click(taskSummaryPageobject.btnDeleteTask);
        atc.InfoSteps("Check if the alert pop up is displayed or not");
        tu.waitFor(2);
        tu.waitFor(4);
        tu.handlingAlert(msg);
        atc.PassSteps("Alert pop up is displayed successfully");
        atc.InfoSteps("Check if the alert pop up is displayed or not");
        tu.waitFor(2);
        tu.handlingAlert(confirmmsg);
        atc.PassSteps("Record is deleted alert pop up is displayed successfully");
    }

    public void verifyTaskIsDeleted(String taskId){
        navigateToFindTasks();
        try{
            tu.waitFor(3);
            Input(findTaskPageobject.txtSearch, taskId);
            tu.waitUntilVisible(findTaskPageobject.searchResult,10);
            tu.waitFor(5);
            WebElement task= getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'"+taskId+"')]"));
            tu.waitFor(5);
            tu.waitUntilVisible(task,10);
            Assert.fail("Task is displayed");
        }catch(Exception e){
            atc.PassSteps("Task does not exists:"+taskId);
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
}