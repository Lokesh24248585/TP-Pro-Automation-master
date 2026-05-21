package pageobject.MyTasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyProfilePageObject {

    @FindBy(xpath = "//a[@name='/MyProfile/MyProfile/']")
    public WebElement menuMyProfile;

    @FindBy(xpath = "//span[@id='spnUserName']")
    public WebElement spanUserName;

    @FindBy(xpath = "//strong[contains(text(),'User Info')]")
    public WebElement tabUserInfo;

    @FindBy(xpath = "//button[contains(text(),'Change Password')]")
    public WebElement tabChangePwd;

    @FindBy(xpath = "//input[@id='txtPhoneNo']")
    public WebElement phoneNumber;

    @FindBy(xpath = "//input[@id='txtFirstName']")
    public WebElement firstName;

    @FindBy(xpath = "//input[@id='txtMiddleName']")
    public WebElement middleName;

    @FindBy(xpath = "//input[@id='txtLastName']")
    public WebElement lastName;

    @FindBy(xpath = "//label[contains(text(),'Time Zone')]//following-sibling::div//button")
    public WebElement selectTimeZone;

    @FindBy(xpath = "//input[@id='txtEmail']")
    public WebElement email;

    @FindBy(xpath = "(//button[@value='Update'])[1]")
    public WebElement btnUpdate;

    @FindBy(xpath = "//label[@for='ddlSuffix']//following-sibling::div//button")
    public WebElement selectSuffix;

    @FindBy(xpath = "(//input[@value='Cancel'])[1]")
    public WebElement btnCancel;

    @FindBy(xpath = "(//input[@value='Cancel'])[2]")
    public WebElement btnCancel2;

    @FindBy(xpath = "//label[contains(text(),'Directory')]//following-sibling::div//button/span")
    public WebElement domain;

    @FindBy(xpath = "//input[@id='MyProfile_Password']")
    public WebElement oldPassword;

    @FindBy(xpath = "//input[@id='MyProfile_NewPassword']")
    public WebElement newPassword;

    @FindBy(xpath = "//input[@id='MyProfile_ConfirmPassword']")
    public WebElement confirmPassword;

    @FindBy(xpath = "(//*[contains(@class, 'multiselect dropdown-toggle full-width btn btn-default')])[4]")
    public WebElement securityQuestionDragdown;

    @FindBy(xpath = "//label[contains(text(),'What is your nickname')]")
    public WebElement securityQuestion;

    @FindBy(xpath = "//input[@id='txtSecurityAns']")
    public WebElement securityAnswer;

    public MyProfilePageObject(WebDriver driver) {
        initElements(driver);
    }

    //@Override
    public void initElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}