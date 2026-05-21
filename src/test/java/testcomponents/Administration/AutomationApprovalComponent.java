package testcomponents.Administration;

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
import pageobject.Administration.ManageApprovalMatrixPageObjects;
import pageobject.LoginPageObject;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Log4j2
public class AutomationApprovalComponent extends SeleniumWebActionManager implements ITestComponent {

    public static LoginPageObject loginPageobject;
    public static DashBoardPageObject dashboardPageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static ManageApprovalMatrixPageObjects approvalPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static CreatePageObject createPageobject;
    public static ITestResultManager testResultManager;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    ApplicationTestComponents atc = new ApplicationTestComponents();
    WebDriver driver;

    public AutomationApprovalComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        loginPageobject = new LoginPageObject(driver);
        dashboardPageobject = new DashBoardPageObject(driver);
        approvalPageobject = new ManageApprovalMatrixPageObjects(driver);
        findTaskPageobject = new FindTasksPageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        createPageobject = new CreatePageObject(driver);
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
        atc.PassSteps("User is on Home page");
        atc.InfoSteps("Click on My Tasks");
        Click(dashboardPageobject.lnkMyTasks);
        tu.waitUntilClickable(dashboardPageobject.lnkFindTasks, 10);
        atc.InfoSteps("Click on Find Tasks");
        Click(dashboardPageobject.lnkFindTasks);
        tu.waitFor(5);
        tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe, 30);
        atc.PassSteps("User is on Find Tasks Screen");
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
        tu.validateElement(element);
        extentTest.log(Status.INFO, label + " is displayed");
        Allure.step(label + " is displayed");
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
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tr[@role='row']"));
        List<WebElement> headercolumn = driver.findElements(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//th"));
        System.out.println(rows.size());
        System.out.println(headercolumn.size());
        int s = rows.size();
        for (int i = 1; i < s; i++) {
            String header = null;
            Map<String, String> rowData = new LinkedHashMap<String, String>();
            for (int j = 1; j <= headercolumn.size(); j++) {
                header = driver.findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//th[" + j + "]")).getText();
                String value = "";
                WebElement columcell = driver.findElement(By.xpath("//table[@id='ShiftwiseTicketVolumeTable']//tr[@role='row'][" + i + "]/td[" + j + "]"));
                value = columcell.getText();
                if (value.contains("&")) {
                    value = value.replaceAll("&", "&amp;");
                }
                if (value.contains(" - 5:59:59")) {
                    value = value.replaceAll(" - 5:59:59", " -  5:59:59");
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

    public boolean navigateToManageApprovalMatrix() {
        try {
            getDriver().navigate().refresh();
            TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
            tu.waitUntilVisible(dashboardPageobject.lnkMyTasks, 80);
            tu.waitFor(2);
            tu.waitFor(2);
            tu.waitUntilVisible(approvalPageobject.lnkAdministration, 30);
            tu.waitFor(2);
            atc.InfoSteps("Click on Administration");
            try {
                Click(approvalPageobject.lnkAdministration);
            } catch (Exception e) {
                Click(approvalPageobject.lnkAdministration);
            }
            tu.waitUntilVisible(approvalPageobject.lnkManageApprovalMatrix, 10);
            atc.PassSteps("Manage Approval Matrix link is displayed successfully");
            atc.InfoSteps("Click on Manage Approval Matrix");
            Click(approvalPageobject.lnkManageApprovalMatrix);
            tu.waitUntilVisible(approvalPageobject.headingManageApprovalMatrix, 20);
            atc.PassSteps("User is on Manage Approval Matrix screen");
            return true;
        } catch (Exception e) {
            atc.FailSteps("Manage Approval Matrix link is not displayed");
            Assert.fail();
            return false;
        }

    }

    public void validateContents() {
        elementDisplay(approvalPageobject.wgname, "Workgroup name");
        elementDisplay(approvalPageobject.headingApprovalEmail1Level1, "Approval Email1 Level 1");
        elementDisplay(approvalPageobject.headingApprovalEmail2Level1, "Approval Email2 Level 1");
        elementDisplay(approvalPageobject.headingApprovalEmail3Level1, "Approval Email3 Level 1");
        elementDisplay(approvalPageobject.headingApprovalEmail1Level2, "Approval Email1 Level 2");
        elementDisplay(approvalPageobject.headingApprovalEmail2Level2, "Approval Email2 Level 2");
        elementDisplay(approvalPageobject.headingApprovalEmail3Level2, "Approval Email3 Level 2");
        elementDisplay(approvalPageobject.headingApprovalEmail1Level3, "Approval Email1 Level 3");
        elementDisplay(approvalPageobject.headingApprovalEmail2Level3, "Approval Email2 Level 3");
        elementDisplay(approvalPageobject.headingApprovalEmail3Level3, "Approval Email3 Level 3");
        elementDisplay(approvalPageobject.headingMandatoryApprover1Level1, "Mandatory Level 1 Approver 1");
        elementDisplay(approvalPageobject.headingMandatoryApprover2Level1, "Mandatory Level 1 Approver 2");
        elementDisplay(approvalPageobject.headingMandatoryApprover3Level1, "Mandatory Level 1 Approver 3");
        elementDisplay(approvalPageobject.headingMandatoryApprover1Level2, "Mandatory Level 2 Approver 1");
        elementDisplay(approvalPageobject.headingMandatoryApprover2Level2, "Mandatory Level 2 Approver 2");
        elementDisplay(approvalPageobject.headingMandatoryApprover3Level2, "Mandatory Level 2 Approver 3");
        elementDisplay(approvalPageobject.headingMandatoryApprover1Level3, "Mandatory Level 3 Approver 1");
        elementDisplay(approvalPageobject.headingMandatoryApprover2Level3, "Mandatory Level 3 Approver 2");
        elementDisplay(approvalPageobject.headingMandatoryApprover3Level3, "Mandatory Level 3 Approver 3");
        elementDisplay(approvalPageobject.actions, "Actions");
        atc.PassSteps("All the columns are displayed successfully");
    }

    public void addLevel1Details(String workgroup, String approver1, String approver2, String approver3) {
        atc.InfoSteps("Click on Add Approval Matrix");
        Click(approvalPageobject.addAutoApproval);
        tu.waitUntilVisible(approvalPageobject.workgroup, 20);
        atc.InfoSteps("Select Workgroup");
        selectValueFromDropDown(approvalPageobject.workgroup, workgroup);
        atc.InfoSteps("Enter approver 1 of level 1");
        Input(approvalPageobject.approvalEmail1Level1, approver1);
        atc.InfoSteps("Check the mandatory checkbox for approver 1 of level 1");
        Click(approvalPageobject.approvalCheckBox1Level1);
        atc.InfoSteps("Enter approver 2 of level 1");
        Input(approvalPageobject.approvalEmail2Level1, approver2);
        atc.InfoSteps("Check the mandatory checkbox for approver 2 of level 1");
        Click(approvalPageobject.approvalCheckBox2Level1);
        atc.InfoSteps("Enter approver 3 of level 1");
        Input(approvalPageobject.approvalEmail3Level1, approver3);
        atc.InfoSteps("Check the mandatory checkbox for approver 3 of level 1");
        Click(approvalPageobject.approvalCheckBox3Level1);
    }

    public void addLevel2Details(String workgroup, String approver1, String approver2, String approver3) {
        atc.InfoSteps("Click on Level 2");
        Click(approvalPageobject.showLevel2);
        atc.InfoSteps("Enter approver 1 of level 2");
        Input(approvalPageobject.approvalEmail1Level2, approver1);
        atc.InfoSteps("Check the mandatory checkbox for approver 1 of level 2");
        Click(approvalPageobject.approvalCheckBox1Level2);
        atc.InfoSteps("Enter approver 2 of level 2");
        Input(approvalPageobject.approvalEmail2Level2, approver2);
        atc.InfoSteps("Check the mandatory checkbox for approver 2 of level 2");
        Click(approvalPageobject.approvalCheckBox2Level2);
        atc.InfoSteps("Enter approver 3 of level 2");
        Input(approvalPageobject.approvalEmail3Level2, approver3);
        atc.InfoSteps("Check the mandatory checkbox for approver 3 of level 2");
        Click(approvalPageobject.approvalCheckBox3Level2);
    }

    public void addLevel3Details(String workgroup, String approver1, String approver2, String approver3) {
        atc.InfoSteps("Click on Level 3");
        Click(approvalPageobject.showLevel3);
        atc.InfoSteps("Enter approver 1 of Level 3");
        Input(approvalPageobject.approvalEmail1Level3, approver1);
        atc.InfoSteps("Check the mandatory checkbox for approver 1 of Level 3");
        Click(approvalPageobject.approvalCheckBox1Level3);
        atc.InfoSteps("Enter approver 2 of Level 3");
        Input(approvalPageobject.approvalEmail2Level3, approver2);
        atc.InfoSteps("Check the mandatory checkbox for approver 2 of Level 3");
        Click(approvalPageobject.approvalCheckBox2Level3);
        atc.InfoSteps("Enter approver 3 of Level 3");
        Input(approvalPageobject.approvalEmail3Level3, approver3);
        atc.InfoSteps("Check the mandatory checkbox for approver 3 of Level 3");
        Click(approvalPageobject.approvalCheckBox3Level3);
    }

    public boolean addL1Approval(String workgroup, String approver1, String approver2, String approver3, String msg, String del) {
        try {
            Input(approvalPageobject.search, approver1);
            try {
                tu.waitUntilVisible(approvalPageobject.searchResult, 10);
                clickOnIcon(approvalPageobject.btnDelete);
                tu.handlingAlert(del);
            } catch (Exception ex) {
            }
            tu.waitFor(3);
            addLevel1Details(workgroup, approver1, approver2, approver3);
            TestUtility.scrollTo(approvalPageobject.btnCreate, driver);
            tu.waitFor(5);
            atc.InfoSteps("Click on create");
            Click(approvalPageobject.btnCreate);
            tu.waitFor(5);
            tu.handlingAlert(msg);
            tu.waitFor(5);
            Input(approvalPageobject.search, approver1);
            atc.PassSteps("Approver Matrix added successfully");
            return isDisplayed(approvalPageobject.searchResult);
        } catch (Exception e) {
            atc.FailSteps("User is unable to add the approvers of level 1");
            Assert.fail(e.getMessage());
            return false;
        }
    }

    public boolean addL12Approval(String workgroup, String approver1, String approver2, String approver3, String msg, String del) {
        try {
            Input(approvalPageobject.search, approver1);
            try {
                tu.waitUntilVisible(approvalPageobject.searchResult, 10);
                clickOnIcon(approvalPageobject.btnDelete);
                tu.handlingAlert(del);
            } catch (Exception ex) {

            }
            tu.waitFor(3);
            addLevel1Details(workgroup, approver1, approver2, approver3);
            addLevel2Details(workgroup, approver1, approver2, approver3);
            TestUtility.scrollTo(approvalPageobject.btnCreate, driver);
            tu.waitFor(5);
            atc.InfoSteps("Click on create");
            Click(approvalPageobject.btnCreate);
            tu.waitFor(5);
            tu.handlingAlert(msg);
            tu.waitFor(5);
            Input(approvalPageobject.search, approver1);
            atc.PassSteps("Approver matrix added successfully");
            return isDisplayed(approvalPageobject.searchResult);
        } catch (Exception e) {
            atc.FailSteps("User is unable to add the approvers of level 1 and 2");
            Assert.fail(e.getMessage());
            return false;
        }
    }

    public boolean addL123Approval(String workgroup, String approver1, String approver2, String approver3, String msg, String del) {
        try {
            Input(approvalPageobject.search, approver1);
            try {
                tu.waitUntilVisible(approvalPageobject.searchResult, 10);
                clickOnIcon(approvalPageobject.btnDelete);
                tu.handlingAlert(del);
            } catch (Exception ex) {
            }
            tu.waitFor(3);
            addLevel1Details(workgroup, approver1, approver2, approver3);
            addLevel2Details(workgroup, approver1, approver2, approver3);
            addLevel3Details(workgroup, approver1, approver2, approver3);
            TestUtility.scrollTo(approvalPageobject.btnCreate, driver);
            tu.waitFor(5);
            atc.InfoSteps("Click on create");
            Click(approvalPageobject.btnCreate);
            tu.waitFor(5);
            tu.handlingAlert(msg);
            tu.waitFor(5);
            Input(approvalPageobject.search, approver1);
            atc.PassSteps("Approver added successfully");
            return isDisplayed(approvalPageobject.searchResult);
        } catch (Exception e) {
            atc.FailSteps("User is unable to add the approvers of level 1,2 and 3");
            Assert.fail(e.getMessage());
            return false;
        }
    }

    public void editApprovalMatrix(String approver1, String approver2, String approver3, String msgEdit) {
        Input(approvalPageobject.search, approver1);
        atc.InfoSteps("Click on Edit ");
        Click(approvalPageobject.btnEdit);
        tu.waitUntilVisible(approvalPageobject.approvalEmail2Level1, 20);
        atc.InfoSteps("Edit approver 2 of level 1");
        Input(approvalPageobject.approvalEmail2Level1, approver2);
        atc.InfoSteps("UnCheck the mandatory checkbox for approver 2 of level 1");
        Click(approvalPageobject.approvalCheckBox2Level1);
        atc.InfoSteps("Edit approver 3 of level 1");
        Input(approvalPageobject.approvalEmail3Level1, approver3);
        TestUtility.scrollTo(approvalPageobject.btnUpdate, driver);
        tu.waitFor(3);
        atc.InfoSteps("Click on update");
        Click(approvalPageobject.btnUpdate);
        tu.waitFor(2);
        tu.handlingAlert(msgEdit);
        tu.waitUntilVisible(approvalPageobject.addAutoApproval, 30);
        atc.PassSteps("User is able to edit the fields");
    }

    public void verifyUpdatedDetails(String approver1, String approver2, String approver3) {
        tu.waitUntilVisible(approvalPageobject.addAutoApproval, 30);
        atc.InfoSteps("User is on Manage Approval Matrix screen");
        Input(approvalPageobject.search, approver1);
        atc.InfoSteps("Check edited details");
        if (approvalPageobject.getApprover3Level1.getText().contains(approver2) && approvalPageobject.getApprover2Level1.getText().contains(approver3)) {
            atc.PassSteps("Edited details are displayed");
        } else {
            Assert.fail("Check the details are edited or not");
        }
    }

    public boolean createMatrixWithTwoMandatoryApprovers(String workgroup, String approver1, String approver2, String approver3, String msg, String msgDelete) {
        try {
            Input(approvalPageobject.search, approver1);
            try {
                tu.waitUntilVisible(approvalPageobject.searchResult, 10);
                clickOnIcon(approvalPageobject.btnDelete);
                tu.handlingAlert(msgDelete);
            } catch (Exception ex) {
            }
            tu.waitFor(3);
            addLevel1Details(workgroup, approver1, approver2, approver3);
            atc.InfoSteps("UnCheck the mandatory checkbox for approver 3 of level 1");
            Click(approvalPageobject.approvalCheckBox3Level1);
            addLevel2Details(workgroup, approver1, approver2, approver3);
            atc.InfoSteps("UnCheck the mandatory checkbox for approver 3 of level 2");
            Click(approvalPageobject.approvalCheckBox3Level2);
            addLevel3Details(workgroup, approver1, approver2, approver3);
            atc.InfoSteps("UnCheck the mandatory checkbox for approver 3 of level 3");
            Click(approvalPageobject.approvalCheckBox3Level3);
            TestUtility.scrollTo(approvalPageobject.btnCreate, driver);
            tu.waitFor(5);
            atc.InfoSteps("Click on create");
            Click(approvalPageobject.btnCreate);
            tu.waitFor(5);
            tu.handlingAlert(msg);
            tu.waitFor(5);
            Input(approvalPageobject.search, approver1);
            atc.PassSteps("Approver added successfully");
            List<WebElement> txtNo = getDriver().findElements(By.xpath("//tbody/tr[1]/td/span[text()='No']"));
            if (txtNo.size() != 3) {
                Assert.fail("Check the number of mandatory approvers");
            }
            return isDisplayed(approvalPageobject.searchResult);
        } catch (Exception e) {
            atc.FailSteps("User is unable to create matrix with 2 mandatory approvers");
            Assert.fail(e.getMessage());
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
        } catch (Exception e) {
            try {
                task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskId + "')]"));
                tu.waitFor(5);
            } catch (Exception ex) {
            }
        }
        elementDisplay(task, "Searched Task:" + taskId);
    }

    public void openTask() {
        try {
            searchFirstTask(TestUtility.getPropertyFileData("emailTask"));
        } catch (Exception e) {
            try {
                searchFirstTask(TestUtility.getPropertyFileData("emailTask"));
            } catch (Exception ec) {

            }
        }
        TestUtility.setPropertyFileData("TaskID", TestUtility.getPropertyFileData("emailTask"));
        tu.waitFor(10);
        WebElement task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + TestUtility.getPropertyFileData("TaskID") + "')]"));
        tu.waitFor(5);
        try {
            Click(task);
        } catch (Exception e) {
            tu.waitFor(5);
            Click(task);
            try {
                tu.waitFor(5);
                Click(task);
            } catch (Exception ex) {

            }
        }
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 45);
        atc.PassSteps("User successfully opened the Task :" + TestUtility.getPropertyFileData("TaskID"));
    }

    public void getRequiredTask() {
        navigateToFindTasks();
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitUntilVisible(findTaskPageobject.taskCounts, 80);
        tu.waitFor(5);
        Input(findTaskPageobject.search, "AIE");
        tu.waitFor(5);
        WebElement wg = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]/td[@class=' Task']/a[contains(text(),'AIE')]"));
        tu.waitUntilVisible(wg, 45);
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
        try {
            searchFirstTask(TestUtility.getPropertyFileData("task"));
        } catch (Exception e) {
            try {
                searchFirstTask(TestUtility.getPropertyFileData("task"));
            } catch (Exception ex) {

            }
        }
        tu.waitFor(5);
        WebElement task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + TestUtility.getPropertyFileData("task") + "')]"));
        tu.waitFor(8);
        try {
            Click(task);
        } catch (Exception e) {
            tu.waitFor(5);
            clickOnIcon(task);
            try {
                Click(task);
            } catch (Exception ec) {
                tu.waitFor(5);
            }
        }
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
        atc.PassSteps("User successfully navigated to Task summary screen");
    }

    static String taskid;

    public boolean testCreateNewTask() {

        atc.InfoSteps("Validate creation of task");
        driver.navigate().refresh();
        tu.waitFor(10);
        try {
            clickOnIcon(dashboardPageobject.lnkMyTasks);
        } catch (Exception e) {

        }
        dashboardPageobject.lnkCreateTask.click();
        tu.waitFor(5);
        tu.waitUntilVisible(createPageobject.elementWorkgroup, 15);
        createPageobject.elementWorkgroup.click();
        tu.waitFor(1);
        WebElement selectWorkgroup = getDriver().findElement(By.xpath("//label[contains(text(),'AIE - AI Email Extraction')]"));
        extentTest.log(Status.INFO, "Select  Workgroup");
        Allure.step("Select  Workgroup");
        log.info("Select  Workgroup");
        Click(selectWorkgroup);
        tu.waitFor(5);
        createPageobject.taskType.click();
        tu.optionIterator(createPageobject.taskTypes, "Others");
        createPageobject.summary.sendKeys("summary");
        createPageobject.description.sendKeys("desc");
        tu.clickOnJS(createPageobject.btnCreateTask);
        tu.waitFor(5);
        taskid = taskSummaryPageobject.taskId.getText();
        System.out.println(taskid);
        Assert.assertTrue(taskid.contains("AIE-00"), "Taskid is not created");
        return true;
    }

    public boolean validateApprovalTriggerField() {
        try {
            atc.InfoSteps("Check if the approval trigger fields is blank or not");
            tu.waitUntilVisible(taskSummaryPageobject.txtApprovalTrigger, 10);
            Assert.fail("Approval Trigger field is not blank:" + taskSummaryPageobject.txtApprovalTrigger.getText());
            return false;
        } catch (Exception e) {
            atc.PassSteps("Approval Trigger Field is blank");
            return true;
        }
    }

    public boolean editTask() {
        try {
            tu.waitUntilVisible(taskSummaryPageobject.btnEditTask, 45);
            atc.InfoSteps("Click on Edit Task");
            Click(taskSummaryPageobject.btnEditTask);
            tu.waitFor(3);
            try {
                String timetracking = "Time tracking is started!";
                tu.handlingAlert(timetracking);
            } catch (Exception e) {
            }
            tu.waitFor(3);
            tu.waitFor(3);
            tu.waitUntilVisible(taskSummaryPageobject.btnUpdate, 30);
            atc.PassSteps("Task is opened in edit mode");
            return true;
        } catch (Exception e) {
            atc.FailSteps("Unable to open the task in edit mode");
            Assert.fail();
            return false;
        }
    }

    public void validateApprovalTriggerdropdown() {
        atc.InfoSteps("Check if the Level 1 Initiated option is displayed in dropdown ");
        Select selectControl = new Select(taskSummaryPageobject.selectApprovalTrigger);
        List<WebElement> statusOptions = selectControl.getOptions();
        System.out.println(statusOptions.size());
        for (WebElement statusOption : statusOptions) {
            atc.InfoSteps(statusOption.getText());
            if (statusOption.getText().contains("Level 1")) {
                atc.PassSteps("Level 1 Initiated option is displayed in dropdown");
            }
        }
        if (statusOptions.size() < 2) {
            Assert.fail("Check the dropdown");
        }
    }

    public void verifyApprovalTriggerSelected(String approval, String msg) {
        atc.InfoSteps("Select the approval");
        selectValueFromDropDown(taskSummaryPageobject.selectApprovalTrigger, approval);
        tu.waitFor(2);
        TestUtility.scrollTo(taskSummaryPageobject.btnUpdate, getDriver());
        tu.waitFor(8);
        atc.InfoSteps("Click on Update");
        Click(taskSummaryPageobject.btnUpdate);
        atc.InfoSteps("Check for the alert pop up");
        tu.waitFor(4);
        tu.handlingAlert(msg);
        extentTest.log(Status.PASS, "Task Edited successfully");
        Allure.step("Task Edited successfully", io.qameta.allure.model.Status.PASSED);
        log.info("Task Edited successfully");
        tu.waitUntilVisible(taskSummaryPageobject.txtApprovalTrigger, 30);
    }
}