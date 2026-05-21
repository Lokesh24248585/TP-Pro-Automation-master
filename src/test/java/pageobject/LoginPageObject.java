package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPageObject {

    //Login
    @FindBy(xpath = "//div[@class='login-box']")
    public WebElement loginPage;

    @FindBy(xpath = "//*[contains(text(),'Welcome! Sign in to get started.')]")
    public WebElement userAuthenticationLabel;

    @FindBy(xpath = "//*[text() = 'SSO Login']")
    public WebElement btnSSOLogin;

    @FindBy(xpath = "//input[@id='i0116']")
    public WebElement txtUsernameSSO;

    @FindBy(xpath = "//input[@id='idSIButton9']")
    public WebElement btnNextSSO;

    @FindBy(xpath = "//input[@type='text']")
    public WebElement txtUsernameInstasafe;

    @FindBy(xpath = "//button[normalize-space()='CONTINUE']")
    public WebElement btnContinueInstasafe;

    @FindBy(xpath = "//input[@type='password']")
    public WebElement txtPasswordInstasafe;//input[@id='idSIButton9']

    @FindBy(xpath = "//input[@id='idSIButton9']")
    public WebElement btnYesInstasafe;



    @FindBy(xpath = "//input[@type='password']")
    public WebElement txtPasswordSSO;

    @FindBy(xpath = "//input[@id='UserName']")
    public WebElement textUserName;

    @FindBy(xpath = "//input[@name='loginfmt']")
    public WebElement textEmail;

    @FindBy(how = How.NAME, using = "Password")
    public WebElement textPassword;

    @FindBy(xpath = "//select[@id='ddlUserDomainID']")
    public WebElement selectSystemAccount;

    @FindBy(how = How.XPATH, using = "//button[text()='Log In']")
    public WebElement btnSignIn;

    @FindBy(xpath = "//input[@value='Next']")
    public WebElement btnNext;

    @FindBy(xpath = "//input[@id='focususername']")
    public WebElement username;

    @FindBy(xpath = "//span[contains(text(),'CONTINUE')]/ancestor::button")
    public WebElement btnContinue;

    @FindBy(xpath = "//input[@id='focuspassword']")
    public WebElement password;

    @FindBy(xpath = "//a[contains(text(),'Forgot Password')]")
    public WebElement forgotPassword;

    @FindBy(xpath = "//input[@id='idBtn_Back']")
    public WebElement btnNo;

    @FindBy(xpath = "//input[@id='idSIButton9']")
    public WebElement btnYes;

    @FindBy(xpath = "//input[@id='KmsiCheckboxField']")
    public WebElement chkBoxdontShow;

    @FindBy(xpath = "//select[@id='ddGroupMapping']")
    public WebElement selectRoleDropdown;

    @FindBy(xpath = "//button[@id='btnSubmit']")
    public WebElement btnSubmit;

    @FindBy(xpath = "//button[@id='btnCancel']")
    public WebElement btnCancel;

    public LoginPageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}