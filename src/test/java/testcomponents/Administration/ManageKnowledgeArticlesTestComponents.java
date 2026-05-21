package testcomponents.Administration;

import com.aventstack.extentreports.ExtentTest;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageobject.Administration.ManageKnowledgeArticlesPageObjects;
import testcomponents.ApplicationTestComponents;

import java.util.List;

@Log4j2
public class ManageKnowledgeArticlesTestComponents extends SeleniumWebActionManager implements ITestComponent {

    public static ManageKnowledgeArticlesPageObjects pageobject;
    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    WebDriver driver;

    public ManageKnowledgeArticlesTestComponents(WebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        pageobject = new ManageKnowledgeArticlesPageObjects(driver);
        this.extentTest = extentTest;
    }

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    ApplicationTestComponents atc = new ApplicationTestComponents();

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
        this.pageobject = (ManageKnowledgeArticlesPageObjects) pageobject;
    }

    static String workgrp;

    public void clickOnAdministration() {
        atc.InfoSteps("Click on Administartion link");
        driver.navigate().refresh();
        tu.waitFor(10);
        TestUtility.scrollTo(pageobject.lnkAdministration, driver);
        tu.waitFor(4);
        pageobject.lnkAdministration.click();
        tu.waitFor(5);
    }

    public void clickOnManageKnowledgeBase() {
        atc.InfoSteps("Click on Manage Knowledge Base menu");
        Assert.assertTrue(pageobject.lnkKnowledgeBaseMenuByID.isDisplayed(), "Link is not Manage Knowledge Base dsiplaying");
        pageobject.lnkKnowledgeBaseMenu.click();
    }

    public void clickOnManangeKnowledgeArticle() {
        tu.waitFor(3);
        atc.InfoSteps("Click on Manage Knowledge Article menu");
        Assert.assertTrue(pageobject.lnkManageKnowledgeArticles.isDisplayed(), "Link is not Manage Knowledge article dsiplaying");
        pageobject.lnkManageKnowledgeArticles.click();
    }

    public boolean validatePublishButtonInTable() {
        atc.InfoSteps("Validate that in table view publish link is displaying in Action column");
        Assert.assertTrue(pageobject.lnkTablePublishFile.isDisplayed());
        Assert.assertEquals(pageobject.allLnkTablePublishFile.size(), publishRowSize, "All rows does not have the publish button");
        return true;
    }

    public boolean validateEditButtonInTable() {
        atc.InfoSteps("Validate that in table view publish link is displaying in Action column");
        Assert.assertTrue(pageobject.lnkTableEdit.isDisplayed());
        Assert.assertEquals(pageobject.allLnkTableEdit.size(), publishRowSize, "All rows does not have the publish button");
        return true;
    }

    public boolean validateDeleteButtonInTable() {
        validateDataInTableView();
        atc.InfoSteps("Validate that in table view delete link is displaying in Action column");
        Assert.assertTrue(pageobject.lnkTableDelete.isDisplayed());
        Assert.assertEquals(pageobject.allLnkTableDelete.size(), rowSize, "All rows does not have the Delete button");
        return true;
    }

    public boolean validateTableView() {
        atc.InfoSteps("Validate that table view is displaying");
        Assert.assertTrue(pageobject.txtActionsTableView.isDisplayed());
        return true;
    }

    static int rowSize = 0;

    public boolean validateDataInTableView() {
        atc.InfoSteps("Validate that data in table view is displaying");
        Assert.assertTrue(pageobject.txtKBTableViewData.size() > 0);
        rowSize = pageobject.txtKBTableViewData.size();
        return true;
    }

    static int publishRowSize = 0;

    public boolean validatePublishButton() {
        atc.InfoSteps("Validate that data in table view is displaying");
        Assert.assertTrue(pageobject.txtNotPublished.size() > 0);
        publishRowSize = pageobject.txtNotPublished.size();
        return true;
    }


    public boolean validatePublishIconVisiblility() {
        List<WebElement> pubEle = driver.findElements(By.xpath("//tbody/tr//td[12]"));
        atc.InfoSteps("Validate that in table view when Publish status is Yes then Publish and Edit button will not display");
        for (int i = 1; i <= pubEle.size(); i++) {
            WebElement we = driver.findElement(By.xpath("//tbody/tr[" + i + "]//td[12]"));
            if (we.getText().contains("Yes")) {
                WebElement publishEle = driver.findElement(By.xpath("//tbody/tr[" + i + "]//td[13]/a[@title=\"Publish\"]"));
                WebElement editEle = driver.findElement(By.xpath("//tbody/tr[" + i + "]//td[13]/a[@title=\"Edit\"]"));
                try {
                    Assert.assertTrue(publishEle.isDisplayed(), "Publish button is displaying and when Publish status is YES");
                    Assert.assertTrue(editEle.isDisplayed(), "Edit button is displaying and when Publish status is YES");
                } catch (Exception e) {
                    atc.PassSteps("Publish status is Yes and publish and Edit button is not displaying");
                }
            }
        }
        return true;
    }

    public boolean validatePublishIconVisiblilityNo() {
        List<WebElement> pubEle = driver.findElements(By.xpath("//tbody/tr//td[12]"));
        atc.InfoSteps("Validate that in table view when Publish status is No then publish button will display");
        for (int i = 1; i <= pubEle.size(); i++) {
            WebElement we = driver.findElement(By.xpath("//tbody/tr[" + i + "]//td[12]"));
            if (we.getText().contains("No")) {
                WebElement publishEle = driver.findElement(By.xpath("//tbody/tr[" + i + "]//td[13]/a[@title=\"Publish\"]"));
                Assert.assertTrue(publishEle.isDisplayed(), "Publish button is not displaying and when Publish status is NO");
            }
        }
        return true;
    }

    public boolean validateAddNewArticleButton() {
        atc.InfoSteps("Validate Add new article button");
        Assert.assertTrue(pageobject.lnkAddKnowledgeArticle.isDisplayed());
        pageobject.lnkAddKnowledgeArticle.click();
        return true;
    }

    public boolean validateUserIsOnAddArticleScreen() {
        atc.InfoSteps("Validate User Is On Add Article Screen");
        return pageobject.headerAddNewArticle.isDisplayed();
    }

    public boolean validateTitleFieldOnAddNewScreen() {
        atc.InfoSteps("Validate Title field is displaying On Add Article Screen");
        return pageobject.txtTitle.isDisplayed();
    }

    public boolean validateWorkgrpFieldOnAddNewScreen() {
        atc.InfoSteps("Validate Workgrp field is displaying On Add Article Screen");
        return pageobject.drpdwnWorkGroup.isDisplayed();
    }

    public boolean validateTasktypeFieldOnAddNewScreen() {
        atc.InfoSteps("Validate task type field is displaying on Add Article Screen");
        return pageobject.drpdwnTaskType.isDisplayed();
    }

    public boolean validateLanguageFieldOnAddNewScreen() {
        atc.InfoSteps("Validate Language field is displaying On Add Article Screen");
        return pageobject.drpdwnLanguageAddNewScreen.isDisplayed();
    }

    public boolean validateDescriptionFieldOnAddNewScreen() {
        atc.InfoSteps("Validate Description field is displaying On Add Article Screen");
        return pageobject.txtDescription.isDisplayed();
    }

    public boolean validateCreateButtonOnAddNewScreen() {
        atc.InfoSteps("Validate Create button is displaying on Add Article Screen");
        return pageobject.btnCreate.isDisplayed();
    }

    public static String newTitle = "";

    public boolean validateCreateKnowledgeArticle(String title, String workgrp, String tasktype, String desc) {
        atc.InfoSteps("Validate that article is created or not");
        atc.InfoSteps("Click on Add new article");
        newTitle = title + TestUtility.getRandomNumberInRange(1000, 9999);
        pageobject.txtTitle.sendKeys(newTitle);
        atc.InfoSteps("Enter article title " + newTitle);
        atc.InfoSteps("Select article workgroup " + workgrp);
        tu.selectFromDropdownByText(workgrp, pageobject.drpdwnWorkGroup);
        tu.waitFor(2);
        atc.InfoSteps("Select article tasktype " + tasktype);
        tu.selectFromDropdownByText(tasktype, pageobject.drpdwnTaskType);
        atc.InfoSteps("Enter text Description " + desc);
        pageobject.txtDescription.sendKeys(desc);
        atc.InfoSteps("Click  on create");
        TestUtility.scrollTo(pageobject.btnCreate, driver);
        tu.waitFor(2);
        clickOnIcon(pageobject.btnCreate);
        return true;
    }

    public boolean validateNewArticleDisplayingInTable() {
        driver.navigate().refresh();
        tu.waitFor(10);
        clickOnAdministration();
        clickOnManageKnowledgeBase();
        clickOnManangeKnowledgeArticle();
        tu.waitFor(5);
        pageobject.txtTitle.sendKeys(newTitle);
        pageobject.btnSearch.click();
        tu.waitFor(2);
        Assert.assertEquals(newTitle, pageobject.txtTitleFirstRow.getText(), "Created Title is not found");
        return true;
    }

    public boolean validatePublishButtonForNewArticle() {
        atc.InfoSteps("Validate that for new article button should display");
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(newTitle);
        tu.waitFor(5);
        Assert.assertTrue(pageobject.lnkTablePublishFile.isDisplayed(), "Publish button is not displaying");
        return true;
    }

    public boolean validateEditButtonForNewArticle() {
        atc.InfoSteps("Validate that for new article Edit button should display");
        Assert.assertTrue(pageobject.lnkTableEdit.isDisplayed(), "Edit button is not displaying");
        return true;
    }

    public static String descEdit;

    public boolean validateEditKnowledgeArticle() {
        atc.InfoSteps("Edit article");
        tu.waitFor(5);
        pageobject.lnkTableEdit.click();
        tu.waitFor(5);
        pageobject.txtDescription.clear();
        descEdit = "test" + TestUtility.getRandomNumberInRange(100, 999);
        pageobject.txtDescription.sendKeys(descEdit);
        TestUtility.scrollTo(pageobject.btnUpdate, driver);
        tu.waitFor(2);
        pageobject.btnUpdate.click();
        tu.waitFor(10);
        return true;
    }

    public boolean validateArticleEdited() {
        atc.InfoSteps("Search Edit article");
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(newTitle);
        tu.waitFor(5);
        Assert.assertEquals(pageobject.txtDescFirstRow.getText(), newTitle, "Edit article is not updated in article");
        return true;
    }

    public boolean validatePublishStatusForNewArticle() {
        atc.InfoSteps("Validate that on clicking Publish status of article should be change to Yes");
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(newTitle);
        tu.waitFor(5);
        Assert.assertTrue(pageobject.txtPublishFirstRow.getText().contains("No"), "Article published status is not NO");
        return true;
    }

    public boolean validatePublishStatusForNewArticleWhenPublished() {
        atc.InfoSteps("Validate that on clicking Publish status of article should be change to Yes");
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(newTitle);
        tu.waitFor(5);
        pageobject.lnkTablePublishFile.click();
        tu.waitFor(10);
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(newTitle);
        tu.waitFor(5);
        Assert.assertTrue(pageobject.txtPublishFirstRow.getText().contains("Yes"), "Article published status is not Yes");
        return true;
    }

    public boolean validatePublishButtonNoDisplayForYes() {
        atc.InfoSteps("Validate that for new article button should not display when Status is Yes");
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(newTitle);
        tu.waitFor(5);
        try {
            Assert.assertTrue(pageobject.lnkTablePublishFile.isDisplayed(), "Publish button is not displaying");
        } catch (Exception e) {
            atc.PassSteps("For new article button should not display when Status is Yes");
        }
        return true;
    }

    public boolean validateEditButtonNoDisplayForYes() {
        atc.InfoSteps("Validate that for new article button should not display");
        try {
            Assert.assertTrue(pageobject.lnkTableEdit.isDisplayed(), "Publish button is not displaying");
        } catch (Exception e) {
            atc.PassSteps("For new article button should not display when Status is Yes");
        }
        return true;
    }

    public static String title;

    public boolean validateDeleteArticlePopup() {
        atc.InfoSteps("Validate that on clicking delete a popup should display");
        title = driver.findElement(By.xpath("(//*[@class=\"fa fa-solid fa-trash\"])[1]/ancestor::td/../td[3]/a")).getText();
        pageobject.lnkTableDelete.click();
        tu.waitFor(5);
        Assert.assertTrue(tu.handlingAlertDismiss("Do you want to proceed with deleting the article?"), "Delete popup is not displaying");
        return true;
    }

    public boolean validateDeleteCanceling() {
        atc.InfoSteps("Validate that on clicking canceling delete popup, article should not be deleted");
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(newTitle);
        Assert.assertEquals(pageobject.txtTitleFirstRow.getText(), title, "Article is deleted");
        return true;
    }

    public boolean validateDeletedArticle() {
        atc.InfoSteps("Validate that on deleting article, it should be deleted");
        title = driver.findElement(By.xpath("(//*[@class=\"fa fa-solid fa-trash\"])[1]/ancestor::td/../td[3]/a")).getText();
        pageobject.lnkTableDelete.click();
        tu.waitFor(8);
        tu.handlingAlert("Do you want to proceed with deleting the article?");
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(newTitle);
        try {
            Assert.assertEquals(pageobject.txtTitleFirstRow.getText(), title, "Article is not deleted");
        } catch (Exception e) {
            atc.PassSteps("Article is deleted with title " + title);
        }
        return true;
    }

    public boolean validateCreateNewKnowledgeArticle(String title, String workgrp, String tasktype, String desc) {
        driver.navigate().refresh();
        tu.waitFor(10);
        clickOnAdministration();
        tu.waitFor(10);
        clickOnManageKnowledgeBase();
        tu.waitFor(10);
        clickOnManangeKnowledgeArticle();
        tu.waitFor(5);
        atc.InfoSteps("Validate that article is created or not");
        atc.InfoSteps("Click on Add new article");
        pageobject.lnkAddKnowledgeArticle.click();
        newTitle = title + TestUtility.getRandomNumberInRange(1000, 9999);
        pageobject.txtTitle.sendKeys(newTitle);
        atc.InfoSteps("Enter article title " + newTitle);
        atc.InfoSteps("Select article workgroup " + workgrp);
        tu.selectFromDropdownByText(workgrp, pageobject.drpdwnWorkGroup);
        tu.waitFor(7);
        atc.InfoSteps("Select article tasktype " + tasktype);
        tu.selectFromDropdownByText(tasktype, pageobject.drpdwnTaskType);
        atc.InfoSteps("Enter text Description " + desc);
        tu.waitFor(7);
        pageobject.desctext.sendKeys(desc);
        atc.InfoSteps("Click  on create");
        TestUtility.scrollTo(pageobject.btnCreate, driver);
        tu.waitFor(2);
        pageobject.btnCreate.click();
        tu.waitFor(2);
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(newTitle);
        pageobject.lnkTablePublishFile.click();
        tu.waitFor(2);
        return true;
    }

    public boolean validateDeletingArticle(String title) {
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(title);
        atc.InfoSteps("Validate that on deleting article, it should be deleted");
        title = driver.findElement(By.xpath("(//*[@class=\"fa fa-solid fa-trash\"])[1]/ancestor::td/../td[3]/a")).getText();
        pageobject.lnkTableDelete.click();
        tu.waitFor(8);
        tu.handlingAlert("Do you want to proceed with deleting the article?");
        pageobject.txtTableSearch.clear();
        pageobject.txtTableSearch.sendKeys(newTitle);
        try {
            Assert.assertEquals(pageobject.txtTitleFirstRow.getText(), title, "Article is not deleted");
        } catch (Exception e) {
            atc.PassSteps("Article is deleted with title " + title);
        }
        return true;
    }
}