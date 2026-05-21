package testcomponents.Administration;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.Administration.AutoAllocationRoundRobinPageObject;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import pageobject.tpproRoadMap.NewDashboardPageObject;
import testcomponents.ApplicationTestComponents;

import java.util.ArrayList;
import java.util.List;

@Log4j2
public class AutoAllocationSubTaskComponent<CreatePageobject> extends SeleniumWebActionManager implements ITestComponent {

    public static AutoAllocationRoundRobinPageObject autoallocationpageobject;
    public static DashBoardPageObject dashboardPageobject;
    public static CreatePageObject createPageobject;
    public static TaskSummaryPageObject taskSummaryPageobject;
    public static FindTasksPageObject findTaskPageobject;
    public static NewDashboardPageObject newdpo;
    public static ITestResultManager testResultManager;

    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public AutoAllocationSubTaskComponent(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        autoallocationpageobject = new AutoAllocationRoundRobinPageObject(driver);
        dashboardPageobject = new DashBoardPageObject(driver);
        createPageobject = new CreatePageObject(driver);
        taskSummaryPageobject = new TaskSummaryPageObject(driver);
        findTaskPageobject = new FindTasksPageObject(driver);
        newdpo = new NewDashboardPageObject(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject autoallocationpageobject) {
        this.autoallocationpageobject = (AutoAllocationRoundRobinPageObject) autoallocationpageobject;
    }

    @Override
    public void setTestResultManager(ITestResultManager ResultManager) {
    }

    public static boolean status = true;

    public void setData(String name, String text) {
        TestUtility.setPropertyFileData(name, text);
        extentTest.log(Status.INFO, name + ":" + text);
        Allure.step(name + ":" + text);
        log.info(name + ":" + text);
    }

    public void clickOnAdministration() {
        atc.InfoSteps("Click on Administartion link");
        driver.navigate().refresh();
        tu.waitFor(10);
        clickOnJS(autoallocationpageobject.lnkAdministration);

        tu.waitFor(5);
    }

    public void clickOnAutoAllocation() {
        atc.InfoSteps("Click on AutoAllocation menu");
        Assert.assertTrue(autoallocationpageobject.autoAllocationMenu.isDisplayed(), "Autoallocation link is not displaying");
        autoallocationpageobject.autoAllocationMenu.click();
    }

    public boolean validateUserOnAutoAllocationPage() {
        atc.InfoSteps("Validate User On AutoAllocation Page");
        return autoallocationpageobject.headerAutoallocationRoundRobin.isDisplayed();
    }

    public boolean validateCreateNewAutoAllocationButton() {
        atc.InfoSteps("Validate Create New AutoAllocation Button");
        return autoallocationpageobject.addAutoAllocationRule.isDisplayed();
    }

    public void clickOnCreateNewAutoAllocationButton() {
        atc.InfoSteps("Click On Create New AutoAllocation");
        validateDeleteingRule("abc");
        autoallocationpageobject.addAutoAllocationRule.click();
    }

    public boolean validateCreateNewRoundRobinButton() {
        atc.InfoSteps("Validate Create New Round Robin Button");
        return autoallocationpageobject.addNewRoundRobinRule.isDisplayed();
    }

    public void clickOnCreateNewRoundRobin() {
        atc.InfoSteps("Click On Create New Round Robin");
        validateDeleteingRule("abc");
        autoallocationpageobject.addNewRoundRobinRule.click();
    }

    public boolean validateRoundRobinNewPopup() {
        atc.InfoSteps("Validate round robin popup opnes");
        tu.waitFor(10);
        return autoallocationpageobject.headerAutoallocationRoundRobinpopup.isDisplayed();
    }

    public boolean validateAddEditAutoAllocationSection() {
        atc.InfoSteps("Validate Add Edit AutoAllocation Section");
        return autoallocationpageobject.headerAddEditAutoallocation.isDisplayed();
    }

    public static String newContent;
    public static String newthreshold;
    public static String newassigneee;

    public boolean createNewRoundRobinRule(String wrkgrp, String criteria, String threshold, String assignee, String content) {
        atc.InfoSteps("Validate round robin rule is creating or not");
        tu.waitFor(5);
        newContent = content + TestUtility.getRandomNumberInRange(1000, 9999) + "@wns.com";
        atc.InfoSteps("Select workgroup " + wrkgrp);
        tu.selectFromDropdownByText(wrkgrp, autoallocationpageobject.ddlRRTaskWorkGroupID);
        tu.waitFor(2);
        atc.InfoSteps("Select criteria " + criteria);
        tu.selectFromDropdownByText(criteria, autoallocationpageobject.ddlCriteria);
        tu.waitFor(2);
        atc.InfoSteps("Select threshold " + threshold);
        newthreshold = threshold;
        tu.selectFromDropdownByText(threshold, autoallocationpageobject.ddlThreshold);
        tu.waitFor(2);
        atc.InfoSteps("Select assignee " + assignee);
        newassigneee = assignee;
        autoallocationpageobject.drpDwnSelectAssignee.click();
        autoallocationpageobject.selectAllAssignee.click();
        WebElement we = driver.findElement(By.xpath("//label[contains(text() , '" + assignee + "')]"));
        we.click();
        atc.InfoSteps("Enter content " + newContent);
        autoallocationpageobject.txtRRContent.sendKeys(newContent);
        atc.InfoSteps("Click on Create");
        autoallocationpageobject.btnRRSubmit.click();
        atc.InfoSteps("Validate Round Robin Rule creation popup is displaying or not");
        tu.handlingAlert("Round Robin Rule added successfully.");
        tu.waitFor(10);
        return true;
    }

    public boolean validateRoundRobinRuleCreated() {
        atc.InfoSteps("Validate Round Robin Rule record showing in table");
        autoallocationpageobject.tableSearch.clear();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        try {
            Assert.assertTrue(autoallocationpageobject.noMatchRecords.isDisplayed(), "Records are showing");
            atc.FailSteps("For invalid name Records are showing");
        } catch (Exception e) {
            atc.PassSteps("Records is showing for content " + newContent);
        }
        return true;
    }

    public boolean validateRuleType() {
        atc.InfoSteps("Validate Round Robin Rule type for record created in table");
        Assert.assertEquals(autoallocationpageobject.ruleTypeFirstRow.getText(), "Round Robin", "Rule is not matched");
        return true;
    }

    public boolean validateAutoAllocationRuleType() {
        atc.InfoSteps("Validate AutoAllocation Rule type for record created in table");
        Assert.assertEquals(autoallocationpageobject.ruleTypeFirstRow.getText(), "Autoallocation", "Rule is not matched");
        return true;
    }

    public boolean validateEmailInContent() {
        atc.InfoSteps("Validate Round Robin email sent");
        Assert.assertEquals(autoallocationpageobject.contentFirstRow.getText(), newContent, "Email is not matched");
        return true;
    }

    public boolean validateAAContent() {
        atc.InfoSteps("Validate Round Robin email sent");
        driver.navigate().refresh();
        clickOnAdministration();
        clickOnAutoAllocation();
        autoallocationpageobject.tableSearch.clear();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        Assert.assertEquals(autoallocationpageobject.contentFirstRow.getText(), newContent, "content is not matched");
        return true;
    }

    public boolean validateEditButton() {
        atc.InfoSteps("Validate Round Robin email sent");
        Assert.assertTrue(autoallocationpageobject.editFirstRow.isDisplayed(), "Edit button not displaying");
        return true;
    }

    public boolean validateDisableButton() {
        atc.InfoSteps("Validate Round Robin email sent");
        Assert.assertTrue(autoallocationpageobject.disableFirstRow.isDisplayed(), "Diable button not displaying");
        return true;
    }

    public boolean validateDeleteButton() {
        atc.InfoSteps("Validate Round Robin email sent");
        Assert.assertTrue(autoallocationpageobject.deleteButton.isDisplayed(), "Delete button not displaying");
        return true;
    }

    public boolean createNewAutoAllocationRule(String wrkgrp, String category, String assignee, String content) {
        atc.InfoSteps("Validate round robin rule is creating or not");
        driver.navigate().refresh();
        tu.waitFor(5);
        TestUtility.scrollTo(autoallocationpageobject.lnkAdministration, driver);
        clickOnAdministration();
        clickOnAutoAllocation();
        clickOnCreateNewAutoAllocationButton();
        tu.waitFor(5);
        TestUtility.scrollTo(autoallocationpageobject.headerAutoallocationRoundRobin, driver);
        TestUtility.pagescroll(-1000);
        clickOnJS(autoallocationpageobject.addAutoAllocationRule);
        newContent = content + TestUtility.getRandomNumberInRange(1000, 9999) + "@wns.com";
        atc.InfoSteps("Select workgroup " + wrkgrp);
        tu.selectFromDropdownByText(wrkgrp, autoallocationpageobject.workgroup);
        tu.waitFor(2);
        atc.InfoSteps("Select category " + category);
        tu.selectFromDropdownByText(category, autoallocationpageobject.category);
        tu.waitFor(2);
        atc.InfoSteps("Select assignee " + assignee);
        autoallocationpageobject.assignee.click();
        WebElement we = driver.findElement(By.xpath("//label[contains(text() , '" + assignee + "')]"));
        we.click();
        autoallocationpageobject.headerAddEditAutoallocation.click();
        atc.InfoSteps("Enter content " + newContent);
        autoallocationpageobject.content.sendKeys(newContent);
        TestUtility.scrollTo(autoallocationpageobject.footer, driver);
        atc.InfoSteps("Click on Create");
        autoallocationpageobject.submitButton.click();
        atc.InfoSteps("Validate Auto Allocation Rule creation popup is displaying or not");
        tu.handlingAlert("Autoallocation Rule added successfully.");
        tu.waitFor(10);
        return true;
    }

    public boolean validateAutoAllocationRuleCreated() {
        atc.InfoSteps("Validate AutoAllocation Rule record showing in table");
        autoallocationpageobject.tableSearch.clear();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        try {
            Assert.assertTrue(autoallocationpageobject.noMatchRecords.isDisplayed(), "Records are showing");
            atc.FailSteps("For invalid name Records are showing");
        } catch (Exception e) {
            atc.PassSteps("Records is showing for content " + newContent);
        }
        return true;
    }

    public boolean testCreateNewTask(String workgrp, String tasktype, String email, String summary, String desc, String updateThreshold) {

        atc.InfoSteps("Validate creation of task with round robin rule added");
        driver.navigate().refresh();
        tu.waitFor(10);
        try {
            dashboardPageobject.lnkMyTasks.click();
        } catch (Exception e) {

        }
        dashboardPageobject.lnkCreateTask.click();
        tu.waitFor(5);
        createPageobject.elementWorkgroup.click();
        tu.optionIterator(createPageobject.workgroups, workgrp);
        tu.waitFor(5);
        if (!newthreshold.equalsIgnoreCase("5")) {
            validateAgentAvailbility(newassigneee, newthreshold, updateThreshold);
        }
        createPageobject.taskType.click();
        tu.optionIterator(createPageobject.taskTypes, tasktype);
        createPageobject.clientEmail.sendKeys(email);
        createPageobject.summary.sendKeys(summary);
        createPageobject.description.sendKeys(desc);
        clickOnJS(createPageobject.btnCreateTask);
        tu.waitFor(5);
        String taskid = taskSummaryPageobject.taskId.getText();
        System.out.println(taskid);
        Assert.assertTrue(taskid.contains("00"), "Taskid is not created");
        return true;
    }

    public boolean validateAssigneeName(String assignee) {
        atc.InfoSteps("Vaidate assignee name is added as per the RR rule");
        assignee = assignee.replaceAll("  ", "");
        Assert.assertTrue(assignee.contains(taskSummaryPageobject.assigneeName.getText()), "Assignee name is incorrect " + taskSummaryPageobject.assigneeName.getText() + " expected " + assignee);
        return true;
    }

    public boolean validateClientEmailInTask(String email) {
        atc.InfoSteps("Vaidate assignee name is added as per the RR rule");
        Assert.assertEquals(taskSummaryPageobject.clientEmail.getText(), newContent, "Email is incorrect");
        return true;
    }

    public boolean validateSummaryInTask(String summary) {
        atc.InfoSteps("Vaidate RR rule is added based on summary");
        Assert.assertEquals(taskSummaryPageobject.summary.getText(), summary, "Email is incorrect");
        return true;
    }

    public boolean validateDescriptionInTask(String description) {
        atc.InfoSteps("Vaidate RR rule is added based on description");
        Assert.assertTrue(taskSummaryPageobject.description.getText().contains(description), "Email is incorrect");
        return true;
    }

    public boolean validateAgentAvailbility(String agent, String taskcount, String updatedThreshold) {
        createPageobject.btnAgentAvailability.click();
        tu.waitFor(5);
        createPageobject.seacrhAgentAvailability.sendKeys(agent);
        String newtask = createPageobject.taskCountForAgent.getText();
        if (Integer.parseInt(newtask) < Integer.parseInt(taskcount)) {
            createPageobject.btnCloseModalUserAvailability.click();
            return true;
        } else if (Integer.parseInt(newtask) > 50) {
            atc.FailSteps("Threshold is increased for the assignee change the assignee name " + agent);
            return false;
        } else {
            editRoundRobinRuleByThreshold(updatedThreshold);
            return true;
        }
    }

    public boolean editRoundRobinRuleByCriteria(String updatedContent, String criteria) {
        driver.navigate().refresh();
        updatedContent = updatedContent + TestUtility.getRandomNumberInRange(1000, 9999);
        clickOnAdministration();
        clickOnAutoAllocation();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        autoallocationpageobject.editButton.click();
        tu.waitFor(5);
        tu.selectFromDropdownByText(criteria, autoallocationpageobject.ddlCriteria);
        autoallocationpageobject.txtRRContent.clear();
        autoallocationpageobject.txtRRContent.sendKeys(updatedContent);
        newContent = updatedContent;
        autoallocationpageobject.btnRRSubmit.click();
        tu.handlingAlert("Round Robin Rule updated successfully.");
        return true;
    }

    public boolean editAutoAllocationRuleByCriteria(String updatedContent, String category) {
        driver.navigate().refresh();
        updatedContent = updatedContent + TestUtility.getRandomNumberInRange(1000, 9999);
        clickOnAdministration();
        clickOnAutoAllocation();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        autoallocationpageobject.editButton.click();
        tu.waitFor(5);
        tu.selectFromDropdownByText(category, autoallocationpageobject.category);
        autoallocationpageobject.content.clear();
        autoallocationpageobject.content.sendKeys(updatedContent);
        newContent = updatedContent;
        clickOnJS(autoallocationpageobject.submitButton);
        return true;
    }

    public boolean editAutoAllocationRuleByAssignee(String assignee) {
        driver.navigate().refresh();
        clickOnAdministration();
        clickOnAutoAllocation();
        autoallocationpageobject.tableSearch.clear();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        autoallocationpageobject.editButton.click();
        tu.waitFor(5);
        autoallocationpageobject.assignee.click();
        autoallocationpageobject.selectAllAssignee.click();
        autoallocationpageobject.selectAllAssignee.click();
        WebElement we = driver.findElement(By.xpath("//label[contains(text() , '" + assignee + "')]"));
        we.click();
        clickOnJS(autoallocationpageobject.submitButton);
        return true;
    }


    public boolean editRoundRobinRuleByThreshold(String threshold) {
        driver.navigate().refresh();
        clickOnAdministration();
        clickOnAutoAllocation();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        autoallocationpageobject.editButton.click();
        tu.waitFor(5);
        tu.selectFromDropdownByText(threshold, autoallocationpageobject.ddlThreshold);
        newthreshold = threshold;
        if (threshold.equalsIgnoreCase("5")) {
            newthreshold = "5";
        }
        autoallocationpageobject.btnRRSubmit.click();
        tu.handlingAlert("Round Robin Rule updated successfully.");
        return true;
    }

    public boolean validateEditRoundRobinRuleByAssignee(String assignee) {
        driver.navigate().refresh();
        tu.waitFor(5);
        clickOnAdministration();
        clickOnAutoAllocation();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        autoallocationpageobject.editButton.click();
        tu.waitFor(5);
        autoallocationpageobject.drpDwnSelectAssignee.click();
        autoallocationpageobject.selectAllAssignee.click();
        tu.waitFor(1);
        autoallocationpageobject.selectAllAssignee.click();
        tu.waitFor(1);
        WebElement we = driver.findElement(By.xpath("//label[contains(text() , '" + assignee + "')]"));
        we.click();
        newassigneee = assignee;
        autoallocationpageobject.btnRRSubmit.click();
        tu.handlingAlert("Round Robin Rule updated successfully.");
        return true;
    }

    public boolean validateEditRoundRobinRuleByOfflineOnline(String Offlineassignee) {
        driver.navigate().refresh();
        clickOnAdministration();
        clickOnAutoAllocation();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        autoallocationpageobject.editButton.click();
        tu.waitFor(5);
        autoallocationpageobject.rdobothAgent.click();
        autoallocationpageobject.drpDwnSelectAssignee.click();
        autoallocationpageobject.selectAllAssignee.click();
        tu.waitFor(2);
        autoallocationpageobject.selectAllAssignee.click();
        WebElement we = driver.findElement(By.xpath("//label[contains(text() , '" + Offlineassignee + "')]"));
        we.click();
        autoallocationpageobject.btnRRSubmit.click();
        tu.handlingAlert("Round Robin Rule updated successfully.");
        return true;
    }

    public boolean validateAssigneeNameAA(String assignee) {
        driver.navigate().refresh();
        clickOnAdministration();
        clickOnAutoAllocation();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        Assert.assertTrue(assignee.contains(autoallocationpageobject.assigneeTypeFirstRow.getText()), "Assignne name is not updated");
        return true;
    }

    public boolean validateDisableRulePopup() {
        driver.navigate().refresh();
        clickOnAdministration();
        clickOnAutoAllocation();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        autoallocationpageobject.disableFirstRow.click();
        tu.waitFor(5);
        tu.handlingAlert("Are you sure you want to disable?");
        return true;
    }

    public boolean validateRuleDisabledPopup() {
        tu.waitFor(5);
        tu.handlingAlert("Rule disabled successfully.");
        return true;
    }

    public boolean validateRuleDisabled() {
        autoallocationpageobject.tableSearch.clear();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        Assert.assertTrue(autoallocationpageobject.enableFirstRow.isDisplayed(), "Rule is not disabled");
        return true;
    }

    public boolean validateEnableRulePopup() {
        autoallocationpageobject.tableSearch.clear();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        autoallocationpageobject.enableFirstRow.click();
        tu.waitFor(2);
        tu.handlingAlert("Are you sure you want to enable?");
        return true;
    }

    public boolean validateEnabledRulePopup() {
        tu.waitFor(5);
        tu.handlingAlert("Rule enabled successfully.");
        return true;
    }

    public boolean validateDeleteRulePopup() {
        driver.navigate().refresh();
        clickOnAdministration();
        clickOnAutoAllocation();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        autoallocationpageobject.delFirstRow.click();
        tu.waitFor(5);
        tu.handlingAlert("Are you sure to delete the rule?");
        return true;
    }

    public boolean validateRuleDeleted() {
        autoallocationpageobject.tableSearch.clear();
        autoallocationpageobject.tableSearch.sendKeys(newContent);
        tu.waitFor(5);
        try {
            Assert.assertTrue(autoallocationpageobject.delFirstRow.isDisplayed());
        } catch (Exception e) {
            atc.PassSteps("Rule is deleted successfully");
        }
        return true;
    }

    public boolean testDeleteTask(String msg, String confirmationMsg) {
        try {
            driver.navigate().refresh();
            tu.waitFor(5);
            try {
                dashboardPageobject.lnkMyTasks.click();
            } catch (Exception e) {
            }
            dashboardPageobject.lnkFindTasks.click();
            tu.waitFor(5);
            WebElement selectTask = getDriver().findElement(By.xpath("//a[text()='" + taskid + "']/./../..//input"));
            selectTask.click();
            tu.waitFor(5);
            atc.InfoSteps("Click on Delete Task Icon in summary page");
            try {
                Click(findTaskPageobject.btnDeleteTask);
            } catch (Exception e) {
                Click(findTaskPageobject.btnDeleteTask);
            }
            tu.waitFor(2);
            tu.handlingAlert(msg);
            tu.waitFor(2);
            tu.handlingAlert(confirmationMsg);
            atc.InfoSteps("Selected Record Deleted pop up has been displayed");
            return isDisplayed(findTaskPageobject.search);
        } catch (Exception ex) {
            extentTest.log(Status.FAIL, "User is unable to delete the task. Exception : " + ex.getMessage());
            Allure.step("User is unable to delete the task. Exception : " + ex.getMessage(), io.qameta.allure.model.Status.FAILED);
            log.info(ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public void validateDeleteingRule(String content) {
        try {
            autoallocationpageobject.tableSearch.clear();
            autoallocationpageobject.tableSearch.sendKeys(content);
            tu.waitFor(5);
            autoallocationpageobject.delFirstRow.click();
            tu.waitFor(5);
            tu.handlingAlert("Are you sure to delete the rule?");
        } catch (Exception e) {
        }
    }

    public void clickOnJS(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            String scrpt = "arguments[0].click();";
            js.executeScript(scrpt, element);
        } catch (Exception e) {
            System.out.println("Not working11");
        }
    }

    public static List<String> agents;

    public String selectRequiredAssigneAABasicone(String Assignee) {
        autoallocationpageobject.drpDwnSelectAssigneeAABasic.click();
        tu.waitFor(3);
        autoallocationpageobject.selectAllAssignee.click();
        tu.waitFor(3);
        List<WebElement> options = driver.findElements(By.xpath("//ul[@class='multiselect-container dropdown-menu show']//li"));
        for (WebElement option : options) {
            System.out.println(option.getText());
            if (option.getText().equalsIgnoreCase(Assignee)) {
                option.click();
                break;
            }
        }
        tu.waitFor(3);
        return Assignee;
    }

    public String selectRequiredAssigneAABasictwo(String Assignee) {
        tu.waitFor(3);
        List<WebElement> options = driver.findElements(By.xpath("//ul[@class='multiselect-container dropdown-menu show']//li"));
        for (WebElement option : options) {
            System.out.println(option.getText());
            if (option.getText().equalsIgnoreCase(Assignee)) {
                option.click();
                break;
            }
        }
        tu.waitFor(3);
        return Assignee;
    }

    public boolean createNewRoundRobinRuleMultipleAssignee(String wrkgrp, String criteria, String threshold, String assignee, String assignee1, String assignee2, String content, String onoffline) {
        driver.navigate().refresh();
        autoallocationpageobject.lnkAdministration.click();
        autoallocationpageobject.autoAllocationMenu.click();
        validateDeleteingRule(content);
        autoallocationpageobject.addNewRoundRobinRule.click();
        agents = new ArrayList<>();
        atc.InfoSteps("Validate round robin rule is creating or not");
        tu.waitFor(5);
        newContent = content + TestUtility.getRandomNumberInRange(1000, 9999) + "@wns.com";
        atc.InfoSteps("Select workgroup " + wrkgrp);
        tu.selectFromDropdownByText(wrkgrp, autoallocationpageobject.ddlRRTaskWorkGroupID);
        tu.waitFor(2);
        if (onoffline.equalsIgnoreCase("offline")) {
            autoallocationpageobject.rdobothAgent.click();
        }
        atc.InfoSteps("Select criteria " + criteria);
        tu.selectFromDropdownByText(criteria, autoallocationpageobject.ddlCriteria);
        tu.waitFor(2);
        atc.InfoSteps("Select threshold " + threshold);
        newthreshold = threshold;
        tu.selectFromDropdownByText(threshold, autoallocationpageobject.ddlThreshold);
        tu.waitFor(2);
        atc.InfoSteps("Select assignee " + assignee);
        newassigneee = assignee;
        selectRequiredAssigneAABasicone(assignee);
        tu.waitFor(3);
        selectRequiredAssigneAABasictwo(assignee1);
        tu.waitFor(3);
        selectRequiredAssigneAABasictwo(assignee2);
        tu.waitFor(3);
        agents.add(assignee);
        tu.waitFor(3);
        agents.add(assignee1);
        tu.waitFor(3);
        agents.add(assignee2);
        tu.waitFor(3);
        atc.InfoSteps("Enter content " + newContent);
        autoallocationpageobject.txtRRContent.sendKeys(newContent);
        tu.waitFor(3);
        atc.InfoSteps("Click on Create");
        autoallocationpageobject.btnRRSubmit.click();
        atc.InfoSteps("Validate Round Robin Rule creation popup is displaying or not");
        tu.handlingAlert("Round Robin Rule added successfully.");
        tu.waitFor(10);
        return true;
    }

    public boolean createNewRoundRobinRuleFourAssignee(String wrkgrp, String criteria, String threshold, String assignee, String assignee1, String assignee2, String assignee3, String content, String onoffline) {
        driver.navigate().refresh();
        autoallocationpageobject.lnkAdministration.click();
        autoallocationpageobject.autoAllocationMenu.click();
        validateDeleteingRule(content);
        autoallocationpageobject.addNewRoundRobinRule.click();
        agents = new ArrayList<>();
        atc.InfoSteps("Validate round robin rule is creating or not");
        tu.waitFor(5);
        newContent = content + TestUtility.getRandomNumberInRange(1000, 9999) + "@wns.com";
        atc.InfoSteps("Select workgroup " + wrkgrp);
        tu.selectFromDropdownByText(wrkgrp, autoallocationpageobject.ddlRRTaskWorkGroupID);
        tu.waitFor(2);
        if (onoffline.equalsIgnoreCase("offline")) {
            autoallocationpageobject.rdobothAgent.click();
        }
        atc.InfoSteps("Select criteria " + criteria);
        tu.selectFromDropdownByText(criteria, autoallocationpageobject.ddlCriteria);
        tu.waitFor(2);
        atc.InfoSteps("Select threshold " + threshold);
        newthreshold = threshold;
        tu.selectFromDropdownByText(threshold, autoallocationpageobject.ddlThreshold);
        tu.waitFor(2);
        atc.InfoSteps("Select assignee " + assignee);
        newassigneee = assignee;
        autoallocationpageobject.drpDwnSelectAssignee.click();
        autoallocationpageobject.selectAllAssignee.click();
        WebElement we = driver.findElement(By.xpath("//label[contains(text() , '" + assignee + "')]"));
        we.click();
        we = driver.findElement(By.xpath("//label[contains(text() , '" + assignee1 + "')]"));
        we.click();
        we = driver.findElement(By.xpath("//label[contains(text() , '" + assignee2 + "')]"));
        we.click();
        agents.add(assignee);
        agents.add(assignee1);
        agents.add(assignee2);
        agents.add(assignee3);
        atc.InfoSteps("Enter content " + newContent);
        autoallocationpageobject.txtRRContent.sendKeys(newContent);
        atc.InfoSteps("Click on Create");
        autoallocationpageobject.btnRRSubmit.click();
        atc.InfoSteps("Validate Round Robin Rule creation popup is displaying or not");
        tu.handlingAlert("Round Robin Rule added successfully.");
        tu.waitFor(10);
        return true;
    }

    public void searchTask(String taskId) {
        tu.waitFor(3);
        atc.InfoSteps("Search the required task");
        Input(findTaskPageobject.txtSearch, taskId);
        tu.waitUntilVisible(findTaskPageobject.searchResult, 60);
        tu.waitFor(10);
        WebElement task = null;
        try {
            task = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody//td[@class=' Task']//a[contains(text(),'" + taskId + "')]"));
            tu.waitFor(5);
            elementDisplay(task, "Searched Task:" + taskId);
        } catch (Exception e) {
            try {
                tu.waitFor(2);
                task = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody//td[@class=' Task']//a[contains(text(),'" + taskId + "')]"));
                tu.waitFor(5);
                elementDisplay(task, "Searched Task:" + taskId);
                //tu.waitUntilVisible(task,60);
            } catch (Exception ex) {
            }
        }
    }

    public boolean openTask(String taskId) {
        try {
            testSearchByTaskIDInFindTasksScreen(taskId);
            tu.waitFor(2);
            Click(findTaskPageobject.getFirstTask);
            tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 20);
            return true;
        } catch (Exception e) {
            atc.FailSteps("User is unable to open the task");
            return false;
        }
    }

    public boolean validateSubTaskAssignWithAgentAvailbilityRR(String workgrp, String tasktype, String email, String summary, String desc, String availstatus) {
        atc.InfoSteps("Validate creation of task with round robin rule added");
        driver.navigate().refresh();
        tu.waitFor(15);
        try {
            dashboardPageobject.lnkMyTasks.click();
        } catch (Exception e) {

        }
        dashboardPageobject.lnkFindTasks.click();
        tu.waitFor(5);
        findTaskPageobject.search.sendKeys(taskid);
        tu.waitFor(10);
        openTask(taskid);
        tu.waitFor(5);
        taskSummaryPageobject.createSubTask.click();
        tu.waitFor(5);
        atc.InfoSteps("Click on edit icon");
        Click(taskSummaryPageobject.btnEditTask);
        tu.waitFor(3);
        try {
            String timetracking = "Time tracking is started!";
            tu.handlingAlert(timetracking);
        } catch (Exception e) {
        }
        tu.waitFor(3);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 30);
        tu.waitUntilVisible(createPageobject.btnAgentAvailability, 30);
        taskSummaryPageobject.email.clear();
        taskSummaryPageobject.email.sendKeys(newContent);
        tu.waitFor(5);
        String temp = "1000";
        String temp2 = "1000";
        String newAgent1 = null;
        String newAgent2 = null;
        for (String agent1 : agents) {
            if (availstatus.equalsIgnoreCase("online")) {
                clickOnJS(createPageobject.btnAgentAvailability);
                taskSummaryPageobject.searchAgentAvailibility.sendKeys(agent1);
                WebElement availableStatus = driver.findElement(By.xpath("//a[contains(text(), '" + agent1 + "')]/ancestor::td/../td[3]/span"));
                tu.waitFor(2);
                if (availableStatus.getText().equalsIgnoreCase("online")) {
                    WebElement taskCountForAgent = driver.findElement(By.xpath("//a[contains(text(), '" + agent1 + "')]/ancestor::td/../td[5]/span"));
                    String newtask = taskCountForAgent.getText();
                    System.out.println(agent1 + " " + newtask);
                    if (Integer.parseInt(newtask) < Integer.parseInt(temp)) {
                        temp = newtask;
                        newAgent1 = agent1;
                    } else if (Integer.parseInt(newtask) == Integer.parseInt(temp)) {
                        newAgent2 = agent1;
                        temp2 = newtask;
                    }
                }
            } else {
                tu.clickOnJS(createPageobject.btnAgentAvailability);
                tu.waitFor(2);
                taskSummaryPageobject.searchAgentAvailibility.sendKeys(agent1);
                tu.waitFor(2);
                String newtask = createPageobject.taskCountForAgent.getText();
                System.out.println(agent1 + " " + newtask);

                if (Integer.parseInt(newtask) < Integer.parseInt(temp)) {
                    temp = newtask;
                    newAgent1 = agent1;
                } else if (Integer.parseInt(newtask) == Integer.parseInt(temp)) {
                    newAgent2 = agent1;
                    temp2 = newtask;
                }
            }
            createPageobject.btnCloseModalUserAvailability.click();
        }
        try {
            Click(taskSummaryPageobject.textNotifyClient);
            tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked, 10);
        } catch (Exception e) {
            Click(taskSummaryPageobject.textNotifyClient);
        }
        tu.clickOnJS(taskSummaryPageobject.updateSummaryandDescription);
        tu.waitFor(5);
        try {
            tu.handlingAlert("Task edited successfully");
        } catch (Exception e) {

        }
        subtaskid = taskSummaryPageobject.taskId.getText();
        validateParentIDAssigned();
        atc.InfoSteps("Vaidate assignee name is added as per the RR rule");
        atc.InfoSteps("As per the agent availbility lowest task count is for agent " + newAgent1 + " is " + temp);
        if (!temp.equalsIgnoreCase(temp2)) {
            if (newAgent1.contains(taskSummaryPageobject.assigneeName.getText())) {
                atc.PassSteps("Task is assigned to correct assignee as per round robin rule");
            } else {
                atc.FailSteps("Assignee name is incorrect " + taskSummaryPageobject.assigneeName.getText() + " and should be " + newAgent1);
            }
        } else if (temp.equalsIgnoreCase(temp2)) {
            if (newAgent1.contains(taskSummaryPageobject.assigneeName.getText()) || newAgent2.contains(taskSummaryPageobject.assigneeName.getText())) {
                atc.PassSteps("Task is assigned to correct assignee as per round robin rule, as count is equal so it can assign one of agents");
            } else {
                atc.FailSteps("Assignee name is incorrect " + taskSummaryPageobject.assigneeName.getText() + " and should be " + newAgent1 + " or " + newAgent2);
            }
        } else {
            if (newAgent1.contains(taskSummaryPageobject.assigneeName.getText()) && newAgent2.contains(taskSummaryPageobject.assigneeName.getText())) {
                atc.PassSteps("Task is assigned to correct assignee as per round robin rule");
            } else {
                atc.FailSteps("Assignee name is incorrect " + taskSummaryPageobject.assigneeName.getText() + " and should be " + newAgent1 + " or " + newAgent2);
            }
        }
        return true;
    }


    static String taskid;
    static String subtaskid;

    public boolean testCreateNewTask() {
        atc.InfoSteps("Validate creation of task");
        driver.navigate().refresh();
        tu.waitFor(10);
        try {
            dashboardPageobject.lnkMyTasks.click();
        } catch (Exception e) {
        }
        dashboardPageobject.lnkCreateTask.click();
        tu.waitFor(5);
        createPageobject.elementWorkgroup.click();
        tu.optionIterator(createPageobject.workgroups, "AIE - AI Email Extraction");
        tu.waitFor(5);
        createPageobject.taskType.click();
        tu.optionIterator(createPageobject.taskTypes, "Others");
        taskSummaryPageobject.email.clear();
        taskSummaryPageobject.email.sendKeys(newContent);
        createPageobject.summary.sendKeys("summary");
        createPageobject.description.sendKeys("desc");
        tu.clickOnJS(createPageobject.btnCreateTask);
        tu.waitFor(5);
        taskid = taskSummaryPageobject.taskId.getText();
        TestUtility.setPropertyFileData("TaskID", taskid);
        System.out.println(taskid);
        Assert.assertTrue(taskid.contains("AIE-00"), "Taskid is not created");
        return true;
    }

    public boolean cancelSubTask() {
        driver.navigate().refresh();
        tu.waitFor(10);
        try {
            dashboardPageobject.lnkMyTasks.click();
        } catch (Exception e) {
        }
        dashboardPageobject.lnkFindTasks.click();
        tu.waitFor(5);
        findTaskPageobject.search.sendKeys(taskid);
        tu.waitFor(5);
        WebElement task = null;
        try {
            task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskid + "')]"));
            tu.waitFor(5);
            elementDisplay(task, "Searched Task:" + taskid);
        } catch (Exception e) {
            try {
                tu.waitFor(2);
                task = getDriver().findElement(By.xpath("//td[3]//a[contains(text(),'" + taskid + "')]"));
                tu.waitFor(5);
                elementDisplay(task, "Searched Task:" + taskid);
            } catch (Exception ex) {
            }
        }
        try {
            tu.waitUntilClickable(task, 10);
            tu.waitFor(2);
            Click(task);
        } catch (Exception ex) {
            try {
                tu.waitUntilClickable(task, 10);
                tu.waitFor(2);
                Click(task);
            } catch (Exception exe) {
                tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 20);
            }
        }
        tu.waitFor(5);
        taskSummaryPageobject.createSubTask.click();
        tu.waitFor(5);
        tu.clickOnJS(taskSummaryPageobject.btnCancelSubtask);
        tu.waitFor(5);
        Assert.assertEquals(taskSummaryPageobject.taskId.getText(), taskid, "Subtasks is created on clicking cancel button");
        return true;
    }

    public void elementDisplay(WebElement element, String label) {
        tu.waitUntilVisible(element, 10);
        extentTest.log(Status.PASS, label + " is displayed");
        Allure.step(label + " is displayed", io.qameta.allure.model.Status.PASSED);
        log.info(label + " is displayed");
    }

    public boolean testSearchByTaskIDInFindTasksScreen(String taskId) {
        try {
            atc.InfoSteps("Click on Advanced Search");
            try {
                Click(findTaskPageobject.btnAdvancedSearch);
            } catch (Exception e) {
                Click(findTaskPageobject.btnAdvancedSearch);
            }
            tu.waitUntilVisible(findTaskPageobject.btnSearch, 30);
            if (isDisplayed(findTaskPageobject.btnCollapseTaskAttribute)) {
                Click(findTaskPageobject.btnCollapseTaskAttribute);
            }
            tu.waitFor(2);
            atc.InfoSteps("If build filter is not expanded, click on expand");
            Click(findTaskPageobject.btnExpandBuild);
            tu.waitUntilVisible(findTaskPageobject.textTaskID, 30);
            atc.InfoSteps("Enter Task ID");
            Input(findTaskPageobject.textTaskID, taskId);
            atc.InfoSteps("Click on collapse icon");
            TestUtility.scrollTo(findTaskPageobject.btnCollapseBuild, driver);
            Click(findTaskPageobject.btnCollapseBuild);
            tu.waitUntilClickable(findTaskPageobject.btnSearch, 30);
            tu.waitFor(3);
            atc.InfoSteps("Click on Search");
            Click(findTaskPageobject.btnSearch);
            Click(findTaskPageobject.btnAdvancedSearch);
            tu.waitFor(5);
            tu.waitUntilVisible(findTaskPageobject.getsearchResult, 30);
            return isDisplayed(findTaskPageobject.lnkCreatedByMe);
        } catch (Exception ex) {
            atc.FailSteps("User is unable to get the required task by task ID. Exception : " + ex.getMessage());
            Assert.fail(ex.getMessage() + "/n" + ex.getStackTrace() + "/n");
            return false;
        }
    }

    public boolean testCreateNewSubTask() {
        driver.navigate().refresh();
        tu.waitFor(10);
        try {
            dashboardPageobject.lnkMyTasks.click();
        } catch (Exception e) {
        }
        dashboardPageobject.lnkFindTasks.click();
        tu.waitFor(5);
        testSearchByTaskIDInFindTasksScreen(taskid);
        tu.waitFor(2);
        Click(findTaskPageobject.getFirstTask);
        tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary, 20);
        tu.waitFor(5);
        taskSummaryPageobject.createSubTask.click();
        tu.waitFor(5);
        subtaskid = taskSummaryPageobject.taskId.getText();
        return true;
    }

    public boolean validateSubTaskIDCreated() {
        Assert.assertTrue(subtaskid.contains("AIE-00"), "sub Taskid is not created");
        return true;
    }

    public boolean validateParentIDAssigned() {
        Assert.assertEquals(taskSummaryPageobject.parentID.getText(), taskid, "Parent Task id is not correct");
        return true;
    }

    public void changeStatusOfTask() {
        atc.InfoSteps("Validate creation of task with round robin rule status is changed");
        driver.navigate().refresh();
        tu.waitFor(10);
        try {
            dashboardPageobject.lnkMyTasks.click();
        } catch (Exception e) {
        }

        dashboardPageobject.lnkFindTasks.click();
        tu.waitFor(5);
        taskid = TestUtility.getPropertyFileData("TaskID");
        WebElement selectTask = getDriver().findElement(By.xpath("//a[text()='" + taskid + "']/./../..//input"));
        WebElement selectSubTask = getDriver().findElement(By.xpath("//a[text()='" + subtaskid + "']/./../..//input"));
        try {
            selectTask.click();
        } catch (Exception e) {
            selectTask.click();
        }
        tu.waitFor(5);
        try {
            selectSubTask.click();
        } catch (Exception e) {
            selectSubTask.click();
        }
        tu.waitFor(5);
        Click(findTaskPageobject.btnChangeStatus);
        tu.waitFor(5);
        Click(findTaskPageobject.selectStatus);
        WebElement closeStatus = getDriver().findElement(By.xpath("//label[contains(text(),'Closed')]"));
        closeStatus.click();
        Input(findTaskPageobject.textStatusComment, "closed");
        Click(findTaskPageobject.btnUpdateStatus);
        atc.PassSteps("Created of tasks with round robin rule status is changed");
    }
}