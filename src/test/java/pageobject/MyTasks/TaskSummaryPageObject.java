package pageobject.MyTasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class TaskSummaryPageObject {

    @FindBy(xpath = "//strong[normalize-space()='Summary']")
    public WebElement pageTaskSummary;

    @FindBy(xpath = "//strong[normalize-space()='Summary']")
    public WebElement pageSummary;


    @FindBy(xpath = "//div[@class='box-header with-border sub_title card-header p-2']//h5[@class='mb-0']")
    public WebElement pageTaskSummary1;

    @FindBy(xpath = "//*[contains(text(),'Task Attributes')]")
    public WebElement headingTaskAttributes;

    @FindBy(xpath = "//h5[contains(text(), 'Attachments')]")
    public WebElement headingAttachment;

    @FindBy(xpath = "//h5[normalize-space(text())='More Details']")
    public WebElement headingMoreDetails;



    @FindBy(xpath = "//h5[normalize-space()='More Details']")
    public WebElement headingDetails;

    @FindBy(xpath = "//td[contains(@class, 'task_action_links')]")
    public WebElement actionIcons;//strong[contains(text(),'Task Summary')]/./../following-sibling::div/ul

    @FindBy(xpath = "//p[starts-with(normalize-space(),'Created On')]")
    public WebElement createdDate;//*[contains(text(),'Created Date/Time: ')]

    @FindBy(xpath = "//p[starts-with(normalize-space(),'Created On')]/following-sibling::p[1]")
    public WebElement lastUpdatedDate;

    @FindBy(xpath = "//a[contains(text(),'Comment')]")
    public WebElement commentsTab;

    @FindBy(xpath = "//a[contains(text(),'Notepad')]")
    public WebElement notepadTab;

    @FindBy(xpath = "//a[contains(text(),'Audit Trail')]")
    public WebElement auditTrailTab;

    @FindBy(xpath = "//label[contains(text(),'Task ID-')]/following-sibling::strong")
    public WebElement taskId;

    @FindBy(id = "divParentTicketId")
    public WebElement parentID;

    @FindBy(xpath = "//span[@id='spnDisplay']")
    public WebElement textDisplay;

    @FindBy(xpath = "//a[@id='RetrunSearch']")
    public WebElement btnReturnSearch;

    @FindBy(xpath = "//ul[@id='summary_list_link']//i[contains(@class,'fa-tasks')]")
    public WebElement btnLinkTask;

    @FindBy(xpath = "//ul[@id='summary_list_link']//i[contains(@class,'fa-pencil')]")
    public WebElement btnEditTask;

    @FindBy(xpath = "//i[@title='Reassign Task Within Workgroup']")
    public WebElement btnReassignWithinWG;

    @FindBy(xpath = "//i[@title='Reassign Task to new Workgroup']")
    public WebElement btnReassignToNewWG;

    @FindBy(xpath = "//i[@title=' Attach File']")
    public WebElement btnAttach;

    @FindBy(xpath = "//i[@title='Add Comments'][@class='fa fa-commenting-o']")
    public WebElement btnComments;

    @FindBy(xpath = "//strong[contains(text(),'Link Tasks')]//i[@title='Link Task ']")
    public WebElement btnLinkTasks;

    @FindBy(xpath = "//h5[text()='Link Task']")
    public WebElement pageLinkTask;

    @FindBy(xpath = "//input[@id='TaskName']")
    public WebElement textTaskName;

    @FindBy(xpath = "//input[@id='txtTaskLink']")
    public WebElement btnUpdateLinkTask;

    @FindBy(xpath = "//input[@id='txtCancelTaskLink']")
    public WebElement btnCancelLinkTask;

    @FindBy(xpath = "//spantask[contains(text(),'Task Linked')]")
    public WebElement textTaskLinked;

    @FindBy(xpath = "(//td[text()='No record found'])[1]")
    public WebElement emptyLinkTaskRecord;

    @FindBy(xpath = "//input[@id='chkNotifyClient'][@checked]")
    public WebElement notifyClientChecked;

    @FindBy(xpath = "//input[@id='chkNotifyClient']")
    public WebElement checkboxNotifyClient;

    @FindBy(xpath = "//input[@id='txtClientEmail']")
    public WebElement textClientEmail;

    @FindBy(xpath = "//input[@id='txtToMail']")
    public WebElement textTo;

    @FindBy(xpath = "//input[@id='txtCcMail']")
    public WebElement textCC;

    @FindBy(xpath = "//input[@id='txtBCcmail']")
    public WebElement textBCC;

    @FindBy(xpath = "//button[@id='txtUpdateTask']")//button[@id='txtUpdateTask']
    public WebElement btnUpdateTask;

    @FindBy(xpath = "//h5[text()='Reassign Tasks Within WorkGroup']")//button[@id='txtUpdateTask']
    public WebElement headingreassigntaskwiothinwrkgrp;

    // Assignee dropdown button
    @FindBy(xpath = "//button[@data-id='ddlAssignee']")
    public WebElement assigneeDropdown;

    // All assignee values
    @FindBy(xpath = "//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//span[@class='text']")
    public List<WebElement> assigneeOptions;


    @FindBy(xpath = "//input[@id='txtUpdateTask']")
    public WebElement btnUpdateTaskInReassignTskWthinWg;//button[@id='txtUpdateTask']

    @FindBy(xpath = "//button[@id='txtUpdateTask']")
    public WebElement btnUpdateTaskInReassignTskWthinWg1;//button[@id='txtUpdateTask']

    @FindBy(xpath = "//button[@id='txtCancelTask']")
    public WebElement btnCancelTask;

    @FindBy(xpath = "//button[text()=' Cancel']")
    public WebElement btnCancelSubtask;

    @FindBy(xpath = "//spantask[contains(text(),'Task Reassigned')]")
    public WebElement textTaskReAssigned;

    @FindBy(xpath = "//select[@name='Workgroup']")
    public WebElement selectWorkGroup;

    @FindBy(xpath = "(//select[@name='ddlTaskType'])[2]")
    public WebElement selectTaskType;

    @FindBy(xpath = "//input[@id='txtUpdateRTasks']")
    public WebElement btnUpdateReassignTask;

    @FindBy(xpath = "//input[@id='txtUpdateRTasks']")
    public WebElement btnUpdateReassignTaskNwWg;

    @FindBy(xpath = "//button[@id='txtUpdateRTasks']")
    public WebElement btnUpdateReassignTaskNwWg1;



    @FindBy(xpath = "//spanmodify[contains(text(),'Modify Workgroup')]")
    public WebElement textModifiedWorkGroup;

    @FindBy(xpath = "//h5[normalize-space()='Attach File(s)']")
    public WebElement pageAttachmentFiles;

    @FindBy(xpath = "//input[@id='file-3']")
    public WebElement btnChooseFile;

    @FindBy(xpath = "//button[@id='txtAttachFiles']")
    public WebElement btnUpdateAttachment;

    @FindBy(xpath = "//button[@id='txtCreateTask']")
    public WebElement btnCancelAttachment;

    @FindBy(xpath = "//td/*[text()='File(s) Attached']")
    public WebElement textFileAttached;

    @FindBy(xpath = "//p[contains(text(),'Attachments')]/..//i[@class='fa fa-plus']")
    public WebElement btnAttachmentSectionExpand;

    @FindBy(xpath = "(//i[@title='Reply'])[1]")
    public WebElement btnReply;

    @FindBy(xpath = "//textarea[@id='txComment']/./..//div[@class='Editor-editor']")
    public WebElement textAreaComments;

    @FindBy(xpath = "//textarea[@id='txComment']/./..//div[@class='Editor-editor']//span")
    public WebElement getComments;

    @FindBy(xpath = "//input[@id='txtUpdateReplyTask']")
    public WebElement btnUpdateReply;

    @FindBy(xpath = "//input[@id='txtCancelReplyTask']")
    public WebElement btnCancelReply;

    @FindBy(xpath = "(//i[@title='ReplyAll'])")
    public WebElement btnReplyAll;

    @FindBy(xpath = "(//i[@title='Forward'])[1]")
    public WebElement btnForward;

    @FindBy(xpath = "//spanreply[contains(text(),'Reply / Reply All / Forward')]")
    public WebElement textMailActions;

    @FindBy(xpath = "(//i[@title='Delete'])[1]")
    public WebElement btnDeleteComment;

    @FindBy(xpath = "//i[@class='fa fa-trash-o']")
    public WebElement btnDeleteTask;

    @FindBy(xpath = "//label[@for='txtWorkgroup']")
    public WebElement workGroupName;

    @FindBy(xpath = "//label[@for='lblTaskType']")
    public WebElement taskTypeName;

    @FindBy(xpath = "//label[@for='lblPriority']")
    public WebElement priorityData;

    @FindBy(xpath = "//label[@for='lblStatus']")
    public WebElement status;//label[normalize-space(text())='Status']

    @FindBy(xpath = "//label[normalize-space(text())='Status']")
    public WebElement statuslabel;


    @FindBy(xpath = "//label[@for='lblDueDate']")
    public WebElement resolutionDueDate;

    @FindBy(xpath = "//label[@for='lblResponseDueDate']")
    public WebElement responseDueDate;

    @FindBy(xpath = "//label[@for='lbltxtClientID']")
    public WebElement clientID;

    @FindBy(xpath = "//label[@for='lbltxtClientName']")
    public WebElement clientName;

    @FindBy(xpath = "//label[@for='lblClientEmail']")
    public WebElement clientEmail;

    @FindBy(xpath = "//label[@for='Assignee']/./../div/a[1]")
    public WebElement assigneeName;

    @FindBy(xpath = "//label[@for='CreatedBy']/./../div/a[1]")
    public WebElement createdBy;

    @FindBy(xpath = "//select[@id='ddlStatus']")
    public WebElement selectStatus;

    @FindBy(xpath = "//select[@id='ddlPriority']")
    public WebElement selectPriority;

    @FindBy(xpath = "//select[@id='ddlAssignee']")
    public WebElement selectAssignee;

    @FindBy(xpath = "(//strong[contains(text(),'Task Summary')]/../../following-sibling::div//label)[1]")
    public WebElement getClonedSummary;

    @FindBy(xpath = "(//p[contains(text(),'Description')]/.././following-sibling::div)[1]")
    public WebElement getClonedDescription;

    @FindBy(xpath = "//textarea[@id='Description']/./..//div[@class='Editor-editor']")
    public WebElement editDescription;

    @FindBy(xpath = "//input[@id='txtToMail']")
    public WebElement mailTo;

    @FindBy(xpath = "//textarea[@id='txComments']/./..//div[@class='Editor-editor']")
    public WebElement editComments;

    @FindBy(xpath = "//button[contains(text(),'Update')]")
    public WebElement btnUpdate;

    @FindBy(xpath = "//button[@id='btmShowReport']")
    public WebElement btnSearchAudit;

    @FindBy(xpath = "//table[@id='datatableAudtTrail']//tr")
    public List<WebElement> tableAuditTrail;

    @FindBy(xpath = "//input[@id='btnCreateNote']")
    public WebElement btnCreateNote;

        @FindBy(xpath = "//input[@id='btnSearchNote']")
    public WebElement btnSearchNote;

    @FindBy(xpath = "//select[@id='ddlNotepadCategory']//following-sibling::div//button")
    public WebElement selectNoteCategory;

    @FindBy(xpath = "//textarea[@id='txtNote']")
    public WebElement textNote;

    @FindBy(xpath = "//input[@id='filesAddNote']")
    public WebElement btnAttachNoteFile;

    @FindBy(xpath = "//button[@id='btnAddNote']")
    public WebElement btnAddNote;

    @FindBy(xpath = "//button[@id='btnCancelNote']")
    public WebElement btnCancelNote;

    @FindBy(xpath = "//span/i[@id='replicateID']")
    public WebElement btnReplicate;

    @FindBy(xpath = "//i[@class='fa red abc toggle expanded fa-minus']")
    public WebElement btnRemoveTask;

    @FindBy(xpath = "//input[@aria-controls='TaskPicker']")
    public WebElement textReplicateSearch;

    @FindBy(xpath = "//th[contains(text(),'TaskName')]")
    public WebElement columnTask;

    @FindBy(xpath = "//td[contains(text(),'Loading...')]")
    public WebElement loading;

    @FindBy(xpath = "//table[@id='TaskPicker']//td[contains(text(),'No record found')]")
    public WebElement noRecordFound;

    @FindBy(xpath = "//h4[contains(text(),'Add Note')]/./..//button[@class='close']")
    public WebElement btnCloseNote;

    @FindBy(xpath = "//table[@id='datatableNotepad']//i[@class='fa fa-paperclip']")
    public WebElement btnAttachmentConfirmation;

    @FindBy(xpath = "//span[@id='ddlAddNoteCategoryError'][contains(text(),'Please ')]")
    public WebElement textMandatoryFieldsError;

    @FindBy(xpath = "//label[@for='lblRequestReceived']")
    public WebElement textRequestReceivedDate;

    @FindBy(xpath = "//label[@for='lblSLA']")
    public WebElement textResolutionSLA;

    @FindBy(xpath = "//label[@for='lblResponseSLA']")
    public WebElement textResponseSLA;

    @FindBy(xpath = "//h5[normalize-space()='Add Comment']")
    public WebElement textAddComment;

    @FindBy(id = "liComment")
    public WebElement commentSection;

    @FindBy(xpath = "//b[contains(text(),'Notify client (Note :Comment will be sent as e-mai')]")
    public WebElement textNotifyClient;

    @FindBy(xpath = "//span[@id='spnToMailErrorEditTask'][contains(text(),'Please ')]")
    public WebElement textMandatoryEmailError;

    @FindBy(xpath = "//select[@id='ddlFollowUp']")
    public WebElement selectFollowUp;

    @FindBy(xpath = "//label[contains(text(),'Target Follow up Date')]//following-sibling::div//i[@data-date-icon='fa fa-calendar']")
    public WebElement followUpDate;

    @FindBy(xpath = "//div[@class=\"box\"]/div[2]/label")
    public WebElement summary;

    @FindBy(xpath = "//div[@class=\"box\"]/div[4]")
    public WebElement description;

    @FindBy(xpath = "//i[@title='Create Sub-Task']")
    public WebElement createSubTask;

    @FindBy(xpath = "//select[@id='ddlTaskType']")
    public WebElement tasktype;

    @FindBy(xpath = "//label[@for='lblTaskType']")
    public WebElement getchildtasktype;

    @FindBy(xpath = "//input[@id='txtClientEmail']")
    public WebElement email;

    @FindBy(xpath = "//input[@aria-controls=\"tblAgentAvailability\"]")
    public WebElement searchAgentAvailibility;

    @FindBy(xpath = "//textarea[@id='Summary']//following-sibling::div//div[@class='Editor-editor']")
    public WebElement tasksummary;

    @FindBy(xpath = "//textarea[@id='Description']//following-sibling::div//div[@class='Editor-editor']")
    public WebElement taskdescription;

    @FindBy(xpath = "(//strong[contains(text(),'Task Summary')]/./../../following-sibling::div//label)[1]")
    public WebElement parentSummary;

    @FindBy(xpath = "(//p[contains(text(),'Description')]//../following-sibling::div)[1]")
    public WebElement parentDescription;

    @FindBy(xpath = "//label[contains(text(),'Parent Task')]")
    public WebElement parentTicket;

    @FindBy(xpath = "//label[contains(text(),'Task ID-')]/../strong[contains(text(),'-')]")
    public WebElement childtaskId;

    @FindBy(xpath = "//spantask[contains(text(),'Task Created')]")
    public WebElement taskcreated;

    @FindBy(xpath = "//spantask[contains(text(),'Task Edited')]")
    public WebElement taskedited;

    @FindBy(xpath = "//div[@id='datatableNotepad_info']")
    public WebElement notePadCount;

    @FindBy(xpath = "//div[@id='datatableAudtTrail_info']")
    public WebElement auditTrailCount;

    @FindBy(xpath = "//table[@id='TaskComment']//tbody//tr")
    public List<WebElement> commentRows;

    @FindBy(xpath = "//li[@id='liPauseTimeTracking']//a//i[@class='fa fa-solid fa-pause']")
    public WebElement pauseTimer;

    @FindBy(xpath = "//li[@id='liStopTimeTracking']//a//i[@class='fa fa-solid fa-stop']")
    public WebElement stopTimer;

    @FindBy(xpath = "//div[@id='stopwatch']")
    public WebElement stopWatch;

    @FindBy(xpath = "//a//i[@class='fa fa-solid fa-play']")
    public WebElement playIcon;

    @FindBy(xpath = "//li[@id='liStartTimeTracking']//a//i[@class='fa fa-solid fa-play']")
    public WebElement startTimer;

    @FindBy(xpath = "//li[@id='liResumeTimeTracking']//a//i[@class='fa fa-solid fa-play']")
    public WebElement resumeTimer;

    @FindBy(xpath = "//a[@id='anchTimeTrackingHistory']")
    public WebElement tabTimeTracking;

    @FindBy(xpath = "//th[contains(text(),'Total Time Spent:')]")
    public WebElement totalTimer;

    @FindBy(xpath = "//table[@id='tblTimeTrackingHistory']//tbody/tr[1]/td[5]/span[1]")
    public WebElement getUser;

    @FindBy(xpath = "//table[@id='tblTimeTrackingHistory']//tbody/tr[1]/td[7]/span")
    public WebElement actionsPerformed;

    @FindBy(xpath = "//table[@id='tblTimeTrackingHistory']//th[contains(text(),'Total Time Spent:')]")
    public WebElement totalTimerFromtable;

    @FindBy(xpath = "//a[@id='anchTimeTrackingHistory']")
    public WebElement timeTrackingTab;

    @FindBy(xpath = "//a[normalize-space()='Approval History']")
    public WebElement approverHistoryTab;

    @FindBy(xpath = "//ul[@role='tablist']")
    public WebElement Description;

    @FindBy(xpath = "//button[normalize-space()='Update']")
    public WebElement updateSummaryandDescription;

    @FindBy(xpath = "//legend[normalize-space()='Attachments']")
    public WebElement Attachments;

    @FindBy(xpath = "//div[@id='divSummary']//div[@class='Editor-editor']")
    public WebElement textTaskSummary;

    @FindBy(xpath = " //label[@for='lblApprovalTrigger']")
    public WebElement txtApprovalTrigger;

    @FindBy(xpath = "//select[@id='ddlApprovalTrigger']")
    public WebElement selectApprovalTrigger;

    public TaskSummaryPageObject(WebDriver driver) {
        //PageFactory.initElements( driver, this);
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}