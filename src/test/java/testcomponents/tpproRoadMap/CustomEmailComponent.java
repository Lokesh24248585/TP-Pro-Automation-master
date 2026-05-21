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
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.LoginPageObject;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.tpproRoadMap.NewDashboardPageObject;
import pageobject.tpproRoadMap.NewEmailPageObjects;
import pageobject.tpproRoadMap.NewReportsPageObject;
import pageobject.tpproRoadMap.ShiftWiseTicketPageobject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Log4j2
public class CustomEmailComponent extends SeleniumWebActionManager implements ITestComponent {
    public static LoginPageObject loginPageobject;
    public static DashBoardPageObject dashboardPageobject;
    public static AdministrationPageObjects pageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static NewDashboardPageObject newdpo;
    public static NewReportsPageObject newpo;
    public static CreatePageObject createPageobject;
    public static ShiftWiseTicketPageobject shiftpo;
    public static NewEmailPageObjects emailpo;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    ApplicationTestComponents atc = new ApplicationTestComponents();
    WebDriver driver;

    public CustomEmailComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        loginPageobject = new LoginPageObject(driver);
        dashboardPageobject = new DashBoardPageObject(driver);
        pageobject = new AdministrationPageObjects(driver);
        newdpo = new NewDashboardPageObject(driver);
        newpo = new NewReportsPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        findTaskPageobject = new FindTasksPageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        emailpo = new NewEmailPageObjects(driver);
        shiftpo = new ShiftWiseTicketPageobject(driver);
        this.extentTest = extentTest;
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

    public void navigateToFindTasks() {
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        atc.InfoSteps("User is on Home page");
        try{
            atc.InfoSteps("Click on My Tasks");
            clickOnIcon(dashboardPageobject.lnkMyTasks);
        }catch(Exception e){
        }
        tu.waitUntilClickable(dashboardPageobject.lnkFindTasks, 10);
        atc.InfoSteps("Click on Find Tasks");
        Click(dashboardPageobject.lnkFindTasks);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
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

    public void searchFirstTask(String taskId) {
        Input(findTaskPageobject.txtSearch, taskId);
        tu.waitFor(10);
        atc.InfoSteps("Search the required task");
        tu.waitUntilVisible(findTaskPageobject.searchResult, 180);
        tu.waitFor(10);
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

    public void openTask(){
        TestUtility.setPropertyFileData("TaskID",TestUtility.getPropertyFileData("emailTask"));
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        try {
            searchFirstTask(TestUtility.getPropertyFileData("emailTask"));
        }catch(Exception e){
            try {
                searchFirstTask(TestUtility.getPropertyFileData("emailTask"));
            }catch(Exception ec){
            }
        }
        TestUtility.setPropertyFileData("TaskID",TestUtility.getPropertyFileData("emailTask"));
        tu.waitFor(10);
        WebElement task= getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'"+TestUtility.getPropertyFileData("TaskID")+"')]"));
        tu.waitFor(5);
        try {
            tu.waitUntilClickable(task,10);
            Click(task);
        }catch(Exception e){
            try {
                tu.waitUntilClickable(task,10);
                tu.waitFor(5);
                Click(task);
            }catch(Exception ex){
                try {
                    tu.waitUntilClickable(task,10);
                    tu.waitFor(5);
                    Click(task);
                }catch(Exception ex1){
                }
            }
        }
        testSearchByTaskIDInFindTasksScreen(TestUtility.getPropertyFileData("TaskID"));
        tu.waitFor(2);
        Click(findTaskPageobject.getFirstTask);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,45);
        atc.PassSteps("User successfully opened the Task :"+TestUtility.getPropertyFileData("TaskID"));
    }

    public void validateText(WebElement element, String text, String label) {
        System.out.println(element.getText());
        System.out.println(text);
        String text1 = element.getText().replaceAll(" ", "");
        String text2 = text.replaceAll(" ", "");
        tu.validateEquals(text1, text2);
        extentTest.log(Status.PASS, label + ":" + element.getText());
        Allure.step(label + ":" + element.getText(), io.qameta.allure.model.Status.PASSED);
        log.info(label + ":" + element.getText());
    }

    public void elementDisplay(WebElement element, String label) {
        tu.waitUntilVisible(element,10);
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " is displayed");
        Allure.step(label + " is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " is displayed");
    }

    static int count = 0;

    public void selectDate(String yearvalue, String monthvalue, String dayvalue) {

        if (count == 0) {
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[1]"));
            monthYearHeader.click();
            tu.waitFor(1);
            WebElement yearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'datepicker-switch'])[2]"));
            yearHeader.click();
            tu.waitFor(1);
            count++;
        }
        try {
            WebElement selectYear = driver.findElement(By.xpath("//span[@class = 'year active' or @class = 'year'][text() = '" + yearvalue + "']"));
            selectYear.click();
            tu.waitFor(1);
            count = 0;
        } catch (Exception e) {
            WebElement yearPrevList = driver.findElement(By.xpath("(//th[@class = 'prev'])[3]"));
            yearPrevList.click();
            tu.waitFor(1);
            selectDate(yearvalue, monthvalue, dayvalue);
        }
        tu.waitFor(1);
        WebElement selectMonth = driver.findElement(By.xpath("//span[@class = 'month active' or @class = 'month'][text() = '" + monthvalue + "']"));
        selectMonth.click();
        tu.waitFor(1);
        WebElement selectDay = driver.findElement(By.xpath("//td[@class='day' or @class='active day'][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(1);
    }

    public Map<Integer, Map<String, String>> capturingTableData() {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='tblUserAvailabilityReport']//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//table[@id='tblUserAvailabilityReport']//th"));
        System.out.println(rows.size());
        System.out.println(headercolumn.size());
        int s = rows.size();
        for (int i = 1; i < s; i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();
            for (int j = 1; j <= headercolumn.size(); j++) {
                header = driver.findElement(By.xpath("//table[@id='tblUserAvailabilityReport']//th[" + j + "]")).getText();
                String value = "";
                WebElement columcell = driver.findElement(By.xpath("//table[@id='tblUserAvailabilityReport']//tr[@role='row'][" + i + "]/td[" + j + "]"));
                value = columcell.getText();
                if (value.contains("&")) {
                    value = value.replaceAll("&", "&amp;");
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
            Allure.step("Downloaded report is not matching with application report ", io.qameta.allure.model.Status.FAILED);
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

    public void getRequiredTask() {
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 80);
        tu.waitFor(5);
        Input(findTaskPageobject.search,"AIE");
        tu.waitFor(5);
        WebElement wg = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]/td[@class=' Task']/a[contains(text(),'AIE')]"));
        tu.waitUntilVisible(wg,45);
        List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
        int rowcount = rows.size();
        System.out.println(rowcount);
        for (int i = 1; i < rowcount; i++) {
            WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[@class=' Task']/a"));
            if (tasks.getText().contains("AIE")) {
                WebElement getStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                if (!(getStatus.getText().equalsIgnoreCase("Closed"))) {
                    WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                    TestUtility.setPropertyFileData("task", getTask.getText());
                    break;
                }
            }
        }
        testSearchByTaskIDInFindTasksScreen(TestUtility.getPropertyFileData("task"));
        Click(findTaskPageobject.getFirstTask);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
        atc.PassSteps("User successfully navigated to Task summary screen");
    }

    public void enterRecipients(String to, String cc, String bcc, String msg) {
        try {
            TestUtility.scrollTo(taskSummaryPageobject.textTo,driver);
            System.out.println("To:"+taskSummaryPageobject.textTo.getText());
            tu.waitFor(2);
            if (taskSummaryPageobject.textTo.getText().equalsIgnoreCase("")) {
                atc.InfoSteps("Enter To");
                Input(taskSummaryPageobject.textTo, to);
            }
        } catch (Exception e) {
            atc.InfoSteps("Enter To");
            Input(taskSummaryPageobject.textTo, to);
            tu.waitFor(3);
        }
        atc.InfoSteps("Enter CC");
        Input(taskSummaryPageobject.textCC, cc);
        atc.InfoSteps("Enter BCC");
        Input(taskSummaryPageobject.textBCC, bcc);
        atc.PassSteps("User is able to enter the sender details");
    }

    public void editTaskUsingEditIcon(){
        try {
            TestUtility.setPropertyFileData("Client Email", taskSummaryPageobject.clientEmail.getText());
        }catch (Exception e){
            TestUtility.setPropertyFileData("Client Email", " ");
        }
        TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails,driver);
        tu.waitFor(2);
        atc.InfoSteps("Click on Edit Icon");
        TestUtility.scrollTo(taskSummaryPageobject.pageTaskSummary,driver);
        tu.waitFor(2);
        Click(taskSummaryPageobject.btnEditTask);
        tu.waitFor(3);
        try{
            String timetracking = "Time tracking is started!";
            tu.handlingAlert(timetracking);
        }catch(Exception e){
        }
        tu.waitFor(3);
        tu.waitFor(3);
        TestUtility.scrollTo(taskSummaryPageobject.textAddComment,getDriver());
        isDisplayed(taskSummaryPageobject.textAddComment);
        atc.PassSteps("User navigated to Add Comment screen in Edit mode");
    }

    public void verifyConfiguredTemplates(){
        atc.InfoSteps("See the templates");
        try {
            TestUtility.scrollTo(emailpo.btnON, getDriver());
            tu.waitFor(2);
            Click(emailpo.btnON);
        }catch(Exception e){
        }
        tu.waitUntilVisible(emailpo.template,45);
        Click(emailpo.template);
        tu.waitFor(2);
        atc.InfoSteps("Get the list of Configured templates");
        for(WebElement template : emailpo.configuredTemplates){
            String type = template.getText();
            atc.InfoSteps(type);
        }
        if(emailpo.configuredTemplates.size()==0){
            Assert.fail("Check the templates");
        }
        else{
            atc.PassSteps("User is able to see the configured templates in dropdown");
        }
    }

    public void selectTemplate(){
        atc.InfoSteps("Select the template");
        tu.waitUntilVisible(emailpo.template,45);
        Click(emailpo.autoAcknowledgeMail);
        tu.waitFor(2);
        atc.PassSteps("User is able to select the template");
    }

    public boolean testSendMailInEditMode(String to,String cc,String bcc,String msg) {
        try{
            try {
                Click(taskSummaryPageobject.textNotifyClient);
                tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked,10);
            }catch (Exception e){
                Click(taskSummaryPageobject.textNotifyClient);
            }
            if(!(taskSummaryPageobject.email.getText().contains("@"))){
                Input(taskSummaryPageobject.email,to);
            }
            enterRecipients(to,cc,bcc,msg);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(8);
            atc.InfoSteps("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            atc.InfoSteps("Check for the alert pop up");
            tu.waitFor(4);
            try {
                tu.handlingAlert(msg);
            }catch(Exception e){
                tu.waitFor(4);
                tu.handlingAlert(msg);
            }
            extentTest.log(Status.PASS, "Task Edited successfully");
            Allure.step("Task Edited successfully", io.qameta.allure.model.Status.PASSED);
            log.info("Task Edited successfully");
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);
            return true;
        }catch (Exception ex) {
            atc.FailSteps("Unable to send mail in task edit mode");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void editTaskUsingAddCommentIcon(){
        try {
            TestUtility.setPropertyFileData("Client Email", taskSummaryPageobject.clientEmail.getText());
        } catch (Exception e) {
            TestUtility.setPropertyFileData("Client Email", " ");
        }
        tu.waitFor(5);
        tu.waitUntilVisible(taskSummaryPageobject.btnComments, 30);
        TestUtility.scrollTo(taskSummaryPageobject.btnComments, getDriver());
        extentTest.log(Status.INFO, "Click on Comments");
        Allure.step("Click on Comments");
        log.info("Click on Comments");
        Click(taskSummaryPageobject.btnComments);
        tu.waitFor(3);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
        atc.PassSteps("User is on Add Comment section");
    }

    public boolean testSendMailThroughAddComment(String to, String cc, String bcc,String sensitivemsg, String msg) {
        try {
            enterRecipients(to, cc, bcc, msg);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
            tu.waitFor(8);
            atc.InfoSteps("Click on Update");
            Click(taskSummaryPageobject.btnUpdate);
            try{
                tu.waitFor(3);
                tu.handlingAlert(sensitivemsg);
                tu.waitFor(3);
            }catch(Exception e){
                tu.waitFor(3);
            }
            atc.InfoSteps("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps( "Comment Added successfully");
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 30);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Unable to send mail through add comment mode");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void getEmailTask(String fromyear, String frommonth, String fromdate, String toyear, String tomonth, String todate){
        ShiftComponent sc= new ShiftComponent(getDriver(),extentTest);
        getDriver().navigate().refresh();
        tu.waitFor(3);
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
        sc.navigateToShiftWiseReport();
        sc.reportGenerationForEmailTask(fromyear,frommonth,fromdate,toyear,tomonth,todate);
        selectValueFromDropDown(shiftpo.searchResultdropdown,"100");
        tu.waitFor(5);
        String[]  id = new String[100];
        String[]  assigneeName = new String[100];
        int size=shiftpo.rows.size();
        for(int i=1;i<=10 && i<=size;i++) {
            WebElement status = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[" + i + "]/td[7]"));
            if(!(status.getText().contains("Closed"))) {
                WebElement taskId = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[" + i + "]/td[1]"));
                WebElement assignee = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[" + i + "]/td[6]"));
                id[i - 1] = taskId.getText();
                assigneeName[i - 1] = assignee.getText();
            }
        }
        navigateToFindTasks();
        for(int i=1;i<=10 && i<=size;i++) {
            try{
                Click(dashboardPageobject.lnkFindTasks);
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
                Input(findTaskPageobject.textTaskID,id[i]);
                atc.InfoSteps("Click on collapse icon");
                TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild,driver);
                Click(findTaskPageobject.btnCollapseBuild);
                tu.waitUntilClickable(findTaskPageobject.btnSearch,30);
                tu.waitFor(3);
                atc.InfoSteps("Click on Search");
                Click(findTaskPageobject.btnSearch);
                Click(findTaskPageobject.btnAdvancedSearch);
                tu.waitFor(5);
                tu.waitUntilVisible(findTaskPageobject.getsearchResult,5);
                TestUtility.setPropertyFileData("emailTask",id[i]);
                break;
            }catch(Exception e){
            }
        }
    }

    public void validateCommentTab(){
        tu.waitUntilVisible(emailpo.activeCommentTab,45);
        atc.PassSteps("Comment tab is already selected");
    }

    public void editTaskUsingReplyIcon(){
        try {
            TestUtility.setPropertyFileData("Client Email", taskSummaryPageobject.clientEmail.getText());
        } catch (Exception e) {
            TestUtility.setPropertyFileData("Client Email", " ");
        }
        tu.waitFor(5);
        tu.waitUntilVisible(taskSummaryPageobject.btnComments, 30);
        tu.waitFor(3);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
        TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
        TestUtility.scrollTo(taskSummaryPageobject.btnReply,getDriver());
        tu.waitFor(2);
        atc.InfoSteps( "Click on Reply");
        Click(taskSummaryPageobject.btnReply);
        tu.waitUntilVisible(taskSummaryPageobject.btnUpdateReply,30);
        atc.PassSteps("User is on mail editor section");
    }

    public boolean testSendMailThroughReply(String to, String cc, String bcc, String msg) {
        try {
            enterRecipients(to, cc, bcc, msg);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply,getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Update");
            Click(taskSummaryPageobject.btnUpdateReply);
            atc.InfoSteps("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitUntilVisible(taskSummaryPageobject.btnComments,30);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Unable to send mail through reply mode");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void editTaskUsingReplyAllIcon(){
        try {
            TestUtility.setPropertyFileData("Client Email", taskSummaryPageobject.clientEmail.getText());
        } catch (Exception e) {
            TestUtility.setPropertyFileData("Client Email", " ");
        }
        tu.waitFor(5);
        tu.waitUntilVisible(taskSummaryPageobject.btnComments, 30);
        tu.waitFor(3);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
        TestUtility.scrollTo(taskSummaryPageobject.btnReplyAll,getDriver());
        tu.waitFor(2);
        atc.InfoSteps( "Click on Reply All");
        Click(taskSummaryPageobject.btnReplyAll);
        tu.waitUntilVisible(taskSummaryPageobject.btnUpdateReply,30);
        atc.PassSteps("User is on mail editor section");
    }

    public boolean testSendMailThroughReplyAll(String to, String cc, String bcc, String msg) {
        try {
            enterRecipients(to, cc, bcc, msg);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply,getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Update");
            Click(taskSummaryPageobject.btnUpdateReply);
            atc.InfoSteps("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitUntilVisible(taskSummaryPageobject.btnComments,30);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Unable to send mail through Reply All mode");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void editTaskUsingForwardIcon(){
        try {
            TestUtility.setPropertyFileData("Client Email", taskSummaryPageobject.clientEmail.getText());
        } catch (Exception e) {
            TestUtility.setPropertyFileData("Client Email", " ");
        }
        tu.waitFor(5);
        tu.waitUntilVisible(taskSummaryPageobject.btnComments, 30);
        tu.waitFor(3);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
        TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
        TestUtility.scrollTo(taskSummaryPageobject.btnForward,getDriver());
        tu.waitFor(2);
        atc.InfoSteps( "Click on Forward");
        Click(taskSummaryPageobject.btnForward);
        TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply,driver);
        tu.waitUntilVisible(taskSummaryPageobject.btnUpdateReply,30);
        atc.PassSteps("User is on mail editor section");
    }

    public boolean testSendMailThroughForward(String to, String cc, String bcc, String msg) {
        try {
            atc.InfoSteps("Enter To");
            Input(taskSummaryPageobject.textTo, to);
            tu.waitFor(3);
            enterRecipients(to, cc, bcc, msg);
            TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply,getDriver());
            tu.waitFor(2);
            atc.InfoSteps("Click on Update");
            Click(taskSummaryPageobject.btnUpdateReply);
            atc.InfoSteps("Check for the alert pop up");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.waitUntilVisible(taskSummaryPageobject.btnComments,30);
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Unable to send mail through Forward mode");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}