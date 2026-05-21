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
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.AdministrationPageObjects;
import pageobject.LoginPageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.Reports.DataExtractionPageObjects;
import pageobject.ResetPageObject;
import pageobject.tpproRoadMap.NewDashboardPageObject;
import pageobject.tpproRoadMap.NewReportsPageObject;
import pageobject.tpproRoadMap.ShiftWiseTicketPageobject;
import testcomponents.ApplicationTestComponents;
import testcomponents.Reports.DataExtractionComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Log4j2
public class HierarchyInDEComponent extends SeleniumWebActionManager implements ITestComponent {
    public static LoginPageObject loginPageobject;
    public static ResetPageObject resetPageobject;
    public static DashBoardPageObject dashboardPageobject;
    public static AdministrationPageObjects pageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static NewDashboardPageObject newdpo;
    public static NewReportsPageObject newpo;
    public static ShiftWiseTicketPageobject shiftpo;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static DataExtractionPageObjects datapageobject;
    public static ITestResultManager testResultManager;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    ApplicationTestComponents atc = new ApplicationTestComponents();
    WebDriver driver;

    public HierarchyInDEComponent(WebDriver driver, ExtentTest extentTest){
        this.driver = driver;
        loginPageobject= new LoginPageObject(driver);
        dashboardPageobject=new DashBoardPageObject(driver);
        pageobject = new AdministrationPageObjects(driver);
        resetPageobject= new ResetPageObject(driver);
        newdpo= new NewDashboardPageObject(driver);
        newpo = new NewReportsPageObject(driver);
        findTaskPageobject=new FindTasksPageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        shiftpo = new ShiftWiseTicketPageobject(driver);
        datapageobject = new DataExtractionPageObjects(driver);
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

    public void navigateToDataExtraction(){
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
        tu.waitFor(2);
        tu.waitUntilVisible(datapageobject.lnkReports,45);
        Click(datapageobject.lnkReports);
        tu.waitFor(2); tu.waitFor(2);
        atc.InfoSteps("Click on Data Extraction");
        tu.waitUntilVisible(datapageobject.lnkDataExtraction,45);
        Click(datapageobject.lnkDataExtraction);
        tu.waitFor(4);
        tu.waitUntilVisible(datapageobject.headingDataExtraction,45);
        atc.PassSteps("User is on Data Extraction screen");
    }

    public void enterTaskAttributes(String status,String priority){
        tu.waitFor(2);
        atc.InfoSteps("Select the Status");
        tu.waitFor(2);
        TestUtility.scrollTo(datapageobject.selectStatus,getDriver());
        Click(datapageobject.selectStatus);
        tu.waitFor(2);
        WebElement selectstatus = getDriver().findElement(By.xpath("//label[contains(text(),'"+status+"')]"));
        if(!(status.equalsIgnoreCase("Select all"))){
            Click(datapageobject.allStatusSelected);
            selectstatus.click();
        }
        tu.waitFor(2);
        Click(datapageobject.selectStatus);
        tu.waitFor(2);
        TestUtility.scrollTo(datapageobject.selectPriority,getDriver());
        atc.InfoSteps("Select the priority");
        tu.waitFor(2);
        Click(datapageobject.selectPriority);
        tu.waitFor(2);
        WebElement selectpriority = getDriver().findElement(By.xpath("//label[contains(text(),'"+priority+"')]"));
        if(!(priority.equalsIgnoreCase("Select all"))){
            Click(datapageobject.allPrioritySelected);
            selectpriority.click();
        }
        tu.waitFor(2);
        Click(datapageobject.selectPriority);
        tu.waitFor(2);
    }

    public boolean verifyGeneratingReportUsingTaskAttributes(String workgroup,String tasktype,String taskfield,String textCreatedBy,String textAssignee,String status,String priority){
        try{
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
            tu.waitFor(2);
            tu.waitUntilVisible(datapageobject.lnkReports,45);
            Click(datapageobject.lnkReports);  //remove
            tu.waitFor(2);
            DataExtractionComponents dec=new DataExtractionComponents(getDriver(),extentTest);
            dec.enterrequiredfields(workgroup,tasktype,taskfield);
            enterTaskAttributes(status,priority);
            tu.waitFor(2);
            TestUtility.scrollTo(datapageobject.resolutionDueTo,getDriver());
            tu.waitFor(1);
            TestUtility.scrollTo(datapageobject.btnShowReport,getDriver());
            tu.waitUntilVisible(datapageobject.btnShowReport,45);
            atc.InfoSteps("Click on Show Report button");
            tu.waitFor(20);
            try{
                Click(datapageobject.btnShowReport);}
            catch (Exception e){
                Click(datapageobject.btnShowReport);
            }
            atc.PassSteps("Report is generated based on the selected criteria");
            return true;
        }catch (Exception ex){
            atc.FailSteps("Report is not generated successfully");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void navigateToFindTasks(){
        getDriver().navigate().refresh();
        tu.waitFor(5);
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
        atc.PassSteps("User is on Home page");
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

    public void searchTask(String taskId){
        tu.waitFor(3);
        atc.InfoSteps("Search the required task");
        Input(findTaskPageobject.search, taskId);
        tu.waitUntilVisible(findTaskPageobject.searchResult,60);
        tu.waitFor(10);
        WebElement task = null;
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

    public void openTask(String taskId){
        try {
            searchTask(TestUtility.getPropertyFileData("ChildTaskId"));
        }catch(Exception e){
            try {
                searchTask(TestUtility.getPropertyFileData("ChildTaskId"));
            }catch(Exception ex){
            }
        }
        WebElement task= getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'"+taskId+"')]"));
        tu.waitFor(5);
        try {
            Click(task);
        }catch(Exception e){
            Click(task);
        }
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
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
        tu.waitFor(15);
        try {
            searchTask(TestUtility.getPropertyFileData("task"));
        }catch(Exception e){
            try {
                searchTask(TestUtility.getPropertyFileData("task"));
            }
            catch(Exception ex) {
            }
        }
        WebElement task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + TestUtility.getPropertyFileData("task") + "')]"));
        tu.waitFor(5);
        try{
            Click(task);
        }catch(Exception e){
            tu.waitFor(5);
            Click(task);
        }
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
        atc.PassSteps("User successfully navigated to Task summary screen");
    }

    public void searchTaskInDE(String taskId){
        tu.waitFor(3);
        Input(findTaskPageobject.search, taskId);
        tu.waitUntilVisible(findTaskPageobject.searchResult,60);
        tu.waitFor(10);
        WebElement task= getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']//tbody//tr[1]//td[3][contains(text(),'"+taskId+"')]"));
        tu.waitFor(5);
        elementDisplay(task,"Searched Task:"+taskId);
    }

    public void getCorrespondingParentTask(String taskId){
        WebElement task= getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']//tbody//tr[1]//td[4][contains(text(),'"+taskId+"')]"));
        tu.waitFor(5);
        elementDisplay(task,"Parent Task:"+taskId);
        atc.InfoSteps("Parent task is displayed in hierarchy column");
    }

    public void emptyHierarchyColumn(String taskId){
        atc.InfoSteps("Check the hirarchy column");
        WebElement task= getDriver().findElement(By.xpath("//table[@id='tbleDataExtraction']//tbody//td[4][not(contains(text(),'-'))]/..//td[3][contains(text(),'"+taskId+"')]"));

        tu.waitFor(5);
        tu.waitUntilVisible(task,60);
        atc.InfoSteps("Hierarchy column is blank for Parent task");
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
            atc.PassSteps("Sub task: "+TestUtility.getPropertyFileData("ChildTaskId")+" is created successfully for the parent task:"+TestUtility.getPropertyFileData("ParentTask"));
            return true;
        }catch(Exception e){
            atc.FailSteps("User is unable to create the sub task");
            Assert.fail();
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
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " is displayed");
        Allure.step(label + " is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " is displayed");
    }

    public boolean testHierarchyColumn() {
        try{
            elementDisplay(datapageobject.hierarchy,"Hierarchy");
            return true;
        }catch(Exception e){
            atc.FailSteps("The hierarchy columns are not displayed");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public void getParentTask(){
        String ptask= datapageobject.getFirstParentTask.getText();
        atc.InfoSteps("Parent task:"+ptask);
        TestUtility.setPropertyFileData("ParentTask",ptask);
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

    public void validateExportExcel(){
        selectValueFromDropDown(datapageobject.searchResults, "100");
        atc.InfoSteps("Check if export excel button is displayed or not");
        tu.waitFor(5);
        isDisplayed(newpo.exportReportExcel);
        atc.PassSteps("Export excel button is displayed");
    }

    public boolean testDownloadFile() {
        try{
            selectValueFromDropDown(datapageobject.searchResults, "100");
            tu.waitFor(5);
            atc.InfoSteps("Click on export excel button");
            Click(newpo.exportReportExcel);
            tu.waitFor(8);
            atc.PassSteps("The file is downloaded in Excel format successfully");
            return true;
        }catch(Exception e){
            atc.FailSteps("The downloaded report is mismatched with the table data");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDownloadedExcelData() {
        try{
            capturingTableData();
            getDownloadedFileName();
            deleteFile();
            return true;
        }catch(Exception e){
            atc.FailSteps("The downloaded report is mismatched with the table data");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public Map<Integer, Map<String, String>> capturingTableData() {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id = 'tbleDataExtraction']//tbody//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//div[@class = 'dataTables_scrollHeadInner']//th"));
        System.out.println(rows.size());
        System.out.println(headercolumn.size());
        int s =rows.size();
        for (int i = 1; i <= s; i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();
            for (int j = 1; j <= headercolumn.size(); j++) {
                WebElement element=driver.findElement(By.xpath("//div[@class = 'dataTables_scrollHeadInner']//th[" + j + "]"));
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", element);
                TestUtility.scrollTo(element,driver);
                tu.waitFor(1);
                header = element.getText();
                String value = "";
                WebElement columcell = driver.findElement(By.xpath("//table[@id = 'tbleDataExtraction']//tbody//tr[@role='row'][" + i + "]/td[" + j + "]"));
                JavascriptExecutor js1 = (JavascriptExecutor) driver;
                js1.executeScript("arguments[0].scrollIntoView(true);", columcell);
                TestUtility.scrollTo(columcell,driver);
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
            for (int i = 1; i < sheet.getPhysicalNumberOfRows() && i<=10; i++) {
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

    public boolean testDeleteTask(String confirmationMsg) {
        try {
            extentTest.log(Status.INFO, "Click on Delete Task Icon in summary page");
            Allure.step("Click on Delete Task Icon in summary page");
            log.info("Click on Delete Task Icon in summary page");
            Click(taskSummaryPageobject.btnDeleteTask);
            tu.waitFor(2);
            String msg = "Are you sure you want to delete the task " + TestUtility.getPropertyFileData("TaskID");
            tu.waitFor(4);
            tu.handlingAlert(msg);
            tu.handlingAlert(confirmationMsg);
            extentTest.log(Status.PASS, "Task deleted successfully alert has been displayed");
            Allure.step("Task deleted successfully alert has been displayed",io.qameta.allure.model.Status.PASSED);
            log.info("Task deleted successfully alert has been displayed");
            tu.waitFor(2);
            tu.waitUntilVisible(findTaskPageobject.search, 45);
            return isDisplayed(findTaskPageobject.search);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to delete the task. Exception : " + ex.getMessage());
            Allure.step("User is unable to delete the task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}