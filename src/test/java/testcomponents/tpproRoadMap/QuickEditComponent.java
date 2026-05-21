package testcomponents.tpproRoadMap;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.MyTasks.CreatePageObject;
import pageobject.MyTasks.DashBoardPageObject;
import pageobject.MyTasks.FindTasksPageObject;
import pageobject.MyTasks.TaskSummaryPageObject;
import testcomponents.ApplicationTestComponents;

import java.util.List;

@Log4j2
public class QuickEditComponent<FindTasksPageobject> extends SeleniumWebActionManager implements ITestComponent {

	public static FindTasksPageObject findTaskPageobject;
	public  static DashBoardPageObject dashBoardPageobject;
	public static CreatePageObject createPageobject;
	public static TaskSummaryPageObject taskSummaryPageobject;
	public static ITestResultManager testResultManager;

	TestUtility tu = new TestUtility();
	ApplicationTestComponents atc = new ApplicationTestComponents();
	public static ExtentTest extentTest;

	WebDriver driver;
	public void elementDisplay(WebElement element,String label){
		tu.validateElement(element);
		extentTest.log(Status.PASS, label+" field is displayed");
		Allure.step(label+" field is displayed", io.qameta.allure.model.Status.PASSED);
		log.info(label+" field is displayed");
	}
	public QuickEditComponent(WebDriver driver, ExtentTest extentTest){
		this.driver = driver;
		findTaskPageobject=new FindTasksPageObject(driver);
		dashBoardPageobject=new DashBoardPageObject(driver);
		createPageobject = new CreatePageObject(driver);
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
		this.findTaskPageobject = (FindTasksPageObject) pageobject;
	}

	public static boolean status = true;

	public void navigateToFindTasks(){
		getDriver().navigate().refresh();
		tu.waitFor(10);
		tu.waitUntilVisible(dashBoardPageobject.lnkMyTasks,30);
		TestUtility.scrollTo(dashBoardPageobject.lnkMyTasks,getDriver());
		tu.waitFor(2);
		try{
			atc.InfoSteps("Click on My tasks");
			Click(dashBoardPageobject.lnkMyTasks);}
		catch(Exception e){
		}
		tu.waitUntilClickable(dashBoardPageobject.lnkFindTasks,10);
		extentTest.log(Status.INFO, "Click on Find Tasks");
		Allure.step("Click on Find Tasks");
		log.info("Click on Find Tasks");
		Click(dashBoardPageobject.lnkFindTasks);
		tu.waitFor(5);
		tu.waitUntilVisible(findTaskPageobject.lnkCreatedByMe,30);
		extentTest.log(Status.PASS, "User is on Find Tasks Screen");
		Allure.step("User is on Find Tasks Screen",io.qameta.allure.model.Status.PASSED);
		log.info("User is on Find Tasks Screen");
	}

	public void testUserIsAbletoClikOnEditTaskIcon() {
		try{
			navigateToFindTasks();
			atc.InfoSteps("user has Clicked On Find Task");
			tu.waitFor(3);
			Click(findTaskPageobject.quickEdit);
			atc.InfoSteps("User has Clicked on Edit task icon");
			tu.waitFor(3);
			try{
				String timetracking = "Time tracking is started!";
				tu.handlingAlert(timetracking);
			}catch(Exception e){
			}
			atc.PassSteps("User Is Able to Click On Edit Task Icon");
		}catch (Exception ex) {
			atc.FailSteps("User is unable to click on edit task Icon. Exception : " + ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
		}
	}

	public void testUserIsAbletoEditSummaryAndDescriptionInEditTaskScreen() {
		try{
			navigateToFindTasks();
			tu.waitUntilVisible(findTaskPageobject.getFirstTask,30);
			Input(findTaskPageobject.search, "Open");
			tu.waitFor(5);
			WebElement taskStatusOpen = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]/td[9][contains(text(),'Open')]"));
			tu.waitUntilVisible(taskStatusOpen,10);
			List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
			int rowcount = rows.size();
			int selectedCount = 0;
			for (int i = 1; i < rowcount; i++) {
				WebElement taskStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
				if (!(taskStatus.getText().equalsIgnoreCase("Closed"))) {
					WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
					taskId= getTask.getText();
					break;
				}
			}
			tu.waitFor(3);
			Click(findTaskPageobject.quickEdit);
			tu.waitFor(3);
			try{
				String timetracking = "Time tracking is started!";
				tu.handlingAlert(timetracking);
			}catch(Exception e){
			}
			Input(taskSummaryPageobject.textTaskSummary,"Test Data");
			tu.waitFor(3);
			atc.PassSteps("User is able enter data in Task Summary Field");
			Input(taskSummaryPageobject.editDescription,"Test Description field");
			tu.waitFor(3);
			atc.PassSteps("User is able enter data in Description Field");
			tu.waitFor(3);
			TestUtility.scrollTo(taskSummaryPageobject.Attachments, getDriver());
			tu.waitFor(2);
			try {
				Click(taskSummaryPageobject.textNotifyClient);
				tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked,5);
			}catch (Exception e){
				Click(taskSummaryPageobject.textNotifyClient);
			}
			Thread.sleep(4000);
			TestUtility.scrollTo(taskSummaryPageobject.updateSummaryandDescription,getDriver());
			Thread.sleep(4000);
			Click(taskSummaryPageobject.updateSummaryandDescription);
			tu.waitFor(3);
			try{
				String expectedAlertMsg = "Task edited successfully";
				Alert alert = driver.switchTo().alert();
				// Capturing alert message.
				String alertMessage = driver.switchTo().alert().getText();
				System.out.println(alertMessage);
				tu.waitFor(3);
				if (alertMessage.equalsIgnoreCase(expectedAlertMsg))
				{
					atc.PassSteps("User Is able to edit the ‘Summary’ & Description in the Edit Task screen ");
				}else{
					atc.FailSteps("User Is able to edit the ‘Summary’ & Description in the Edit Task screen");
				}
				String taskedited = "Task edited successfully";
				tu.handlingAlert(taskedited);
			}catch(Exception e){
			}
			atc.PassSteps("User Is able to edit the ‘Summary’ & Description in the Edit Task screen ");
		}catch (Exception ex) {
			atc.FailSteps("User is unable to Edit the ‘Summary” & Description in the Edit Task screen. Exception : " + ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
		}
	}

	public void testUserIsAbletoViewCommentsNotesAuditTrialTimeTrackingApprovalHistory() {
		try{
			navigateToFindTasks();
			tu.waitFor(10);
			tu.waitUntilVisible(findTaskPageobject.getFirstTask,30);
			Input(findTaskPageobject.search, "Open");
			tu.waitFor(5);
			WebElement taskStatusOpen = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]/td[9][contains(text(),'Open')]"));
			tu.waitUntilVisible(taskStatusOpen,10);
			List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
			int rowcount = rows.size();
			int selectedCount = 0;
			for (int i = 1; i < rowcount; i++) {
				WebElement taskStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
				if (!(taskStatus.getText().equalsIgnoreCase("Closed"))) {
					WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
					taskId= getTask.getText();
					break;
				}
			}
			tu.waitFor(3);
			Click(findTaskPageobject.quickEdit);
			tu.waitFor(3);
			try{
				String timetracking = "Time tracking is started!";
				tu.handlingAlert(timetracking);
			}catch(Exception e){
			}
			tu.waitFor(3);
			TestUtility.scrollTo(taskSummaryPageobject.Attachments,getDriver());
			tu.waitFor(3);
			tu.waitFor(2);
			tu.waitFor(2);
			isDisplayed(taskSummaryPageobject.commentsTab);
			extentTest.log(Status.INFO, "commentsTab Tab is Displayed");
			Allure.step("commentsTab Tab is Displayed");
			atc.PassSteps("User is able to View Comments tab ");
			tu.waitFor(4);
			Click(taskSummaryPageobject.notepadTab);
			tu.waitFor(2);
			isDisplayed(taskSummaryPageobject.notepadTab);
			extentTest.log(Status.INFO, "notepadTab Tab is Displayed");
			Allure.step("notepadTab Tab is Displayed");
			atc.PassSteps("User is able to View Notpad tab ");
			tu.waitFor(2);
			Click(taskSummaryPageobject.auditTrailTab);
			tu.waitFor(2);
			isDisplayed(taskSummaryPageobject.auditTrailTab);
			extentTest.log(Status.INFO, "auditTrailTab Tab is Displayed");
			Allure.step("auditTrailTab Tab is Displayed");
			atc.PassSteps("User Is able to View Audit Trial tab");
			tu.waitFor(2);
			Click(taskSummaryPageobject.timeTrackingTab);
			tu.waitFor(2);
			isDisplayed(taskSummaryPageobject.timeTrackingTab);
			extentTest.log(Status.INFO, "timeTrackingTab Tab is Displayed");
			Allure.step("timeTrackingTab Tab is Displayed");
			atc.PassSteps("User is able to View Time tracking tab");
			tu.waitFor(2);
			Click(taskSummaryPageobject.approverHistoryTab);
			tu.waitFor(2);
			isDisplayed(taskSummaryPageobject.approverHistoryTab);
			extentTest.log(Status.INFO, "Approve History Tab is Displayed");
			atc.PassSteps("User Is able to View Approver History tab");
			Allure.step("Approve History Tab is Displayed");
			tu.waitFor(2);
		}catch (Exception ex) {
			atc.FailSteps("User is unable to view all the ‘Comments’, 'Notes','Audit Trial','Time tracking'  & 'Approval History in the Comments section : " + ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
		}
	}

	public void testUserIsAbleToAddOrDeleteAttachmentsOnEditTaskIcon(String filepath) {
		try{
			String file=filepath.substring(filepath.lastIndexOf("/")+1,filepath.lastIndexOf("."));
			navigateToFindTasks();
			tu.waitUntilVisible(findTaskPageobject.getFirstTask,30);
			Input(findTaskPageobject.search, "Open");
			tu.waitFor(5);
			WebElement taskStatusOpen = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]/td[9][contains(text(),'Open')]"));
			tu.waitUntilVisible(taskStatusOpen,10);
			List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
			int rowcount = rows.size();
			int selectedCount = 0;
			for (int i = 1; i < rowcount; i++) {
				WebElement taskStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
				if (!(taskStatus.getText().equalsIgnoreCase("Closed"))) {
					WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
					taskId= getTask.getText();
					break;
				}
			}
			Click(findTaskPageobject.quickEdit);
			tu.waitFor(3);
			try{
				String timetracking = "Time tracking is started!";
				tu.handlingAlert(timetracking);
			}catch(Exception e){
			}
			tu.waitFor(3);
			atc.InfoSteps("Verify that the user is able to add/delete  the ‘Attachments”  in the Edit Task screen");
			TestUtility.scrollTo(taskSummaryPageobject.Attachments,getDriver());
			tu.waitFor(6);
			TestUtility.fileUpload(taskSummaryPageobject.btnChooseFile,filepath);
			atc.PassSteps("User is able to upload file");
			tu.waitFor(6);
			try {
				Click(taskSummaryPageobject.textNotifyClient);
				tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked,5);
			}catch (Exception e){
				Click(taskSummaryPageobject.textNotifyClient);
			}
			TestUtility.scrollTo(taskSummaryPageobject.updateSummaryandDescription,getDriver());
			tu.waitFor(7);
			Click(taskSummaryPageobject.updateSummaryandDescription);
			tu.waitFor(9);
			try{
				String taskAdded = "Task edited successfully";
				tu.handlingAlert(taskAdded);
			}catch(Exception e){
			}
			tu.waitFor(3);
			atc.PassSteps("Task edited successfully");
			tu.waitFor(3);
			TestUtility.scrollTo(taskSummaryPageobject.headingAttachment,getDriver());
			tu.waitFor(5);
			tu.waitFor(2);
			try {
				Click(taskSummaryPageobject.btnAttachmentSectionExpand);
				Click(taskSummaryPageobject.btnAttachmentSectionExpand);
			}catch(Exception e){
				taskSummaryPageobject.btnAttachmentSectionExpand.click();
				taskSummaryPageobject.btnAttachmentSectionExpand.click();
			}
			tu.waitFor(5);
			WebElement attchedFileDel=getDriver().findElement(By.xpath("(//a[contains(text(),'"+file+"')]/../..//a[@title='Delete'])[1]"));
			tu.waitFor(3);
			Click(attchedFileDel);
			tu.waitFor(9);
			try{
				String taskdeleted = "Are you sure you want to delete?";
				tu.handlingAlert(taskdeleted);
			}catch(Exception e){
			}
			tu.waitFor(3);
			tu.handlingAlert("Record deleted successfully");
			atc.PassSteps("Task deleted successfully");
		}catch (Exception ex) {
			atc.FailSteps("User is unable to add/delete  the ‘Attachments”  in the Edit Task screen on clicking the ‘Edit Task’ icon. Exception : " + ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
		}
	}

	static String taskId;

	public void testUserIsAbletoReplayReplayAllForwardToThecommentsInEditTaskScreen() {
		try{
			navigateToFindTasks();
			tu.waitUntilVisible(findTaskPageobject.getFirstTask,30);
			List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
			int rowcount = rows.size();
			int selectedCount = 0;
			Input(findTaskPageobject.search, "Open");
			tu.waitFor(5);
			WebElement taskStatusOpen = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]/td[9][contains(text(),'Open')]"));
			tu.waitUntilVisible(taskStatusOpen,10);
			for (int i = 1; i < rowcount; i++) {
				WebElement taskStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
				if (!(taskStatus.getText().equalsIgnoreCase("Closed"))) {
					WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
					taskId= getTask.getText();
					break;
				}
			}
			atc.InfoSteps("Enter the Task ID");
			Input(findTaskPageobject.search, taskId);
			tu.waitUntilVisible(findTaskPageobject.searchResult,30);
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
			TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
			tu.waitFor(3);
			String msg="Task updated successfully";
			testReply("abc@wns.com","xyz@wns.com","testreply@wns.com","testattach",msg);
			testReplyAll("abc@wns.com","xyz@wns.com","testreply@wns.com","testattach",msg);
			testForward("abc@wns.com","xyz@wns.com","testreply@wns.com","testattach",msg);
		}catch (Exception ex) {
			atc.FailSteps("User is unable to Reply/ReplyALL/Forward/Comments to  the ‘Comments’  in the Edit Task screen. Exception : " + ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
		}
	}

	public void mailData(String cc,String bcc,String comment){
		try{
			extentTest.log(Status.INFO, "Enter CC details");
			Allure.step("Enter CC details");
			log.info("Enter CC details");
			Input(taskSummaryPageobject.textCC,cc);
			extentTest.log(Status.INFO, "Enter To details");
			Allure.step("Enter BCC details");
			log.info("Enter BCC details");
			Input(taskSummaryPageobject.textBCC,bcc);
			String comments =taskSummaryPageobject.textAreaComments.getText();
			extentTest.log(Status.PASS, "Existing Comments:"+comments);
			Allure.step("Existing Comments:"+comments,io.qameta.allure.model.Status.PASSED);
			log.info("Existing Comments:"+comments);
			extentTest.log(Status.INFO, "Update Body of the email");
			Allure.step("Update Body of the email");
			log.info("Update Body of the email");
			Input(taskSummaryPageobject.textAreaComments,comment);
			TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply,getDriver());
		}catch(Exception ex) {
			extentTest.log(Status.FAIL, "User is unable to enter the mail data. Exception : " + ex.getMessage());
			Allure.step("User is unable to enter the mail data. Exception : " + ex.getMessage(),io.qameta.allure.model.Status.FAILED);
			log.info(ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
		}
	}

	public boolean testReply(String to,String cc,String bcc,String comment,String msg) {
		try{
			tu.waitFor(3);
			tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
			TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
			TestUtility.scrollTo(taskSummaryPageobject.btnReply,getDriver());
			tu.waitFor(2);
			extentTest.log(Status.INFO, "Click on Reply");
			Allure.step("Click on Reply");
			log.info("Click on Reply");
			Click(taskSummaryPageobject.btnReply);
			tu.waitUntilVisible(taskSummaryPageobject.btnUpdateReply,30);
			extentTest.log(Status.INFO, "Enter To details");
			Allure.step("Enter To details");
			log.info("Enter To details");
			Input(taskSummaryPageobject.textTo,to);
			mailData(cc,bcc,comment);
			TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply,getDriver());
			tu.waitFor(2);
			extentTest.log(Status.INFO, "Click on Update");
			Allure.step("Click on Update");
			log.info("Click on Update");
			Click(taskSummaryPageobject.btnUpdateReply);
			extentTest.log(Status.INFO, "Check for the alert pop up");
			Allure.step("Check for the alert pop up");
			log.info("Check for the alert pop up");
			try{
				tu.handlingAlert(msg);
			}catch(Exception e){
			}
			tu.waitFor(3);
			extentTest.log(Status.PASS, "Reply added successfully");
			Allure.step("Reply added successfully",io.qameta.allure.model.Status.PASSED);
			log.info("Reply added successfully");
			tu.waitUntilVisible(taskSummaryPageobject.btnComments,30);
			elementDisplay(taskSummaryPageobject.textMailActions,"Task Details-Action Taken");
			return isDisplayed(taskSummaryPageobject.btnComments);
		}catch (Exception ex) {
			extentTest.log(Status.FAIL, "User is unable to send a reply mail. Exception : " + ex.getMessage());
			Allure.step("User is unable to send a reply mail. Exception : " + ex.getMessage(),io.qameta.allure.model.Status.FAILED);
			log.info(ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
			return false;
		}
	}

	public boolean testReplyAll(String to,String cc,String bcc,String comment,String msg) {
		try{
			tu.waitFor(5);
			tu.waitFor(3);
			tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
			TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
			TestUtility.scrollTo(taskSummaryPageobject.btnReplyAll,getDriver());
			tu.waitFor(2);
			extentTest.log(Status.INFO, "Click on Reply All");
			Allure.step("Click on Reply All");
			log.info("Click on Reply All");
			Click(taskSummaryPageobject.btnReplyAll);
			tu.waitUntilVisible(taskSummaryPageobject.btnUpdateReply,30);
			mailData(cc,bcc,comment);
			TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply,getDriver());
			tu.waitFor(2);
			extentTest.log(Status.INFO, "Click on Update");
			Allure.step("Click on Update");
			log.info("Click on Update");
			TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply,getDriver());
			Click(taskSummaryPageobject.btnUpdateReply);
			extentTest.log(Status.INFO, "Check for the alert pop up");
			Allure.step("Check for the alert pop up");
			log.info("Check for the alert pop up");
			try{
				tu.handlingAlert(msg);
			}catch(Exception e){
			}
			tu.waitFor(3);
			extentTest.log(Status.PASS, "Reply All done successfully");
			Allure.step("Reply All done successfully",io.qameta.allure.model.Status.PASSED);
			log.info("Reply All done successfully");
			tu.waitUntilVisible(taskSummaryPageobject.btnComments,30);
			elementDisplay(taskSummaryPageobject.textMailActions,"Task Details-Action Taken");
			return isDisplayed(taskSummaryPageobject.btnComments);
		}catch (Exception ex) {
			extentTest.log(Status.FAIL, "User is unable to send a reply all mail. Exception : " + ex.getMessage());
			Allure.step("User is unable to send a reply all mail. Exception : " + ex.getMessage(),io.qameta.allure.model.Status.FAILED);
			log.info(ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
			return false;
		}
	}

	public boolean testForward(String to,String cc,String bcc,String comment,String msg) {
		try{
			tu.waitFor(3);
			tu.waitUntilVisible(taskSummaryPageobject.pageTaskSummary,30);
			TestUtility.scrollTo(taskSummaryPageobject.btnUpdate,getDriver());
			TestUtility.scrollTo(taskSummaryPageobject.btnForward,getDriver());
			tu.waitFor(2);
			extentTest.log(Status.INFO, "Click on Forward");
			Allure.step("Click on Forward");
			log.info("Click on Forward");
			Click(taskSummaryPageobject.btnForward);
			tu.waitUntilVisible(taskSummaryPageobject.btnUpdateReply,30);
			extentTest.log(Status.INFO, "Enter To details");
			Allure.step("Enter To details");
			log.info("Enter To details");
			Input(taskSummaryPageobject.textTo,to);
			mailData(cc,bcc,comment);
			TestUtility.scrollTo(taskSummaryPageobject.btnUpdateReply,getDriver());
			tu.waitFor(2);
			extentTest.log(Status.INFO, "Click on Update");
			Allure.step("Click on Update");
			log.info("Click on Update");
			Click(taskSummaryPageobject.btnUpdateReply);
			extentTest.log(Status.INFO, "Check for the alert pop up");
			Allure.step("Check for the alert pop up");
			log.info("Check for the alert pop up");
			try{
				tu.handlingAlert(msg);
			}catch(Exception e){
			}
			tu.waitFor(3);
			extentTest.log(Status.PASS, "Forward done successfully");
			Allure.step("Forward done successfully",io.qameta.allure.model.Status.PASSED);
			log.info("Forward done successfully");
			tu.waitUntilVisible(taskSummaryPageobject.btnComments,30);
			elementDisplay(taskSummaryPageobject.textMailActions,"Task Details-Action Taken");
			return isDisplayed(taskSummaryPageobject.btnComments);
		}catch (Exception ex) {
			extentTest.log(Status.FAIL, "User is unable to send a Forward mail. Exception : " + ex.getMessage());
			Allure.step("User is unable to send a Forward mail. Exception : " + ex.getMessage(),io.qameta.allure.model.Status.FAILED);
			log.info(ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
			return false;
		}
	}

	public void testUserIsAbletoEditTheEditableFiledsUnderTheTaskAttributeSection() {
		try {
			navigateToFindTasks();
			tu.waitUntilVisible(findTaskPageobject.getFirstTask,30);
			Input(findTaskPageobject.search, "Open");
			tu.waitFor(5);
			WebElement taskStatusOpen = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[1]/td[9][contains(text(),'Open')]"));
			tu.waitUntilVisible(taskStatusOpen,10);
			List<WebElement> rows = getDriver().findElements(By.xpath("//table[@id='TaskPicker']//tbody/tr"));
			int rowcount = rows.size();
			int selectedCount = 0;
			for (int i = 1; i < rowcount; i++) {
				WebElement taskStatus = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]/td[9]"));
				if (!(taskStatus.getText().equalsIgnoreCase("Closed"))) {
					WebElement getTask = getDriver().findElement(By.xpath("//table[@id='TaskPicker']//tbody/tr[" + i + "]//td[contains(@class,'Task')]"));
					taskId= getTask.getText();
					break;
				}
			}
			Click(findTaskPageobject.quickEdit);
			tu.waitFor(3);
			atc.PassSteps("User is able to click On Edit Task Icon");
			tu.waitFor(3);
			try{
				String timetracking = "Time tracking is started!";
				tu.handlingAlert(timetracking);
			}catch(Exception e){
			}
			Input(findTaskPageobject.textClientID, "12345");
			atc.InfoSteps("user has  entered client ID  In Client ID Field");
			tu.waitFor(3);
			selectValueFromDropDown(taskSummaryPageobject.selectPriority, "Low");
			atc.InfoSteps("user has selected Low as priority from Priority DropDown ");
			tu.waitFor(3);
			TestUtility.scrollTo(taskSummaryPageobject.Attachments, getDriver());
			tu.waitFor(6);
			try {
				Click(taskSummaryPageobject.textNotifyClient);
				tu.waitUntilVisible(taskSummaryPageobject.notifyClientChecked,5);
			}catch (Exception e){
				Click(taskSummaryPageobject.textNotifyClient);
			}
			TestUtility.scrollTo(taskSummaryPageobject.Attachments, getDriver());
			tu.waitFor(3);
			Click(taskSummaryPageobject.updateSummaryandDescription);
			tu.waitFor(9);
			try{
				String expectedAlertMsg = "Task edited successfully";
				Alert alert = driver.switchTo().alert();
				// Capturing alert message.
				String alertMessage = driver.switchTo().alert().getText();
				System.out.println(alertMessage);
				tu.waitFor(3);
				if (alertMessage.equalsIgnoreCase(expectedAlertMsg))
				{
					atc.PassSteps("user is able to edit editable fields under the task Attribute section ");
				}else{
					atc.FailSteps("user is not able to edit editable fields under the task Attribute section  ");
				}
				String taskedited = "Task edited successfully";
				tu.handlingAlert(taskedited);
			}catch(Exception e){
			}
			atc.PassSteps("User is able to edit editable fields under the Task attribute section");
		}catch (Exception ex) {
			atc.FailSteps("User is unable to edit editable fields under the Task attribute section. Exception : " + ex.getMessage());
			Assert.fail(ex.getMessage()+"/n"+ex.getStackTrace()+"/n");
		}
	}
}