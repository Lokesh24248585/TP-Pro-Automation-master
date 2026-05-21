package testcomponents.MyTasks;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.testng.Assert;
import pageobject.MyTasks.*;
import testcomponents.ApplicationTestComponents;

import java.io.File;
import java.util.List;

@Log4j2
public class AddContactComponent<TaskSummaryPageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static AddContactPageObject contactPageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static ITestResultManager testResultManager;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public AddContactComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        findTaskPageobject = new FindTasksPageObject(driver);
        contactPageobject = new AddContactPageObject(driver);
        this.extentTest = extentTest;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.taskSummaryPageobject = (TaskSummaryPageObject) pageobject;
    }

    public static boolean status = true;

    public void elementDisplay(WebElement element, String label) {
        tu.validateElement(element);
        extentTest.log(Status.PASS, label + " field is displayed");
        Allure.step(label + " field is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " field is displayed");
    }

    public void validateDataValue(WebElement element, String text, String label) {
        tu.validateNotEquals(element.getAttribute("value"), text, label + " data is not same");
        extentTest.log(Status.PASS, "Summary :" + element.getAttribute("value"));
        Allure.step("Summary :" + element.getAttribute("value"), io.qameta.allure.model.Status.PASSED);
        log.info("Summary :" + element.getAttribute("value"));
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

    public void navigateToMasterContact() {
        getDriver().navigate().refresh();
        TestUtility.scrollTo(contactPageobject.contactManagement, driver);
        tu.waitUntilClickable(contactPageobject.contactManagement, 80);
        tu.waitFor(5);
        try {
            atc.InfoSteps("Click on Contact Management");
            Click(contactPageobject.contactManagement);
        } catch (Exception e) {

        }

       /* atc.InfoSteps("Click on Contact management");
        Click(contactPageobject.menuContactManagement);*/
       /* atc.InfoSteps("Click on Master Contact List");
        Click(contactPageobject.menuAddMasterContact);*/
        try {
            isDisplayed(contactPageobject.masterContactList);
            tu.waitFor(5);
            atc.InfoSteps("Click on Master Contact List");
            Click(contactPageobject.masterContactList);
        } catch (Exception e) {
            //Click(contactPageobject.menuAddContact);
            tu.waitFor(5);
            Click(contactPageobject.masterContactList);
        }
        tu.waitUntilVisible(contactPageobject.headingMasterContact, 30);
    }

    public boolean createMasterContact(String suffix, String firstName, String middleName, String lastName, String company, String workgroup,
                                       String email, String businessPhone, String businessFax, String homePhone, String mobile, String msg, String msgDelete) {
        try {
            String addcontactWG = workgroup;
            TestUtility.setPropertyFileData("addContactWG", addcontactWG);
            navigateToMasterContact();
            try {
                WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + email + "')]/./..//a[@id='btnDelCancel']"));
                Click(delete);
                tu.handlingAlert(msgDelete);
                tu.waitFor(5);
                navigateToMasterContact();
            } catch (Exception e) {
            }
            atc.InfoSteps("Click on Add Master Contact");
            Click(contactPageobject.btnAddMasterContact);
            tu.waitFor(2);
            TestUtility.scrollTo(contactPageobject.headingAddContact, driver);
            tu.waitFor(2);
            atc.InfoSteps("Select suffix");
            selectValueFromDropDown(contactPageobject.dropdownSuffix, suffix);
            atc.InfoSteps("Enter First Name");
            Input(contactPageobject.firstName, firstName);
            atc.InfoSteps("Enter middle name");
            Input(contactPageobject.middleName, middleName);
            atc.InfoSteps("Enter last name");
            Input(contactPageobject.lastName, lastName);
            atc.InfoSteps("Enter Company");
            Input(contactPageobject.company, company);
            atc.InfoSteps("Select workgroup");
            selectValueFromDropDown(contactPageobject.workgroup, workgroup);
            atc.InfoSteps("Enter Email");
            Input(contactPageobject.email, email);
            atc.InfoSteps("Enter Business Phone");
            Input(contactPageobject.businessPhone, businessPhone);
            atc.InfoSteps("Enter Business Fax");
            Input(contactPageobject.businessFax, businessFax);
            atc.InfoSteps("Enter Home Phone");
            Input(contactPageobject.homePhone, homePhone);
            atc.InfoSteps("Enter Mobile Number");
            Input(contactPageobject.mobile, mobile);
            tu.waitFor(2);
            atc.InfoSteps("Click on create");
            Click(contactPageobject.btnSubmit);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Master contact added successfully pop up message is displayed successfully");
            isDisplayed(contactPageobject.headingMasterContact);
            atc.PassSteps("User successfully navigated to Master Contact List screen");
            TestUtility.scrollTo(contactPageobject.headingMasterContact, driver);
            WebElement newEmail = getDriver().findElement(By.xpath("//td[contains(text(),'" + email + "')]"));
            isDisplayed(newEmail);
            atc.PassSteps("The created contact is displayed in the grid successfully");
            return isDisplayed(newEmail);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to create the master contact. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void goToEmail() {
        FindTasksComponent ftc = new FindTasksComponent(getDriver(), extentTest);
        ftc.testSearchByWorkGroupInFindTasksScreen(TestUtility.getPropertyFileData("addContactWG"));
        tu.waitFor(8);
        WebElement wg = getDriver().findElement(By.xpath("(//table[@id='TaskPicker']//tbody/tr[1]//td[contains(@class,'Task')]//a)[1]"));//(//table[@id='TaskPicker']//tbody/tr/td[@class=' Task']/a[contains(text(),'-')])[1]
        tu.waitUntilVisible(wg, 45);
        List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
        int rowcount = rows.size();
        System.out.println(rowcount);
        tu.waitFor(3);
       /* for (int i = 1; i < rowcount; i++) {
            WebElement tasks = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]"));
            WebElement hierarchy = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[4]"));
            if (tasks.getText().contains("-")) {
                if (!(hierarchy.getText().contains("-"))) {
                    WebElement getStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
                    if (!(getStatus.getText().equalsIgnoreCase("Closed"))) {
                        WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
                        TestUtility.setPropertyFileData("task", getTask.getText());
                        break;
                    }
                }
            }
        }*/

        for (int i = 1; i <= rowcount; i++) {

            WebElement row = getDriver().findElement(
                    By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]")
            );

            String taskName = row.findElement(
                    By.xpath(".//td[contains(@class,'Task')]//a")
            ).getText();

            String hierarchy = row.findElement(
                    By.xpath(".//td[contains(@class,'ftcol-3')]")
            ).getText();

            String status = row.findElement(
                    By.xpath(".//td[contains(@class,'ftcol-8')]")
            ).getText();

            if (taskName.contains("-")
                    && !hierarchy.contains("-")
                    && !status.equalsIgnoreCase("Closed")) {

                TestUtility.setPropertyFileData("task", taskName);
                break;
            }
        }

        atc.InfoSteps("for loop executed successfully");
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(5);
        selectValueFromDropDown(findTaskPageobject.searchResultdropdown, "100");
        tu.waitFor(3);
        atc.InfoSteps("Search the required Task");
        tu.waitFor(5);
        WebElement task = getDriver().findElement(By.xpath("//a[contains(text(),'" + TestUtility.getPropertyFileData("task") + "')]"));
        tu.waitFor(5);
        elementDisplay(task, "Searched Task:" + TestUtility.getPropertyFileData("task"));
        atc.InfoSteps("Click On searched Task");
       // Click(task);
        clickOnJS(task);
        tu.waitFor(5);
        atc.PassSteps("User successfully opened the Task :" + TestUtility.getPropertyFileData("task"));
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 45);
        TestUtility.scrollTo(taskSummaryPageobject.headingMoreDetails, driver);
        TestUtility.scrollTo(taskSummaryPageobject.btnReply, getDriver());
        tu.waitFor(2);
        atc.InfoSteps("Click on Reply");
        Click(taskSummaryPageobject.btnReply);
        tu.waitUntilVisible(taskSummaryPageobject.btnUpdateReply, 30);
    }

    public boolean suggestionDisplayForSameWorkgroup(String email) {
        try {
            goToEmail();
            atc.InfoSteps("Enter To details");
            Input(taskSummaryPageobject.textTo, email);
            WebElement suggestedEmail = getDriver().findElement(By.xpath("(//div[contains(text(),'" + email + "')])[2]"));
            status = isDisplayed(suggestedEmail);
            atc.PassSteps("Created contact's email id is displayed as suggestions while User starts typing in the email id ");
            Click(suggestedEmail);
            tu.waitFor(3);
            return status;
        } catch (Exception ex) {
            atc.FailSteps("Suggestion box containing the email is not auto-populated. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean suggestionEmailDisplayForNonCreatedContact(String email) {
        try {
            goToEmail();
            atc.InfoSteps("Enter To details");
            Input(taskSummaryPageobject.textTo, email);
            tu.waitFor(1);
            try {
                WebElement suggestedEmail = getDriver().findElement(By.xpath("(//div[contains(text(),'" + email + "')])[2]"));
                Assert.fail("Contact's email id is displayed as suggestions while User starts typing in the email id");
            } catch (NoSuchElementException e) {
                atc.PassSteps("Suggestion box containing the email is not auto-populated ");
                status = true;
            }
            return status;
        } catch (Exception ex) {
            atc.FailSteps("Suggestion box containing the email is auto-populated. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean editMasterContact(String email, String company, String updatedEmail, String businessPhone, String msg) {
        try {
            navigateToMasterContact();
            WebElement edit = getDriver().findElement(By.xpath("//td[contains(text(),'" + email + "')]/./..//a[@id='btnEditSave']"));
            WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + email + "')]/./..//a[@id='btnDelCancel']"));
            elementDisplay(edit, "Edit Icon");
            atc.InfoSteps("Click on Edit Master Contact");
            Click(edit);
            tu.waitFor(2);
            TestUtility.scrollTo(contactPageobject.headingAddContact, driver);
            tu.waitFor(2);
            tu.validateNotEquals(contactPageobject.email.getAttribute("value"), null, "Contact data is not auto-populated");
            elementDisplay(contactPageobject.btnupdate, "Update");
            elementDisplay(contactPageobject.btnCancel, "Cancel");
            atc.InfoSteps("Enter Company");
            Input(contactPageobject.company, company);
            atc.InfoSteps("Enter Email");
            Input(contactPageobject.email, updatedEmail);
            atc.InfoSteps("Enter Business Phone");
            Input(contactPageobject.businessPhone, businessPhone);
            tu.waitFor(2);
            atc.InfoSteps("Click on Update");
            Click(contactPageobject.btnupdate);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Master contact updated successfully pop up message is displayed successfully");
            isDisplayed(contactPageobject.headingMasterContact);
            atc.PassSteps("User successfully navigated to Master Contact List screen");
            TestUtility.scrollTo(contactPageobject.headingMasterContact, driver);
            WebElement newEmail = getDriver().findElement(By.xpath("//td[contains(text(),'" + updatedEmail + "')]"));
            isDisplayed(newEmail);
            atc.PassSteps("The edited contact is displayed in the grid successfully");
            return isDisplayed(newEmail);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the master contact. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deleteMasterContact(String email, String msgMasterContactDelete) {
        try {
            navigateToMasterContact();
            int rowsBeforeDelete = contactPageobject.columnActions.size();
            WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + email + "')]/./..//a[@id='btnDelCancel']"));
            atc.InfoSteps("Click on delete");
            Click(delete);
            tu.handlingAlert(msgMasterContactDelete);
            tu.waitFor(5);
            navigateToMasterContact();
            int rowsAfterDelete = contactPageobject.columnActions.size();
            if (rowsAfterDelete < rowsBeforeDelete) {
                atc.PassSteps("Master contact is deleted successfully");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to delete the master contact");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyExportExcelMasterContact() {
        try {
            navigateToMasterContact();
            isDisplayed(contactPageobject.btnExcel);
            atc.PassSteps("Excel button is displayed");
            atc.InfoSteps("Click on Excel button");
            Click(contactPageobject.btnExcel);
            tu.waitFor(8);
            try {
                String latestFileName = getDownloadedFileName();
                System.out.println(latestFileName);
                status = true;
            } catch (Exception e) {
                status = false;
            }
            deleteFile();
            return status;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to download master contact details");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean searchFunctionality(String searchContact) {
        try {
            navigateToMasterContact();
            atc.InfoSteps("Enter the Contact in search");
            Input(contactPageobject.searchMasterUserTable, searchContact);
            tu.waitUntilVisible(contactPageobject.searchReportMasterUserTable, 30);
            WebElement contact = getDriver().findElement(By.xpath("//td[contains(text(),'" + searchContact + "')]"));
            isDisplayed(contact);
            atc.PassSteps(searchContact + " is displayed");
            return isDisplayed(contact);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to search the Master Contact");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateColumnsInMasterContact() {
        try {
            navigateToMasterContact();
            elementDisplay(contactPageobject.textName, "Name column");
            elementDisplay(contactPageobject.textEmail, "Email column");
            elementDisplay(contactPageobject.textCompany, "Company column");
            elementDisplay(contactPageobject.textWorkgroup, "Workgroup column");
            elementDisplay(contactPageobject.textBusinessPhone, "Business Phone column");
            elementDisplay(contactPageobject.textHomePhone, "Home Phone column");
            elementDisplay(contactPageobject.textMobile, "Mobile column");
            elementDisplay(contactPageobject.textOperations, "Operations column");
            elementDisplay(contactPageobject.editIcon, "Edit icon");
            elementDisplay(contactPageobject.deleteIcon, "Delete Icon");
            return true;
        } catch (Exception ex) {
            atc.FailSteps("All Columns are not displayed in the Master Contact");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean mandatoryMasterContactFields() {
        try {
            navigateToMasterContact();
            int rowsBeforeCreate = contactPageobject.columnActions.size();
            atc.InfoSteps("Click on Add Master Contact");
            Click(contactPageobject.btnAddMasterContact);
            tu.waitFor(2);
            TestUtility.scrollTo(contactPageobject.headingAddContact, driver);
            tu.waitFor(2);
            atc.InfoSteps("Click on create");
            Click(contactPageobject.btnSubmit);
            isDisplayed(contactPageobject.textMandatoryField);
            atc.PassSteps("Mandatory fields empty error message is displayed");
            navigateToMasterContact();
            int rowsAfterCreate = contactPageobject.columnActions.size();
            if (rowsAfterCreate == rowsBeforeCreate) {
                atc.PassSteps("Master contact is not created");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("Mandatory fields empty error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void navigateToPersonalContact() {
        getDriver().navigate().refresh();
        tu.waitFor(5);
        TestUtility.scrollTo(dashboardPageobject.lnkMyTasks, driver);
        tu.waitUntilClickable(dashboardPageobject.lnkMyTasks, 80);
        try {
            atc.InfoSteps("Click on My tasks");
            Click(dashboardPageobject.lnkMyTasks);
        } catch (Exception e) {
        }
        atc.InfoSteps("Click on Contact Management");
        Click(contactPageobject.menuContactManagement);
        try {
            isDisplayed(contactPageobject.personalContactList);
            tu.waitFor(5);
            atc.InfoSteps("Click on Personal Contact");
            Click(contactPageobject.personalContactList);
        } catch (Exception e) {
            Click(contactPageobject.menuContactManagement);
            tu.waitFor(5);
            Click(contactPageobject.personalContactList);
        }
        tu.waitUntilVisible(contactPageobject.headingPersonalContact, 30);
    }

    public boolean createPersonalContact(String suffix, String firstName, String middleName, String lastName, String company, String workgroup, String email,
                                         String businessPhone, String businessFax, String homePhone, String mobile, String msg, String msgDelete) {
        try {
            navigateToPersonalContact();
            try {
                WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + email + "')]/./..//a[@id='btnDelCancel']"));
                Click(delete);
                tu.handlingAlert(msgDelete);
                tu.waitFor(5);
                navigateToPersonalContact();
            } catch (Exception e) {
            }
            atc.InfoSteps("Click on Add Personal Contact");
            Click(contactPageobject.btnAddPersonalContact);
            tu.waitFor(2);
            TestUtility.scrollTo(contactPageobject.headingAddContact, driver);
            tu.waitFor(2);
            atc.InfoSteps("Select suffix");
            selectValueFromDropDown(contactPageobject.dropdownSuffix, suffix);
            atc.InfoSteps("Enter First Name");
            Input(contactPageobject.firstName, firstName);
            atc.InfoSteps("Enter middle name");
            Input(contactPageobject.middleName, middleName);
            atc.InfoSteps("Enter last name");
            Input(contactPageobject.lastName, lastName);
            atc.InfoSteps("Enter Company");
            Input(contactPageobject.company, company);
            atc.InfoSteps("Select workgroup");
            selectValueFromDropDown(contactPageobject.workgroup, workgroup);
            atc.InfoSteps("Enter Email");
            Input(contactPageobject.email, email);
            atc.InfoSteps("Enter Business Phone");
            Input(contactPageobject.businessPhone, businessPhone);
            atc.InfoSteps("Enter Business Fax");
            Input(contactPageobject.businessFax, businessFax);
            atc.InfoSteps("Enter Home Phone");
            Input(contactPageobject.homePhone, homePhone);
            atc.InfoSteps("Enter Mobile Number");
            Input(contactPageobject.mobile, mobile);
            tu.waitFor(2);
            atc.InfoSteps("Click on create");
            Click(contactPageobject.btnSubmit);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Personal contact added successfully pop up message is displayed successfully");
            isDisplayed(contactPageobject.headingPersonalContact);
            atc.PassSteps("User successfully navigated to Personal Contact List screen");
            TestUtility.scrollTo(contactPageobject.headingPersonalContact, driver);
            WebElement newEmail = getDriver().findElement(By.xpath("//td[contains(text(),'" + email + "')]"));
            isDisplayed(newEmail);
            atc.PassSteps("The created contact is displayed in the grid successfully");
            return isDisplayed(newEmail);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to create the Personal contact. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean suggestionDisplayForSameWorkgroupForPersonalContact(String email) {
        try {
            goToEmail();
            atc.InfoSteps("Enter To details");
            Input(taskSummaryPageobject.textTo, email);
            WebElement suggestedEmail = getDriver().findElement(By.xpath("(//div[contains(text(),'" + email + "')])[2]"));
            status = isDisplayed(suggestedEmail);
            atc.PassSteps("Created personal contact's email id is displayed as suggestions while User starts typing in the email id ");
            Click(suggestedEmail);
            tu.waitFor(3);
            return status;
        } catch (Exception ex) {
            atc.FailSteps("Suggestion box containing the personal email is not auto-populated. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean suggestionEmailDisplayForNonCreatedPersonalContact(String email) {
        try {
            goToEmail();
            atc.InfoSteps("Enter To details");
            Input(taskSummaryPageobject.textTo, email);
            tu.waitFor(1);
            try {
                WebElement suggestedEmail = getDriver().findElement(By.xpath("(//div[contains(text(),'" + email + "')])[2]"));
                Assert.fail("Contact's email id is displayed as suggestions while User starts typing in the email id");

            } catch (NoSuchElementException e) {
                atc.PassSteps("Suggestion box containing the email is not auto-populated ");
                status = true;
            }
            return status;
        } catch (Exception ex) {
            atc.FailSteps("Suggestion box containing the email is auto-populated. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean verifyExportExcelPersonalContact() {
        try {
            navigateToPersonalContact();
            isDisplayed(contactPageobject.btnExcel);
            atc.PassSteps("Excel button is displayed");
            atc.InfoSteps("Click on Excel button");
            Click(contactPageobject.btnExcel);
            tu.waitFor(16);
            try {
                String latestFileName = getDownloadedFileName();
                System.out.println(latestFileName);
                atc.PassSteps("Excel File is downloaded ");
                status = true;
            } catch (Exception e) {
                status = false;
            }
            deleteFile();
            return status;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to download personal contact details");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean searchFunctionalityInPersonalContact(String searchContact) {
        try {
            navigateToPersonalContact();
            atc.InfoSteps("Enter the Contact in search");
            Input(contactPageobject.searchMasterUserTable, searchContact);
            tu.waitUntilVisible(contactPageobject.searchReportMasterUserTable, 30);
            WebElement contact = getDriver().findElement(By.xpath("//td[contains(text(),'" + searchContact + "')]"));
            isDisplayed(contact);
            atc.PassSteps(searchContact + " is displayed");
            return isDisplayed(contact);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to search the Personal Contact");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean editPersonalContact(String email, String company, String updatedEmail, String businessPhone, String msg) {
        try {
            navigateToPersonalContact();
            WebElement edit = getDriver().findElement(By.xpath("//td[contains(text(),'" + email + "')]/./..//a[@id='btnEditSave']"));
            WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + email + "')]/./..//a[@id='btnDelCancel']"));
            elementDisplay(edit, "Edit Icon");
            atc.InfoSteps("Click on Edit Personal Contact");
            Click(edit);
            tu.waitFor(2);
            TestUtility.scrollTo(contactPageobject.headingAddContact, driver);
            tu.waitFor(2);
            tu.validateNotEquals(contactPageobject.email.getAttribute("value"), null, "Contact data is not auto-populated");
            elementDisplay(contactPageobject.btnAddPersonalContact, "Update");
            elementDisplay(contactPageobject.btnCancel, "Cancel");
            atc.InfoSteps("Enter Company");
            Input(contactPageobject.company, company);
            atc.InfoSteps("Enter Email");
            Input(contactPageobject.email, updatedEmail);
            atc.InfoSteps("Enter Business Phone");
            Input(contactPageobject.businessPhone, businessPhone);
            tu.waitFor(2);
            atc.InfoSteps("Click on Update");
            Click(contactPageobject.btnUpdatePersonalCotact);
            tu.waitFor(4);
            tu.handlingAlert(msg);
            atc.PassSteps("Personal contact updated successfully pop up message is displayed successfully");
            isDisplayed(contactPageobject.headingPersonalContact);
            atc.PassSteps("User successfully navigated to Personal Contact List screen");
            TestUtility.scrollTo(contactPageobject.headingPersonalContact, driver);
            WebElement newEmail = getDriver().findElement(By.xpath("//td[contains(text(),'" + updatedEmail + "')]"));
            isDisplayed(newEmail);
            atc.PassSteps("The edited contact is displayed in the grid successfully");
            return isDisplayed(newEmail);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to edit the Personal contact. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean deletePersonalContact(String email, String msgPersonalContactDelete) {
        try {
            navigateToPersonalContact();
            int rowsBeforeDelete = contactPageobject.columnActions.size();
            WebElement delete = getDriver().findElement(By.xpath("//td[contains(text(),'" + email + "')]/./..//a[@id='btnDelCancel']"));
            atc.InfoSteps("Click on delete");
            Click(delete);
            tu.handlingAlert(msgPersonalContactDelete);
            tu.waitFor(5);
            navigateToPersonalContact();
            int rowsAfterDelete = contactPageobject.columnActions.size();
            if (rowsAfterDelete < rowsBeforeDelete) {
                atc.PassSteps("Personal contact is deleted successfully");
            }
            return true;
        } catch (Exception ex) {
            atc.FailSteps("User is unable to delete the Personal contact");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean validateColumnsInPersonalContact() {
        {
            try {
                navigateToPersonalContact();
                elementDisplay(contactPageobject.textName, "Name column");
                elementDisplay(contactPageobject.textEmail, "Email column");
                elementDisplay(contactPageobject.textCompany, "Company column");
                elementDisplay(contactPageobject.textWorkgroup, "Workgroup column");
                elementDisplay(contactPageobject.textBusinessPhone, "Business Phone column");
                elementDisplay(contactPageobject.textHomePhone, "Home Phone column");
                elementDisplay(contactPageobject.textMobile, "Mobile column");
                elementDisplay(contactPageobject.textOperations, "Operations column");
                elementDisplay(contactPageobject.editIcon, "Edit icon");
                elementDisplay(contactPageobject.deleteIcon, "Delete Icon");
                return true;
            } catch (Exception ex) {
                atc.FailSteps("All Columns are not displayed in the Personal Contact");
                Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
                return false;
            }
        }
    }

    public boolean mandatoryPersonalContactFields() {
        try {
            navigateToPersonalContact();
            int rowsBeforeCreate = contactPageobject.columnActions.size();
            atc.InfoSteps("Click on Add Personal Contact");
            Click(contactPageobject.btnAddPersonalContact);
            tu.waitFor(2);
            TestUtility.scrollTo(contactPageobject.headingAddContact, driver);
            tu.waitFor(2);
            atc.InfoSteps("Click on create");
            Click(contactPageobject.btnSubmit);
            isDisplayed(contactPageobject.textMandatoryField);
            atc.PassSteps("Mandatory fields empty error message is displayed");
            navigateToPersonalContact();
            int rowsAfterCreate = contactPageobject.columnActions.size();
            if (rowsAfterCreate == rowsBeforeCreate) {
                atc.PassSteps("Personal contact is not created");
                return true;
            } else
                return false;
        } catch (Exception ex) {
            atc.FailSteps("Mandatory fields empty error message is not displayed");
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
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