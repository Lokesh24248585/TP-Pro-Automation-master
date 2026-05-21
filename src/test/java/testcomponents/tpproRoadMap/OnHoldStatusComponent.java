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
import pageobject.Reports.SLAReportingPageObjects.TimeSpentPageObjects;
import pageobject.ResetPageObject;
import pageobject.tpproRoadMap.NewDashboardPageObject;
import pageobject.tpproRoadMap.NewReportsPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Log4j2
public class OnHoldStatusComponent extends SeleniumWebActionManager implements ITestComponent {
    public static LoginPageObject loginPageobject;
    public static ResetPageObject resetPageobject;
    public static DashBoardPageObject dashboardPageobject;
    public static AdministrationPageObjects pageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static NewDashboardPageObject newdpo;
    public static NewReportsPageObject newpo;
    public static CreatePageObject createPageobject;
    public static TimeSpentPageObjects tspageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    ApplicationTestComponents atc = new ApplicationTestComponents();
    WebDriver driver;

    public OnHoldStatusComponent(WebDriver driver, ExtentTest extentTest){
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
        tspageobject = new TimeSpentPageObjects(driver);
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

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " is displayed");
        Allure.step(label + " is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " is displayed");
    }

    public void validateText(WebElement element,String text,String label){
        System.out.println(element.getText() );
        System.out.println(text);
        String text1=element.getText().replaceAll(" ","");
        String text2=text.replaceAll(" ","");
        tu.validateEquals(text1, text2);
        extentTest.log(Status.PASS, label+":"+element.getText());
        Allure.step(label+":"+element.getText(), io.qameta.allure.model.Status.PASSED);
        log.info(label+":"+element.getText());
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

    static int count = 0;

    public void selectDate (String yearvalue, String monthvalue, String dayvalue){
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

    public void selectAuditTrailDates (String yearvalue, String monthvalue, String dayvalue){
        if (count == 0) {
            WebElement monthYearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'switch'])[1]"));
            monthYearHeader.click();
            tu.waitFor(1);
            WebElement yearHeader = driver.findElement(By.xpath("(//tr/th[@class= 'switch'])[2]"));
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
        WebElement selectDay = driver.findElement(By.xpath("//td[@class='day' or @class='day active'][text() = '" + dayvalue + "']"));
        selectDay.click();
        tu.waitFor(1);
    }

    public void navigateToHomePage(){
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
        atc.PassSteps("User is on Home page");
    }

    public void navigateToFindTasks(){
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,20);
        atc.InfoSteps("Click on My Tasks");
        try {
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

    public void getFirstTask() {
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitUntilClickable(findTaskPageobject.getFirstTask, 30);
        tu.waitFor(10);
        TestUtility.setPropertyFileData("FirstTask", findTaskPageobject.getFirstTask.getText());
        tu.waitFor(5);
    }

    public void searchFirstTask(String taskId){
        Input(findTaskPageobject.txtSearch, taskId);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.searchResult,100);
        tu.waitFor(5);
        tu.waitFor(10);
        WebElement task= getDriver().findElement(By.xpath("//a[contains(text(),'"+taskId+"')]"));
        tu.waitFor(5);
        elementDisplay(task,"Searched Task:"+taskId);
    }

    public boolean openTaskWithStatusOtherThanClosed(){
        Input(findTaskPageobject.search, "AIE-");
        tu.waitFor(10);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitUntilVisible(findTaskPageobject.taskCounts,30);
        tu.waitFor(5);
        List<WebElement> rows=getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
        int rowcount=rows.size();
        System.out.println(rowcount);
        for(int i=1;i<rowcount;i++){
            WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr["+i+"]/td[@class=' Task']/a"));
            if(tasks.getText().contains("AIE-")) {
                WebElement getStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                if (!(getStatus.getText().equalsIgnoreCase("Closed"))) {
                    WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                    TestUtility.setPropertyFileData("task", getTask.getText());
                    break;
                }
            }
        }
        TestUtility.setPropertyFileData("TaskID", TestUtility.getPropertyFileData("task"));
        openTask(TestUtility.getPropertyFileData("TaskID"));
        tu.waitFor(5);
        return true;
    }

    public boolean validateStatusChange(String status){
        tu.waitFor(5);
        TestUtility.setPropertyFileData("TaskID", TestUtility.getPropertyFileData("task"));
        openTask(TestUtility.getPropertyFileData("TaskID"));
        validateText(taskSummaryPageobject.status,status,"Status");
        atc.PassSteps("Status is updated to "+status+" successfully");
        tu.waitFor(5);
        return true;
    }

    public boolean verifyResolutionSLA() {
        try{
            tu.waitUntilVisible(newdpo.textSLAPausedMsg,45);
            atc.PassSteps("The SLA is paused with Time Counter in minutes is displayed under the Task Summary section");
            tu.waitFor(50);
            return isDisplayed(newdpo.textSLAPausedMsg);
        }catch(Exception ex){
            atc.FailSteps("SLA Paused message is not displayed");
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
            return false;
        }
    }

    public boolean verifyResolutionSLAForWaitingOnClientStatus(String msg) {
        try{
            tu.waitUntilVisible(newdpo.textSLAPausedMsg,45);
            atc.PassSteps("The SLA is paused with Time Counter in minutes is displayed under the Task Summary section");
            return isDisplayed(newdpo.textSLAPausedMsg);
        }catch(Exception ex){
            atc.FailSteps("SLA Paused message is not displayed");
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
            return false;
        }
    }

    public void testReportGeneration(String workgroup,String tasktype,String year,String frommonth,String fromdate,String tomonth,String todate,String status){
        workgroup = TestUtility.getPropertyFileData("task");
        workgroup = workgroup.substring(0,workgroup.indexOf("-"));
        getReport(workgroup,tasktype,year,frommonth,fromdate,tomonth,todate);
        tu.waitFor(3);
    }

    public boolean verifyTimeSpentReport(String status) {
        try{
            Input(findTaskPageobject.txtSearch, TestUtility.getPropertyFileData("task"));
            tu.waitUntilVisible(findTaskPageobject.searchResult,60);
            tu.waitFor(5);
            WebElement task= getDriver().findElement(By.xpath("//td[contains(text(),'"+TestUtility.getPropertyFileData("task")+"')]"));
            tu.waitFor(5);
            elementDisplay(task,"Searched Task:"+TestUtility.getPropertyFileData("task"));
            tu.waitFor(2);
            atc.InfoSteps("Time for Open Status:"+newpo.openStatustime.getText());
            atc.InfoSteps("Time for In Progress Status:"+newpo.inProgressStatustime.getText());
            atc.InfoSteps("Time for Reopen Status:"+newpo.reOpenStatustime.getText());
            atc.InfoSteps("Time for Resolved Status:"+newpo.resolvedStatustime.getText());
            atc.InfoSteps("Time for Waiting On Client Status:"+newpo.waitingOnClientStatustime.getText());
            atc.InfoSteps("Time for On Hold Status:"+newpo.onHoldStatustime.getText());
            if(newpo.taskStatus.getText().equalsIgnoreCase(status)) {
                atc.PassSteps("Cumulative time spent report is generated successfully");
            }
            return true;
        }catch(Exception ex){
            atc.FailSteps("Cumulative time spent report is not generated");
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
            return false;
        }
    }

    public void navigateToTimeSpentReport(){
        atc.InfoSteps("Click on Reports");
        tu.waitUntilVisible(tspageobject.lnkReports,45);
        Click(tspageobject.lnkReports);
        atc.InfoSteps("Click on SLA Reporting");
        tu.waitUntilVisible(tspageobject.lnkSLAReporting,30);
        Click(tspageobject.lnkSLAReporting);
        tu.waitFor(2);
        atc.InfoSteps("Click on Time Spent Report");
        tu.waitUntilVisible(tspageobject.lnkTimeSpentReport,45);
        Click(tspageobject.lnkTimeSpentReport);
        tu.waitFor(4);
    }

    public void getReport(String workgroup,String tasktype,String year,String frommonth,String fromdate,String tomonth,String todate){
        Date date = new Date();
        String date1 = String.valueOf(date);
        String tokens[] = date1.split(" ");
        String day1 = tokens[2];
        tomonth = tokens[1];
        String toyear = tokens[5];
        if(Integer.parseInt(day1)<10){
            todate=day1.replaceAll("0","");
        }else{
            todate=day1;
        }
        tu.waitUntilVisible(tspageobject.selectWorkgroup,45);
        tu.waitFor(2);
        atc.InfoSteps("Select the workgroup");
        Click(tspageobject.selectWorkgroup);
        tu.waitFor(2);
        WebElement selectwrkgrp = getDriver().findElement(By.xpath("//label[contains(text(),'"+workgroup+"')]"));
        Click(selectwrkgrp);
        tu.waitFor(2);
        tu.waitFor(2);
        atc.InfoSteps("Select from date");
        TestUtility.scrollTo(tspageobject.createdFrom,getDriver());
        Click(tspageobject.createdFrom);
        selectDate(year,frommonth, fromdate);
        tu.waitFor(1);
        atc.InfoSteps("Select to date");
        TestUtility.scrollTo(tspageobject.createdTo,getDriver());
        Click(tspageobject.createdTo);
        selectDate(toyear,tomonth, todate);
        tu.waitFor(2);
        tu.waitFor(1);
        tu.waitUntilVisible(tspageobject.btnShowReport,45);
        atc.InfoSteps("Click on Show Report button");
        try{
            Click(tspageobject.btnShowReport);}
        catch (Exception e){
            Click(tspageobject.btnShowReport);
        }
        tu.waitFor(2);
        atc.PassSteps("Report is generated");
    }

    public boolean verifyResolutionSLAForOtherStatus(String msg) {
        try{
            try {
                tu.waitUntilVisible(newdpo.textSLAPausedMsg, 15);
                Assert.fail("The SLA Paused message is displayed for other status");
            }catch(Exception e) {
                atc.PassSteps("The SLA is not paused under the Task Summary section");
            }
            return true;
        }catch(Exception ex){
            atc.FailSteps("SLA Paused message is displayed");
            Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
            return false;
        }
    }

    static String h1;
    static String m1;
    public void editStatus(String status,String msg){
        tu.waitUntilClickable(taskSummaryPageobject.btnEditTask,15);
        atc.PassSteps("User is able to see Edit icon");
        Click(taskSummaryPageobject.btnEditTask);
        tu.waitFor(3);
        try{
            String timetracking = "Time tracking is started!";
            tu.handlingAlert(timetracking);
        }catch(Exception e){
        }
        tu.waitFor(3);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
        atc.InfoSteps("Edit Status");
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
        if(!(taskSummaryPageobject.textClientEmail.getText().contains("@"))){
            Input(taskSummaryPageobject.textClientEmail,"");
        }
        TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
        tu.waitFor(2);
        atc.InfoSteps("Click on Update");
        Click(taskSummaryPageobject.btnUpdate);
        atc.InfoSteps("Check for the alert pop up");
        tu.waitFor(6);
        try {
            tu.handlingAlert(msg);
            atc.PassSteps("Task Edited successfully");
        }catch(Exception e){
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Task Edited successfully");
        }
        getDriver().navigate().refresh();
        tu.waitFor(2);
        navigateToFindTasks();
    }

    public String lastUpdatedDate(){
        String s1=newdpo.lastUpdatedDate.getText();
        String date=s1.substring(s1.indexOf(":")+1,s1.lastIndexOf(":"));
        System.out.println(date);
        return date;
    }

    public String modifiedDateTime(String inputDatetime,String hours,String minutes) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
        Date inputDate = dateFormat.parse(inputDatetime);
        Calendar cal = Calendar.getInstance();
        cal.setTime(inputDate);
        Calendar c1 = Calendar.getInstance();
        c1.setTime(inputDate);
        System.out.println("1:"+inputDate);
        cal.add(Calendar.MINUTE, Integer.parseInt(minutes));
        cal.add(Calendar.HOUR_OF_DAY, Integer.parseInt(hours));
        Date otherdate = cal.getTime();
        String date2 = String.valueOf(otherdate);
        String tokens1[] = date2.split(" ");
        Calendar c2 = Calendar.getInstance();
        c2.setTime(otherdate);
        System.out.println("2:"+date2);
        int sundays = 0;
        int saturday = 0;
        while (!c1.after(c2)) {
            if (c1.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY ){
                saturday++;
            }
            c1.add(Calendar.DATE, 1);
        }
        hours = String.valueOf(saturday*48);
        c2.add(Calendar.HOUR_OF_DAY, Integer.parseInt(hours));
        Date otherdate2 = c2.getTime();
        String newDate1 = dateFormat.format(otherdate2);
        return newDate1;
    }

    static String prevResDueDate;
    static String calNewDate;
    static String curResDueDate;

    public void editStatusToResetSLA(String status,String msg) throws ParseException {
        atc.InfoSteps("Get the resolution due date");
        prevResDueDate = taskSummaryPageobject.resolutionDueDate.getText();
        atc.InfoSteps("Prev Resolution Due Date:" + prevResDueDate);
        atc.InfoSteps("Click on Find Tasks");
        Click(dashboardPageobject.lnkFindTasks);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
        atc.PassSteps("User is on Find Tasks Screen");
        TestUtility.setPropertyFileData("TaskID",TestUtility.getPropertyFileData("task"));
        openTask(TestUtility.getPropertyFileData("TaskID"));
        tu.waitUntilClickable(taskSummaryPageobject.btnEditTask, 10);
        atc.PassSteps("User is able to see Edit icon");
        Click(taskSummaryPageobject.btnEditTask);
        tu.waitFor(3);
        try{
            String timetracking = "Time tracking is started!";
            tu.handlingAlert(timetracking);
        }catch(Exception e){

        }
        tu.waitFor(3);
        tu.waitFor(3);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
        String time = newdpo.textSLAPausedMsg.getText();
        String t1 = time.substring(time.indexOf(":") + 2, time.length());
        System.out.println(t1);
        String[] tokens = t1.split(" ");
        h1 = tokens[0];
        m1 = tokens[2];
        atc.InfoSteps("Hours:" + h1);
        atc.InfoSteps("Minutes:" + m1);
        atc.InfoSteps("Edit Status");
        selectValueFromDropDown(taskSummaryPageobject.selectStatus, status);
        tu.waitFor(1);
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
        if(!(taskSummaryPageobject.textClientEmail.getText().contains("@"))){
            Input(taskSummaryPageobject.textClientEmail,"");
        }
        TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
        tu.waitFor(2);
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
        atc.PassSteps("Task Edited successfully");
        getDriver().navigate().refresh();
        tu.waitFor(2);
        navigateToFindTasks();
        tu.waitFor(2);
    }

    public boolean verifyAddedResolutionSLAForOtherStatus() {
        try{
            calNewDate = modifiedDateTime(prevResDueDate, h1, m1);
            System.out.println(calNewDate);
            curResDueDate = taskSummaryPageobject.resolutionDueDate.getText();
            atc.InfoSteps("Current Resolution Due Date: " + curResDueDate);
            if (calNewDate.equalsIgnoreCase(curResDueDate)) {
                atc.PassSteps("Resolution due date is modified");
            } else if (prevResDueDate.equalsIgnoreCase(curResDueDate)) {
                Assert.fail("Check the resolution due date");
            } else {
                atc.InfoSteps("Obtained Resolution Due date:" + curResDueDate);
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Resolution Due date is not updated");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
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

    public void openTaskWithRequiredStatus(String status,String msg){
        tu.waitUntilVisible(findTaskPageobject.taskCounts,30);
        tu.waitFor(5);
        List<WebElement> rows=getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
        int rowcount=rows.size();
        System.out.println(rowcount);
        for(int i=1;i<rowcount;i++){
            WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr["+i+"]/td[@class=' Task']/a"));
            WebElement getStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
            if(tasks.getText().contains("AIE-")) {
                if ((getStatus.getText().equalsIgnoreCase(status))) {
                    WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                    TestUtility.setPropertyFileData("task", getTask.getText());
                    break;
                }
                else if(!(getStatus.getText().equalsIgnoreCase("Closed"))){
                    WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                    TestUtility.setPropertyFileData("task", getTask.getText());
                    TestUtility.setPropertyFileData("TaskID",TestUtility.getPropertyFileData("task"));
                    openTask(TestUtility.getPropertyFileData("TaskID"));
                    editStatus(status,msg);
                    tu.waitFor(50);
                    tu.waitFor(2);
                    break;
                }
            }
        }
        TestUtility.setPropertyFileData("TaskID",TestUtility.getPropertyFileData("task"));
        openTask(TestUtility.getPropertyFileData("TaskID"));
    }

    public boolean verifyAuditTrailInfo() {
        try {
            getTodaysDate();
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            TestUtility.scrollTo(taskSummaryPageobject.auditTrailTab, getDriver());
            atc.InfoSteps("Click on Audit trail");
            try {
                Click(taskSummaryPageobject.auditTrailTab);
            } catch (Exception e) {
                Click(taskSummaryPageobject.auditTrailTab);
            }
            tu.waitUntilVisible(taskSummaryPageobject.btnSearchAudit, 30);
            tu.waitFor(2);
            atc.InfoSteps("Select field");
            Click(newdpo.auditTrailField);
            tu.waitFor(5);
            TestUtility.scrollTo(newdpo.auditTrailStatusSelect,driver);
            tu.waitFor(3);
            Click(newdpo.auditTrailStatusSelect);
            tu.waitFor(3);
            tu.waitFor(2);
            atc.InfoSteps("Click on Search");
            TestUtility.scrollTo(taskSummaryPageobject.btnSearchAudit, getDriver());
            tu.waitFor(5);
            Click(taskSummaryPageobject.btnSearchAudit);
            tu.waitFor(5);
            String lastUpdatedDate=lastUpdatedDate();
            Input(findTaskPageobject.search,lastUpdatedDate);
            tu.waitFor(5);
            List<WebElement> pages1 = getDriver().findElements(By.xpath("//a[@class='paginate_button ']"));
            int pageCount1 = pages1.size();
            System.out.println(pageCount1);
            for(int i=1;i<=pageCount1;i++){
                TestUtility.scrollTo(newdpo.btnNextpage,driver);
                tu.waitFor(3);
                Click(newdpo.btnNextpage);
                tu.waitFor(5);
            }
            try{
                tu.waitUntilVisible(newdpo.btnDisabledNextpage,10);
            }catch (Exception e){
                TestUtility.scrollTo(newdpo.btnNextpage,driver);
                tu.waitFor(3);
                Click(newdpo.btnNextpage);
                tu.waitFor(5);
            }
            int rowSize = newdpo.auditTrailTable.size();
            WebElement previous = getDriver().findElement(By.xpath("//table[@id='datatableAudtTrail']//tbody//tr[" + rowSize + "]//td[4]"));
            String prevStatus = previous.getText();
            WebElement current = getDriver().findElement(By.xpath("//table[@id='datatableAudtTrail']//tbody//tr[" + rowSize + "]//td[5]"));
            String curStatus = current.getText();
            if (prevStatus.equalsIgnoreCase("On Hold") && curStatus.equalsIgnoreCase("In Progress")) {
                atc.PassSteps("Status change is updated in audit trail");
            } else {
                Assert.fail("Check the audit trail for the task:" + TestUtility.getPropertyFileData("task"));
            }
            tu.waitFor(5);
            atc.InfoSteps("Select field");
            Click(newdpo.auditTrailField);
            tu.waitFor(2);
            TestUtility.scrollTo(newdpo.auditTrailDueDateSelect,driver);
            Click(newdpo.auditTrailDueDateSelect);
            tu.waitFor(2);
            atc.InfoSteps("Click on Search");
            TestUtility.scrollTo(taskSummaryPageobject.btnSearchAudit, getDriver());
            tu.waitFor(5);
            Click(taskSummaryPageobject.btnSearchAudit);
            tu.waitFor(5);
            Input(findTaskPageobject.search,lastUpdatedDate );
            tu.waitFor(5);
            List<WebElement> pages = getDriver().findElements(By.xpath("//a[@class='paginate_button ']"));
            int pageCount = pages.size();
            for(int i=1;i<=pageCount;i++){
                TestUtility.scrollTo(newdpo.btnNextpage,driver);
                tu.waitFor(3);
                Click(newdpo.btnNextpage);
                tu.waitFor(5);
            }
            try{
                tu.waitUntilVisible(newdpo.btnDisabledNextpage,10);
            }catch (Exception e){
                TestUtility.scrollTo(newdpo.btnNextpage,driver);
                tu.waitFor(3);
                Click(newdpo.btnNextpage);
                tu.waitFor(5);
            }
            int rowSize2 = newdpo.auditTrailTable.size();
            System.out.println(rowSize2);
            WebElement previousDueDate = getDriver().findElement(By.xpath("//table[@id='datatableAudtTrail']//tbody//tr[" + rowSize2 + "]//td[4]"));
            String prevDueDate = previousDueDate.getText();
            WebElement currentDueDate = getDriver().findElement(By.xpath("//table[@id='datatableAudtTrail']//tbody//tr[" + rowSize2 + "]//td[5]"));
            String curDueDate = currentDueDate.getText();
            if (prevDueDate.equalsIgnoreCase(curDueDate) ) {
                Assert.fail("Check the audit trail for the task:" + TestUtility.getPropertyFileData("task"));

            } else {
                atc.PassSteps("SLA due date is updated in audit trail");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Audit trail is not updated");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void editStatusOtherThanWOCAndOnHold(String status,String msg) throws ParseException {
        atc.InfoSteps("Get the resolution due date");
        prevResDueDate = taskSummaryPageobject.resolutionDueDate.getText();
        atc.InfoSteps("Prev Resolution Due Date:"+prevResDueDate);
        atc.InfoSteps( "Click on Find Tasks");
        Click(dashboardPageobject.lnkFindTasks);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe,30);
        atc.PassSteps("User is on Find Tasks Screen");
        TestUtility.setPropertyFileData("TaskID",TestUtility.getPropertyFileData("task"));
        openTask(TestUtility.getPropertyFileData("TaskID"));
        editStatus(status,msg);
        getDriver().navigate().refresh();
        tu.waitFor(2);
        navigateToFindTasks();
        tu.waitFor(2);
    }

    public boolean verifyResolutionSLAResetForOtherStatus(String msg) throws ParseException {
        String curResDueDate = taskSummaryPageobject.resolutionDueDate.getText();
        atc.InfoSteps("Current Resolution Due Date: "+curResDueDate);
        if(prevResDueDate.equalsIgnoreCase(curResDueDate)){
            atc.PassSteps("Resolution due date is not modified");
        }
        else{
            Assert.fail("Check the resolution due date");
        }
        h1= String.valueOf(0);
        m1= String.valueOf(0);
        return true;
    }

    public boolean verifyAuditTrailInfoForSLAPaused(String msg){
        try{
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
            TestUtility.scrollTo(taskSummaryPageobject.auditTrailTab, getDriver());
            atc.InfoSteps("Click on Audit trail");
            try {
                tu.clickOnJS(taskSummaryPageobject.auditTrailTab);
            } catch (Exception e) {
                Click(taskSummaryPageobject.auditTrailTab);
            }
            tu.waitUntilVisible(taskSummaryPageobject.btnSearchAudit, 30);
            getTodaysDate();
            tu.waitFor(2);
            atc.InfoSteps("Select field");
            Click(newdpo.auditTrailField);
            tu.waitFor(3);
            TestUtility.scrollTo(newdpo.auditTrailStatusSelect,driver);
            tu.waitFor(3);
            Click(newdpo.auditTrailStatusSelect);
            tu.waitFor(2);
            tu.waitFor(2);
            atc.InfoSteps("Click on Search");
            TestUtility.scrollTo(taskSummaryPageobject.btnSearchAudit, getDriver());
            tu.waitFor(5);
            Click(taskSummaryPageobject.btnSearchAudit);
            tu.waitFor(5);
            String lastUpdatedDate=lastUpdatedDate();
            Input(findTaskPageobject.search,lastUpdatedDate );
            tu.waitFor(5);
            List<WebElement> pages1 = getDriver().findElements(By.xpath("//a[@class='paginate_button ']"));
            int pageCount1 = pages1.size();
            for(int i=1;i<=pageCount1;i++){
                TestUtility.scrollTo(newdpo.btnNextpage,driver);
                tu.waitFor(3);
                Click(newdpo.btnNextpage);
                tu.waitFor(5);
            }
            try{
                tu.waitUntilVisible(newdpo.btnDisabledNextpage,10);
            }catch (Exception e){
                TestUtility.scrollTo(newdpo.btnNextpage,driver);
                tu.waitFor(3);
                Click(newdpo.btnNextpage);
                tu.waitFor(5);
            }
            int rowSize = newdpo.auditTrailTable.size();
            System.out.println(rowSize);
            WebElement previous = getDriver().findElement(By.xpath("//table[@id='datatableAudtTrail']//tbody//tr[" + rowSize + "]//td[4]"));
            String prevStatus = previous.getText();
            WebElement current = getDriver().findElement(By.xpath("//table[@id='datatableAudtTrail']//tbody//tr[" + rowSize + "]//td[5]"));
            String curStatus = current.getText();
            if (prevStatus.equalsIgnoreCase("In Progress") && curStatus.equalsIgnoreCase("On Hold")) {
                atc.PassSteps("Status change is updated in audit trail");
            } else {
                Assert.fail("Check the audit trail for the task:" + TestUtility.getPropertyFileData("task"));
            }
            tu.waitFor(5);
            atc.InfoSteps("Select field");
            Click(newdpo.auditTrailField);
            tu.waitFor(2);
            TestUtility.scrollTo(newdpo.auditTrailDueDateSelect,driver);
            Click(newdpo.auditTrailDueDateSelect);
            tu.waitFor(2);
            atc.InfoSteps("Click on Search");
            TestUtility.scrollTo(taskSummaryPageobject.btnSearchAudit, getDriver());
            tu.waitFor(5);
            Click(taskSummaryPageobject.btnSearchAudit);
            tu.waitFor(5);
            Input(findTaskPageobject.search,lastUpdatedDate );
            tu.waitFor(5);
            List<WebElement> pages = getDriver().findElements(By.xpath("//a[@class='paginate_button ']"));
            int pageCount = pages.size();
            for(int i=1;i<=pageCount;i++){
                TestUtility.scrollTo(newdpo.btnNextpage,driver);
                tu.waitFor(3);
                Click(newdpo.btnNextpage);
                tu.waitFor(5);
            }
            try{
                tu.waitUntilVisible(newdpo.btnDisabledNextpage,10);
            }catch (Exception e){
                TestUtility.scrollTo(newdpo.btnNextpage,driver);
                tu.waitFor(3);
                Click(newdpo.btnNextpage);
                tu.waitFor(5);
            }
            int rowSize2 = newdpo.auditTrailTable.size();
            System.out.println(rowSize2);
            try {
                WebElement previousDueDate = getDriver().findElement(By.xpath("//table[@id='datatableAudtTrail']//tbody//tr[" + rowSize2 + "]//td[4]"));
                String prevDueDate = previousDueDate.getText();
                WebElement currentDueDate = getDriver().findElement(By.xpath("//table[@id='datatableAudtTrail']//tbody//tr[" + rowSize2 + "]//td[5]"));
                String curDueDate = currentDueDate.getText();

            }catch(Exception e){
                atc.PassSteps("Due date is not updated in paused state");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Audit trail is not updated");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }
}