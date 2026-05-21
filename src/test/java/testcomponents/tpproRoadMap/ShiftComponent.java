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
import org.apache.logging.log4j.Logger;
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
import pageobject.LoginPageObject;
import pageobject.MyTasks.*;
import pageobject.tpproRoadMap.NewDashboardPageObject;
import pageobject.tpproRoadMap.NewReportsPageObject;
import pageobject.tpproRoadMap.ShiftWiseTicketPageobject;
import testcomponents.ApplicationTestComponents;
import testcomponents.MyTasks.FindTasksComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@Log4j2
public class ShiftComponent extends SeleniumWebActionManager implements ITestComponent {

    public static LoginPageObject loginPageobject;
    public static DashBoardPageObject dashboardPageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static NewDashboardPageObject newdpo;
    public static NewReportsPageObject newpo;
    public static ShiftWiseTicketPageobject shiftpo;
    public static CreatePageObject createPageobject;
    public static DataImportPageObject importPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static ITestResultManager testResultManager;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    ApplicationTestComponents atc = new ApplicationTestComponents();
    WebDriver driver;

    public ShiftComponent(WebDriver driver, ExtentTest extentTest){
        this.driver = driver;
        loginPageobject= new LoginPageObject(driver);
        dashboardPageobject=new DashBoardPageObject(driver);
        newdpo= new NewDashboardPageObject(driver);
        newpo = new NewReportsPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        findTaskPageobject=new FindTasksPageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        shiftpo = new ShiftWiseTicketPageobject(driver);
        importPageobject=new DataImportPageObject(driver);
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
        try{
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,30);
            atc.PassSteps("User is on Home page");
            atc.InfoSteps("Click on My Tasks");
            clickOnIcon(dashboardPageobject.lnkMyTasks);
        }catch (Exception e){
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
        tu.waitUntilVisible(findTaskPageobject.searchResult,60);
        tu.waitFor(5);
        tu.waitFor(10);
        WebElement task= getDriver().findElement(By.xpath("//a[contains(text(),'"+taskId+"')]"));
        tu.waitFor(5);
        elementDisplay(task,"Searched Task:"+taskId);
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

    public Map<Integer, Map<String, String>> capturingTableData() {
        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//th"));
        System.out.println(rows.size());
        System.out.println(headercolumn.size());
        int s =rows.size();
        for (int i = 1; i < s; i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();
            for (int j = 1; j <= headercolumn.size(); j++) {
                header = driver.findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//th[" + j + "]")).getText();
                String value = "";
                WebElement columcell = driver.findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tr[@role='row'][" + i + "]/td[" + j + "]"));
                value = columcell.getText();
                if(value.contains("&")){
                    value=value.replaceAll("&","&amp;");
                }
                if(value.contains(" - 5:59:59")){
                    value=value.replaceAll(" - 5:59:59"," -  5:59:59");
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

    public void navigateToHomePage(){
        getDriver().navigate().refresh();
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks,driver);
        tu.waitUntilVisible(dashboardPageobject.lnkMyTasks,80);
        atc.PassSteps("User is on Home page");
    }

    public void navigateToShiftWiseReport(){
        tu.waitFor(5);
        atc.InfoSteps("Click on Reports");
        Click(dashboardPageobject.lnkReports);
        tu.waitUntilVisible(newpo.shiftWiseTicketReport,45);
        atc.InfoSteps("Click on Shift wise Ticket volume Report");
        Click(newpo.shiftWiseTicketReport);
        tu.waitFor(4);
        tu.waitUntilVisible(shiftpo.headingShiftWiseReport,45);
        atc.PassSteps("User is on shift-wise ticket volume screen");
    }

    public boolean testSelectMultipleOptions() {
        try{
            atc.InfoSteps("Select workgroup");
            Click(newpo.selectWorkgroup);
            tu.waitFor(2);
            List<WebElement> wgs = getDriver().findElements(By.xpath("//label[@for='Workgroup']//following-sibling::div//input[@type='checkbox']"));
            int wgsize = wgs.size();
            tu.clickOnAlloptionIterator(wgs);
            Click(newpo.selectWorkgroup);
            tu.waitFor(2);
            if(wgsize>2){
                Assert.assertTrue(shiftpo.selectWorkgroupDropdown.getText().contains("All selected"), "Workgroup is selected");
            }
            atc.InfoSteps("Select channel");
            Click(shiftpo.selectChannel);
            tu.waitFor(2);
            List<WebElement> channels = getDriver().findElements(By.xpath("//label[@for='Channel']//following-sibling::div//input[@type='checkbox']"));
            int channelsize = channels.size();
            tu.clickOnAlloptionIterator(channels);
            Click(shiftpo.selectChannel);
            tu.waitFor(2);
            if(channelsize>2){
                Assert.assertTrue(shiftpo.selectChannelDropdown.getText().contains("All selected"), "Channel is selected");
            }
            atc.InfoSteps("Select Shift");
            Click(shiftpo.selectShift);
            tu.waitFor(2);
            List<WebElement> Shifts = getDriver().findElements(By.xpath("//label[@for='Shift']//following-sibling::div//input[@type='checkbox']"));
            int shiftsize = Shifts.size();
            tu.clickOnAlloptionIterator(Shifts);
            Click(shiftpo.selectShift);
            tu.waitFor(2);
            if(shiftsize>2){
                Assert.assertTrue(shiftpo.selectShiftDropdown.getText().contains("All selected"), "Shift is selected");
            }
            atc.PassSteps("User is able to select multiple options for workgroup,channel and shift successfully");
            return true;
        }catch(Exception e){
            atc.FailSteps("User is unable to select multiple options");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public void selectDateRange(String fromyear,String frommonth,String fromdate,String toyear,String tomonth,String todate){
        atc.InfoSteps("Select from date");
        Click(newpo.fromDate);
        selectDate(fromyear,frommonth, fromdate);
        tu.waitFor(2);
        atc.InfoSteps("Select to date");
        Click(newpo.toDate);
        selectDate(toyear,tomonth, todate);
        tu.waitFor(2);
        atc.InfoSteps("Click on Show Reports");
        Click(newpo.btnShowReport);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.search,60);
        atc.PassSteps("Report is generated successfully");
    }

    public boolean testReportGeneration(String fromyear,String frommonth,String fromdate,String toyear,String tomonth,String todate){
        try{
            testSelectMultipleOptions();
            selectDateRange(fromyear,frommonth,fromdate,toyear,tomonth,todate);
            return true;
        }catch(Exception e){
            atc.FailSteps("The report is not generated");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testcolumnsDisplay() {
        try{
            tu.waitUntilVisible(findTaskPageobject.search,60);
            atc.InfoSteps("Task ID field is displayed");
            isDisplayed(shiftpo.headingtaskID);
            atc.InfoSteps("Creation Date field is displayed");
            isDisplayed(shiftpo.headingCreationDate);
            atc.InfoSteps("Channel field is displayed");
            isDisplayed(shiftpo.headingChannel);
            atc.InfoSteps("Shift Timings field is displayed");
            isDisplayed(shiftpo.headingShiftTimings);
            atc.InfoSteps("Shift field is displayed");
            isDisplayed(shiftpo.headingShift);
            atc.InfoSteps("Assignee field is displayed");
            isDisplayed(shiftpo.headingAssignee);
            atc.InfoSteps("Status field is displayed");
            isDisplayed(shiftpo.headingStatus);
            atc.PassSteps("All the columns are displayed successfully");
            return true;
        }catch(Exception e){
            atc.FailSteps("The columns are not displayed");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean reportGenerationBasedOnSelectedFilters(String workgroup,String wgname){
        String w = workgroup.substring(0,workgroup.indexOf("-")-1);
        atc.InfoSteps("Select workgroup");
        Click(newpo.selectWorkgroup);
        tu.waitFor(2);
        Click(newpo.selectAllWorkgroups);
        tu.waitFor(1);
        WebElement wg = getDriver().findElement(By.xpath("//label[contains(text(),'"+wgname+"')]"));
        TestUtility.scrollTo(wg,getDriver());
        Click(wg);
        tu.waitFor(2);
        Click(newpo.selectWorkgroup);
        atc.InfoSteps("Click on Show Reports");
        Click(newpo.btnShowReport);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.search,60);
        for(int i=1;i<=10 && i<=shiftpo.rows.size();i++) {
            WebElement task = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[" + i + "]/td[1]"));
            String taskId = task.getText();
            if(!(taskId.contains(w))){
                Assert.fail("Check the task :"+taskId);
            }
        }
        atc.PassSteps("The report is generated according to the selected filters");
        return true;
    }

    public boolean testDataInColumns(String workgroup,String wgname,String fromyear, String frommonth, String fromdate, String toyear, String tomonth, String todate) {
        try{
            String w = workgroup.substring(0,workgroup.indexOf("-")-1);
            testSelectMultipleOptions();
            selectDateRange(fromyear,frommonth,fromdate,toyear,tomonth,todate);
            tu.waitUntilVisible(findTaskPageobject.search,60);
            selectValueFromDropDown(shiftpo.searchResultdropdown, "100");
            for(int i=1;i<=10 && i<=shiftpo.rows.size();i++){
                WebElement task = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr["+i+"]/td[1]"));
                WebElement creationtime = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr["+i+"]/td[2]"));
                WebElement shiftTimes = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr["+i+"]/td[4]"));
                String c1=creationtime.getText();
                String[] c =c1.split(" ");
                String c2 = c[1]+" "+c[2];
                String d1=shiftTimes.getText();
                String[] tokens = d1.split("-");
                String t1 = tokens[0].substring(0, tokens[0].length()-1);
                String t2 = tokens[1].substring(1, tokens[1].length());
                SimpleDateFormat dateFormat = new SimpleDateFormat("hh:mm:ss a");
                Date inputDate = dateFormat.parse(c2);
                Date d2 =dateFormat.parse(t1);
                Date d3 =dateFormat.parse(t2);
                if (inputDate.after(d2) && inputDate.before(d3)) {
                    atc.InfoSteps("PASS");
                }
                else{
                    atc.FailSteps("Check the date for the task:"+task.getText()+" Created time :"+c1+" Shift time:"+d1);
                }
            }
            atc.PassSteps("Tasks are bucketed based on shifts");
            return true;
        }catch(Exception e){
            atc.FailSteps("The data in the columns is not displayed correctly");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testChannelDataInColumns(String workgroup,String wgname,String fromyear, String frommonth, String fromdate, String toyear, String tomonth, String todate) {
        try{
            String w = workgroup.substring(0,workgroup.indexOf("-")-1);
            testSelectMultipleOptions();
            tu.waitUntilVisible(findTaskPageobject.search,60);
            Input(findTaskPageobject.search, "Manual");
            selectValueFromDropDown(shiftpo.searchResultdropdown, "100");
            try{
                for(int i=1;i<=10 && i<=shiftpo.rows.size();i++){
                    WebElement task = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr["+i+"]/td[1]"));
                    WebElement channel = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr["+i+"]/td[3]"));

                    if (!(channel.getText().equalsIgnoreCase("Manual")) ){
                        atc.FailSteps("Check the channel for the task:"+task.getText()+" Channel :"+channel.getText());
                    }
                }
            }catch(Exception e){
                atc.InfoSteps("Currently no record found for the channel");
            }
            Input(findTaskPageobject.search, "Email");
            selectValueFromDropDown(shiftpo.searchResultdropdown, "100");
            try {
                for (int i = 1; i <= 10 && i <= shiftpo.rows.size(); i++) {
                    WebElement task = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[" + i + "]/td[1]"));
                    WebElement channel = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[" + i + "]/td[3]"));
                    if (!(channel.getText().equalsIgnoreCase("Email"))) {
                        atc.FailSteps("Check the channel for the task:" + task.getText() + " Channel :" + channel.getText());
                    }
                }
            }catch(Exception e){
                atc.InfoSteps("Currently no record found for the channel");
            }
            atc.PassSteps("Tasks are bucketed based on channels");
            return true;
        }catch(Exception e){
            atc.FailSteps("The data in the columns is not displayed correctly");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean reportGenerationForNewTask(String workgroup, String workgroupname) {
        try{
            String w = workgroup.substring(0,workgroup.indexOf("-")-1);
            Date date = new Date();
            String date1 = String.valueOf(date);
            String tokens[] = date1.split(" ");
            String day1 = tokens[2];
            String month = tokens[1];
            String year = tokens[5];
            String day;
            if(Integer.parseInt(day1)<10){
                day=day1.replaceAll("0","");
            }else{
                day=day1;
            }
            atc.InfoSteps("Select workgroup");
            Click(newpo.selectWorkgroup);
            tu.waitFor(2);
            Click(newpo.selectAllWorkgroups);
            tu.waitFor(1);
            WebElement wg = getDriver().findElement(By.xpath("//label[contains(text(),'"+workgroupname+"')]"));
            TestUtility.scrollTo(wg,getDriver());
            Click(wg);
            tu.waitFor(2);
            Click(newpo.selectWorkgroup);
            tu.waitFor(2);
            atc.InfoSteps("Select channel");
            Click(shiftpo.selectChannel);
            tu.waitFor(2);
            Click(shiftpo.selectAllChannels);
            tu.waitFor(1);
            WebElement manual = getDriver().findElement(By.xpath("//label[@for='Channel']//following-sibling::div//label[contains(text(),'Manual')]"));
            TestUtility.scrollTo(manual,getDriver());
            Click(manual);
            tu.waitFor(2);
            selectDateRange(year,month,day,year,month,day);
            tu.waitUntilVisible(findTaskPageobject.search,60);
            selectValueFromDropDown(shiftpo.searchResultdropdown, "100");
            atc.InfoSteps("Click on Show Reports");
            Click(newpo.btnShowReport);
            tu.waitFor(5);
            tu.waitUntilVisible(findTaskPageobject.search,60);
            for(int i=1;i<=10 && i<=shiftpo.rows.size();i++) {
                WebElement channelType = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[" + i + "]/td[3]"));
                String channel = channelType.getText();
                if(!(channel.contains("Manual"))){
                    Assert.fail("Check the channel");
                }
            }
            atc.PassSteps("The report is generated according to the selected filters");
            return true;
        }catch(Exception e){
            atc.FailSteps("The report is not generated according to the selected filters");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDataInColumnsForNewTask() {
        try{
            Input(shiftpo.txtSearch, TestUtility.getPropertyFileData("TaskID"));
            tu.waitUntilVisible(findTaskPageobject.searchResult,45);
            WebElement assignee = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[1]/td[6]"));
            String assigneeUser = assignee.getText();
            if(assigneeUser.equalsIgnoreCase(TestUtility.getPropertyFileData("Assignee"))) {
                atc.PassSteps("The newly created task is added successfully");
            }else{
                Assert.fail("Check the assignee for the task:"+TestUtility.getPropertyFileData("TaskID"));
            }
            return true;
        }catch(Exception e){
            atc.FailSteps("The data in the columns is not displayed correctly");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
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

    public void getTaskCreatedByDataImport(String workgroupname,String clientID,String year,String month,String date,String filename) {
        FindTasksComponent ftc= new FindTasksComponent(getDriver(),extentTest);
        ftc.advancedSearch();
        tu.waitFor(2);
        atc.InfoSteps("If Task Attribute is not expanded, click on expand");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild,driver);
        tu.mousehoverwithElement(findTaskPageobject.btnExpandTaskAttribute);
        Click(findTaskPageobject.btnExpandTaskAttribute);
        tu.waitUntilVisible(findTaskPageobject.textbyText,30);
        atc.InfoSteps("Click on created by dropdown");
        Click(findTaskPageobject.btnCreatedBy);
        tu.waitUntilVisible(findTaskPageobject.textCreatedBySearch,30);
        atc.PassSteps("Created Users List has been displayed");
        atc.InfoSteps("Enter Username");
        Input(findTaskPageobject.textCreatedBySearch,"Adminstrator SIT Account");
        tu.waitFor(2);
        WebElement user=getDriver().findElement(By.xpath("//h4[contains(text(),'Created By')]/./../..//tr//span[contains(text(),'Adminstrator SIT Account')]"));
        Click(user);
        tu.waitFor(3);
        atc.InfoSteps("Click on collapse icon");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild,driver);
        tu.mousehoverwithElement(findTaskPageobject.btnCollapseTaskAttribute);
        Click(findTaskPageobject.btnCollapseTaskAttribute);
        tu.waitFor(2);
        atc.InfoSteps("If Build Filter is not expanded, click on expand");
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild, driver);
        tu.mousehoverwithElement(findTaskPageobject.btnExpandBuild);
        Click(findTaskPageobject.btnExpandBuild);
        tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
        atc.InfoSteps("If Task Attribute is not expanded, click on expand");
        try {
            Click(findTaskPageobject.btnExpandTaskAttribute);
            tu.waitFor(5);
            tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
        }catch(Exception e){
            Click(findTaskPageobject.btnExpandTaskAttribute);
        }
        tu.waitUntilVisible(findTaskPageobject.textbyText, 30);
        atc.InfoSteps("Select a workgroup");
        Click(findTaskPageobject.dropdownWorkgroup);
        WebElement selectWG = getDriver().findElement(By.xpath("(//label[contains(text(),'"+workgroupname+"')])[1]"));
        TestUtility.scrollTo(selectWG,driver);
        Click(selectWG);
        tu.waitFor(3);
        Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitFor(3);
        Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitFor(3);
        atc.InfoSteps("Click on collapse icon");
        TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
        Click(findTaskPageobject.btnCollapseTaskAttribute);
        tu.waitFor(2);
        atc.InfoSteps("Enter Client ID");
        Input(findTaskPageobject.textClientID,clientID);
        atc.InfoSteps("Click on collapse icon");
        tu.waitFor(2);
        Click(findTaskPageobject.btnCollapseBuild);
        tu.waitUntilVisible(findTaskPageobject.btnSearch,30);
        tu.waitFor(3);
        tu.waitFor(2);
        atc.InfoSteps("If Date field is not expanded, click on expand");
        Click(findTaskPageobject.btnExpandDate);
        tu.waitUntilVisible(findTaskPageobject.createdFrom,30);
        atc.InfoSteps("Click on created from");
        Click(findTaskPageobject.createdFrom);
        selectDate(year,month,date);
        Click(findTaskPageobject.btnAdvancedSearch);
        tu.waitFor(2);
        Click(findTaskPageobject.btnAdvancedSearch);
        getTodaysDate();
        atc.InfoSteps("Click on created to");
        Click(findTaskPageobject.createdTo);
        selectDate(curyear,curmonth,curday);
        TestUtility.scrollTo(findTaskPageobject.btnExpandBuild,driver);
        tu.mousehoverwithElement(findTaskPageobject.btnCollapseDate);
        Click(findTaskPageobject.btnCollapseDate);
        tu.waitFor(2);
        tu.waitUntilVisible(findTaskPageobject.btnSearch,30);
        atc.InfoSteps("Click on Search");
        Click(findTaskPageobject.btnSearch);
        tu.waitFor(2);
        Click(findTaskPageobject.btnAdvancedSearch);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown,"10");
        tu.waitFor(5);
        try{
            getFirstTask();
        }catch(Exception e){
            createTaskThroughDataImport(filename);
            getTaskCreatedByDataImport(workgroupname,clientID,year,month,date,filename);
        }
    }

    public boolean testvalidUpload(String filename){
        try {
            tu.waitFor(3);
            atc.InfoSteps("Click on Data Import");
            Click(importPageobject.menuDataImport);
            tu.waitFor(2);
            tu.waitUntilVisible(importPageobject.headingDataImport, 30);
            Click(importPageobject.selectWorkgroup);
            Click(importPageobject.workGrpAIEmail);
            tu.waitFor(2);
            atc.InfoSteps("Upload CSV file");
            TestUtility.fileUpload(importPageobject.btnDataImportFile,filename);
            tu.waitFor(2);
            Click(importPageobject.btnUpload);
            tu.waitFor(25);
            tu.handlingAlert("File Uploaded successfully.");
            return true;
        }catch(Exception e){
            atc.FailSteps("File is not uploaded");
            Assert.fail(e.getMessage()+"/n"+e.getStackTrace());
            return false;
        }
    }

    public void validateFileStatus(){
        String actual = importPageobject.statusInTable.getText();
        String expect = "Processed";
        Assert.assertEquals(actual,expect, "Status is incorrect");
    }

    public void createTaskThroughDataImport(String filename){
        testvalidUpload(filename);
        tu.waitFor(200);
        Click(dashboardPageobject.lnkFindTasks);
        tu.waitFor(2);
        atc.InfoSteps("Click on Data Import");
        Click(importPageobject.menuDataImport);
        tu.waitFor(2);
        validateFileStatus();
    }

    public boolean reportGenerationForDataImportTask(String workgroupname,String year, String frommonth, String fromdate) {
        try{
            atc.InfoSteps("Select workgroup");
            Click(newpo.selectWorkgroup);
            tu.waitFor(2);
            Click(newpo.selectAllWorkgroups);
            tu.waitFor(1);
            WebElement wg = getDriver().findElement(By.xpath("//label[contains(text(),'"+workgroupname+"')]"));
            TestUtility.scrollTo(wg,getDriver());
            Click(wg);
            tu.waitFor(2);
            Click(newpo.selectWorkgroup);
            tu.waitFor(2);
            getTodaysDate();
            selectDateRange(year,frommonth,fromdate,curyear,curmonth,curday);
            tu.waitUntilVisible(findTaskPageobject.search,60);
            Input(findTaskPageobject.search,TestUtility.getPropertyFileData("FirstTask"));
            tu.waitFor(3);
            WebElement task = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[1]/td[1]"));
            String id = task.getText();
            if(!(id.contains(TestUtility.getPropertyFileData("FirstTask")))){
                Assert.fail("Check the task");
            }
            atc.PassSteps("The report is generated according to the selected filters");
            return true;
        }catch(Exception e){
            atc.FailSteps("The report is not generated according to the selected filters");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean reportGenerationForEmailTask(String fromyear, String frommonth, String fromdate, String toyear, String tomonth, String todate) {
        try{
            Date date = new Date();
            String date1 = String.valueOf(date);
            String tokens[] = date1.split(" ");
            String day1 = tokens[2];
            String month = tokens[1];
            String year = tokens[5];
            String day;
            if(Integer.parseInt(day1)<10){
                day=day1.replaceAll("0","");
            }else{
                day=day1;
            }
            atc.InfoSteps("Select channel");
            Click(shiftpo.selectChannel);
            tu.waitFor(2);
            Click(shiftpo.selectAllChannels);
            tu.waitFor(1);
            WebElement email = getDriver().findElement(By.xpath("//label[@for='Channel']//following-sibling::div//label[contains(text(),'Email')]"));
            TestUtility.scrollTo(email,getDriver());
            Click(email);
            tu.waitFor(2);
            selectDateRange(fromyear,frommonth,fromdate,year,month,day);
            tu.waitUntilVisible(findTaskPageobject.search,60);
            selectValueFromDropDown(shiftpo.searchResultdropdown, "100");
            atc.InfoSteps("Click on Show Reports");
            Click(newpo.btnShowReport);
            tu.waitFor(5);
            tu.waitUntilVisible(findTaskPageobject.search,60);
            for(int i=1;i<=10 && i<=shiftpo.rows.size();i++) {
                WebElement channelType = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[" + i + "]/td[3]"));
                String channel = channelType.getText();
                if(!(channel.contains("Email"))){
                    Assert.fail("Check the channel");
                }
            }
            atc.PassSteps("The report is generated according to the selected filters");
            return true;
        }catch(Exception e){
            atc.FailSteps("The report is not generated according to the selected filters");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDataInColumnsForTask() {
        try{
            String[]  id = new String[100];
            String[]  assigneeName = new String[100];
            for(int i=1;i<=10 && i<=shiftpo.rows.size();i++) {
                WebElement taskId = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[" + i + "]/td[1]"));
                WebElement assignee = getDriver().findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tbody//tr[" + i + "]/td[6]"));
                id[i-1]=taskId.getText();
                assigneeName[i-1]=assignee.getText();
            }
            int idSize =shiftpo.rows.size();
            System.out.println(idSize);
            navigateToFindTasks();
            for(int i=0;i<=10 && i<idSize;i++) {
                try {
                    searchFirstTask(id[i]);
                    WebElement assigned = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody//tr[1]//td[12]"));
                    if (!(assigned.getText().contains(assigneeName[i]))) {
                        Assert.fail("Check the assignee for the task:" + id[i]);
                    }
                }catch(Exception e){
                    tu.waitUntilVisible(findTaskPageobject.textNoRecord,10);
                    atc.InfoSteps("Currently no record available for the task id:"+id[i]);
                }
            }
            atc.PassSteps("The data related to tasks is displayed successfully");
            return true;
        }catch(Exception e){
            atc.FailSteps("The data in the columns is not displayed correctly");
            Assert.fail(e.getMessage() + "/n" + e.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testDownloadFile() {
        try{
            selectValueFromDropDown(shiftpo.searchResultdropdown, "100");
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
}