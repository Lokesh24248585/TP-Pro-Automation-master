package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class ResetPageObject {

    @FindBy(xpath = "//span[@class='field-validation-error'][contains(text(),'Please ')]")
    public WebElement textMandatoryFieldsError;

    @FindBy(xpath = "//button[@id='btnReset']")
    public WebElement btnReset;

    @FindBy(xpath = "//input[@id='txtUserID']")
    public WebElement userReset;

    @FindBy(xpath = "//button[@id='btnCancel']")
    public WebElement btnCancel;

    @FindBy(xpath = "//input[@id='txtEmailID']")
    public WebElement resetEmail;

    public ResetPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}