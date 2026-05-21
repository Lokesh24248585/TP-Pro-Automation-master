package pageobject.tpproRoadMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class NewEmailPageObjects {

    @FindBy(xpath = "//strong[contains(text(),'Comments')]/../..//button[@id='show3'][text()='ON']")
    public WebElement btnON;

    @FindBy(xpath = "//input[@id='ddlCommentsTemplate']")
    public WebElement template;

    @FindBy(xpath = "//span[contains(text(),'Template Not Configured')]")
    public WebElement notConfiguredtemplate;

    @FindBy(xpath = "//span[contains(text(),'Acknowledgement Email')]")
    public WebElement autoAcknowledgeMail;

    @FindBy(xpath = "//ul[contains(@id,'comboTree')]//li[@class='ComboTreeItemChlid']")
    public List<WebElement> configuredTemplates;

    @FindBy(xpath = "//a[contains(text(),'Comment')][@class='nav-link active']")
    public WebElement activeCommentTab;

    public NewEmailPageObjects(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}