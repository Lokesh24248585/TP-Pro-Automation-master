package pageobject.MyTasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class DashBoardPageObject {

    @FindBy(xpath = "//span[@class='logo-lg']/img")
    public WebElement textHomePage;

    @FindBy(xpath = "//span[@id='spnUserName']")
    public WebElement userAccount;

    @FindBy(xpath = "//span[@id='spnUserRole']")
    public WebElement userRole;

    @FindBy(xpath = "//a[@href='/Logon/LogOff']")
    public WebElement btnSignOut;

    @FindBy(xpath = "//a[@id='SubMenu_1']")
    public WebElement lnkMyTasks;

    @FindBy(xpath = "//aside[@id='section3-sidebar']//a[contains(@class,'nav-link')]//span[normalize-space()='Task Management']")
    public WebElement lnkTaskManagement;

    @FindBy(xpath = "//section[contains(@class,'active')]//ul[@class='sidebar-menu']//a[contains(@onclick,'InvokeAction')]//span[text()='Task Management']")
    public WebElement lnkTaskManagement1;


    @FindBy(xpath = "//a[text()='Reports']")
    public WebElement lnkReports;

    @FindBy(xpath = "//a[contains(., 'Dashboards') and .//i[contains(@class, 'fa-dashboard')]]")
    public WebElement lnkDashboard;

    @FindBy(xpath = "(//a[@name=\"/ClientFeedback/GetFeedbackDashboard\"])[1]")
    public WebElement lnkRatingResponse;

    @FindBy(xpath = "//a[@id='MainMenu_257']")//
    public WebElement lnkWorkGroupLead;//old //a[@id='MainMenu_257'])[1]

    @FindBy(xpath = "//a[@id='MainMenu_259' and @name='/Portlet/Index/1']")//
    public WebElement lnkWorkGroupLead1;

    @FindBy(xpath = "(//a[@id='MainMenu_258'])[1]")
    public WebElement lnkConsultant;

    @FindBy(xpath = "//li[@class='nav-item treeview active']//a[@id='MainMenu_3']")
    public WebElement lnkCreateTask;


  /*  @FindBy(xpath = "//li[@class='nav-item treeview active']//span[contains(text(),'Task Management')]")
    public WebElement TaskManagement;*/



    @FindBy(xpath = "//div[contains(@class,'card-header')]//h5[@class='mb-0']")
    public List<WebElement> headingsPortlet;

    @FindBy(xpath = "//ul[@class='treeview-menu menu-open']//a[@id='MainMenu_4']")
    public WebElement lnkFindTasks;

    @FindBy(xpath = "//section[@id='MainMenu_1' and contains(@class,'active')]//a[@id='MainMenu_6']/span[normalize-space()='Portlet Management']")
    public WebElement lnkManagePortlet;

    @FindBy(xpath = "(//a[@id='MainMenu_259'])[1]")
    public WebElement lnkManageWLPortlet;

    @FindBy(xpath = "(//a[@id='MainMenu_260'])[1]")
    public WebElement lnkConsultantPortlet;

    @FindBy(xpath = "//h5[@class='tooltip-wrapper mb-0' and contains(text(),'Outstanding Tasks Assigned to Me')]")
    public WebElement listOutstandingTasks;

    @FindBy(xpath = "//div[@id='RenderPage']//h3")
    public WebElement portletheading;

    @FindBy(xpath = "//i[@id='iCollapse23257']")
    public WebElement btnCollapseOutstandingTasks;

    @FindBy(xpath = "//div[@id='23256#2#1']//h5[@class='tooltip-wrapper mb-0']")////h5[normalize-space()='Approaching Resolution SLA']
    public WebElement listApproachingResolutionSLA;

    @FindBy(xpath = "//i[@id='iCollapse23256']")
    public WebElement btnCollapseApproachingResolutionSLA;

    @FindBy(xpath = "//h5[@class='mb-0 tooltip-wrapper']")
    public WebElement listAgeing;

    @FindBy(xpath = "//h5[normalize-space()='Ageing']/ancestor::div[contains(@class,'box')]//button[contains(@id,'collapse')]")
    public WebElement btnCollapseAgeing;

    @FindBy(xpath = "//div[@id='23259#2#0#id']//h5[@class='tooltip-wrapper mb-0']")////h5[normalize-space()='Resource wise Task Stats']
    public WebElement listResourceWiseTasks;

    @FindBy(xpath = "//h5[normalize-space()='Resource wise Task Stats']/ancestor::div[contains(@class,'box')]//button[contains(@id,'collapse')]")
    public WebElement btnCollapseResourceWiseTasks;

    @FindBy(xpath = "//div[@id='23260#2#5']//h5[@class='tooltip-wrapper mb-0']")
    public WebElement listApproachingResponseSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/..//button[contains(@id,'collapse')]//i[@class='fa fa-angle-down']")
    public WebElement btnCollapseApproachingResponseSLA;

    @FindBy(xpath = "//h3[contains(text(),'Last 7 Days Ticket Status')]")
    public WebElement consultantBoard;

    //Outstanding Tasks Assigned To Me
    @FindBy(xpath = "//a[contains(text(),'Total Outstanding Tasks')]")
    public WebElement lnkTotalOutstandingTasks;

    @FindBy(xpath = "//a[contains(text(),'Closed')]")
    public WebElement lnkClosed;

    @FindBy(xpath = "//a[contains(text(),'In Progress')]")
    public WebElement lnkInProgress;

    @FindBy(xpath = "//a[contains(text(),'On Hold')]")
    public WebElement lnkOnHold;

    @FindBy(xpath = "//a[contains(text(),'Open')]")
    public WebElement lnkOpen;

    @FindBy(xpath = "//a[contains(text(),'Reopen')]")
    public WebElement lnkReopen;

    @FindBy(xpath = "//a[contains(text(),'Resolved')]")
    public WebElement lnkResolved;

    @FindBy(xpath = "//a[contains(text(),'Waiting on Client')]")
    public WebElement lnkWaitingOnClient;

    @FindBy(xpath = "//p[contains(normalize-space(),'Total Outstanding Tasks')]")
    public WebElement outstandingTasksAssignedPieChart;

    @FindBy(xpath = "//h3[contains(text(),'Outstanding')]/./../..//div[contains(@id,'demoPie')]//*[@fill]")
    public List<WebElement> outstandingTasksAssignedPieChartFill;

    @FindBy(xpath = "//p[contains(text(),'Total Outstanding Tasks :')]")
    public WebElement textTotalOutstandingTasks;

    @FindBy(xpath = "//h3[contains(text(),'Outstanding Tasks Assigned to Me')]/./../..//div[@class='pad-btm']//a")
    public List<WebElement> outstandingTasksAssignedLinks;

    @FindBy(xpath = "//h3[contains(text(),'Outstanding Tasks Assigned to Me')]/..//i[@class='fa fa-angle-left fa-plus']/../../..//div")
    public WebElement btnExpandOutstandingTasks;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/..//i[@class='fa fa-angle-left fa-plus']/../../..//div")
    public WebElement btnExpandApproachingResolutionSLA;

    @FindBy(xpath = "//h3[contains(text(),'Ageing')]/..//i[@class='fa fa-angle-left fa-plus']/../../..//div")
    public WebElement btnExpandOAgeing;

    @FindBy(xpath = "//h3[contains(text(),'Resource wise Task Stats')]/..//i[@class='fa fa-angle-left fa-plus']/../../..//div")
    public WebElement btnExpandResourceWiseTasks;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/..//i[@class='fa fa-angle-left fa-plus']/../../..//div")
    public WebElement btnExpandApproachingResponseSLA;

    @FindBy(xpath = "//label[normalize-space()='Select Workgroup']")
    public WebElement labelSelectWorkgroup;



    @FindBy(xpath = "//li[@id='tab1']//strong[contains(text(),'Tasks Assigned')]")
    public WebElement btnResolutionTasksAssigned;

    @FindBy(xpath = "//li[@id='tab2']//strong[contains(text(),'Tasks Unassigned')]")
    public WebElement btnResolutionTasksUnAssigned;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/./../..//div[@class='pad-btm']//a")
    public List<WebElement> approachingResolutionSLALinks;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution')]/./../..//div[contains(@id,'demoPie')]")
    public WebElement approachingResolutionSLAPieChart;

    @FindBy(xpath = " //h5[normalize-space()='Approaching Resolution SLA']/ancestor::div[contains(@class,'box')] //div[@id='tab_1' and contains(@class,'active')]//p[contains(normalize-space(),'Total Outstanding Tasks')]")
    public WebElement textResolutionTotalOutstandingTasksAssigned;

    @FindBy(xpath = "//div[@id='tab_2' and contains(@class,'active')]//p[contains(normalize-space(),'Total Outstanding Tasks')]")
    public WebElement textResolutionTotalOutstandingTasksUnAssigned;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/./../..//a[contains(text(),'Missed SLA')]")
    public List<WebElement> lnkResolutionMissedSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/./../..//a[contains(text(),'1 hour')]")
    public List<WebElement> lnkResolution1hrSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/./../..//a[contains(text(),'2 hours')]")
    public List<WebElement> lnkResolution2hrsSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/./../..//a[contains(text(),'5 hours')]")
    public List<WebElement> lnkResolution5hrsSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/./../..//a[contains(text(),'8 hours')]")
    public List<WebElement> lnkResolution8hrsSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/./../..//a[contains(text(),'24 hours')]")
    public List<WebElement> lnkResolution24hrsSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/./../..//a[contains(text(),'48 hours')]")
    public List<WebElement> lnkResolution48SLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/./../..//a[contains(text(),'72 hours')]")
    public List<WebElement> lnkResolution72hrsSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Resolution SLA')]/./../..//a[contains(text(),'96 hours')]")
    public List<WebElement> lnkResolution96hrsSLA;

    @FindBy(xpath = "//li[@id='restab1']//a")
    public WebElement btnResponseTasksAssigned;

    @FindBy(xpath = "//li[@id='restab2']//strong[contains(text(),'Tasks Unassigned')]")
    public WebElement btnResponseTasksUnAssigned;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/./../..//div[@class='pad-btm']//a")
    public List<WebElement> approachingResponseSLALinks;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response')]/./../..//div[contains(@id,'demoPie')]")
    public WebElement approachingResponseSLAPieChart;

    @FindBy(xpath = "//div[@id='restab_1']//div[contains(@class,'col-sm-5')]//p[starts-with(normalize-space(),'Total Outstanding Tasks')]")
    public WebElement textResponseTotalOutstandingTasksAssigned;

    @FindBy(xpath = "//div[@id='restab_2']//p[contains(.,'Total') and contains(.,'Outstanding') and contains(.,'Tasks')]")
    public WebElement textResponseTotalOutstandingTasksUnAssigned;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/./../..//a[contains(text(),'Missed SLA')]")
    public List<WebElement> lnkResponseMissedSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/./../..//a[contains(text(),'1 hour')]")
    public List<WebElement> lnkResponse1hrSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/./../..//a[contains(text(),'2 hours')]")
    public List<WebElement> lnkResponse2hrsSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/./../..//a[contains(text(),'5 hours')]")
    public List<WebElement> lnkResponse5hrsSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/./../..//a[contains(text(),'8 hours')]")
    public List<WebElement> lnkResponse8hrsSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/./../..//a[contains(text(),'24 hours')]")
    public List<WebElement> lnkResponse24hrsSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/./../..//a[contains(text(),'48 hours')]")
    public List<WebElement> lnkResponse48SLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/./../..//a[contains(text(),'72 hours')]")
    public List<WebElement> lnkResponse72hrsSLA;

    @FindBy(xpath = "//h3[contains(text(),'Approaching Response SLA')]/./../..//a[contains(text(),'96 hours')]")
    public List<WebElement> lnkResponse96hrsSLA;

    @FindBy(xpath = "//h5[contains(text(),'Resource wise Task Stats')]")
    public WebElement headingResourceWiseTaskStats;

    @FindBy(xpath = "//strong[contains(text(),'Today')]")
    public WebElement todayTab;

    @FindBy(xpath = "//strong[contains(text(),'Last 7 Days')]")
    public WebElement last7daystab;

    @FindBy(xpath = "//strong[contains(text(),'All')]")
    public WebElement allTab;

    @FindBy(xpath = "//div[contains(@id,'Today')]/./..//p[contains(text(),'Total Outstanding Tasks')]")
    public WebElement tasksOnTodayTab;

    @FindBy(xpath = "//div[contains(@id,'LastSevenDays')]/./..//p[contains(text(),'Total Outstanding Tasks')]")
    public WebElement tasksOnLast7daysTab;

    @FindBy(xpath = "//div[@id='Rtab_10']//p[contains(@class,'text-bold') and contains(text(),'Total Outstanding Tasks')]")
    public WebElement tasksOnAlltab;

    @FindBy(xpath = "//select[@id='ddlResourcePortletWorkGroup']//following-sibling::div//button")
    public WebElement selectWorkgroup;

    @FindBy(xpath = "//strong[normalize-space()='All']")
    public WebElement usersOnTotalTab;

    @FindBy(xpath = "//div[contains(@id,'LastSevenDays')]/./..//table//tbody//td[1]")
    public WebElement usersOnLast7daysTab;

    @FindBy(xpath = "//div[@id='tab_10']/././/table//tbody//td[1]")
    public WebElement usersOnAlltab;

    @FindBy(xpath = "//th[text()='Open']")
    public WebElement headingOpen;

    @FindBy(xpath = "//th[text()='In Progress']")
    public WebElement headingInProgress;

    @FindBy(xpath = "//th[text()='Waiting on Client']")
    public WebElement headingWaitingonClient;

    @FindBy(xpath = "//th[text()='Resolved']")
    public WebElement headingResolved;

    @FindBy(xpath = "//th[text()='Closed']")
    public WebElement headingClosed;

    @FindBy(xpath = "//div[@id='Rtab_6']//table[contains(@class,'table-bordered')]//th[normalize-space()='Reopen']")
    public WebElement headingReopened;

    @FindBy(xpath = "//div[@id='Rtab_6']//th[normalize-space()='On Hold']")
    public WebElement headingOnHold;

    @FindBy(xpath = "//div[contains(@id,'Today')]/./..//tbody/tr/td/a")
    public List<WebElement> tasksListOnTodayTab;

    @FindBy(xpath = "//div[contains(@id,'LastSevenDays')]/./..//tbody/tr/td/a")
    public List<WebElement> tasksListOnLast7daysTab;

    @FindBy(xpath = "//div[@id='tab_10']/./././/tbody/tr/td/a")
    public List<WebElement> tasksListOnAlltab;

    @FindBy(xpath = "//tbody/tr[1]/td[12]/span[1]")
    public WebElement getAssignee;

    @FindBy(xpath = "//span[@class='info-box-text']/a")
    public List<WebElement> ageingLinks;

    @FindBy(xpath = "//span[@class='info-box-number']")
    public List<WebElement> ageingLinkCount;

    @FindBy(xpath = "//span[@class=' pull-right info-box-number']")
    public List<WebElement> ageingLinkPercent;

    @FindBy(xpath = "//input[@name='MyProfile.UserName']")
    public WebElement uid;

    //Task Management

    @FindBy(xpath = "//a[contains(span, 'Task Management')]")
    public WebElement TaskManagement;

    @FindBy(xpath = "//a[normalize-space(text()) = 'Create New Task']")
    public WebElement CreateNewTask;




    public DashBoardPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}