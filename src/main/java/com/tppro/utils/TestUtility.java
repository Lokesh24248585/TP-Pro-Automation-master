package com.tppro.utils;


import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.microsoft.playwright.Page;
import com.tppro.constants.AutomationTool;
import com.tppro.constants.Browser;
import com.tppro.constants.TestExecutionMode;
import com.tppro.core.TestManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

import javax.imageio.ImageIO;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.tppro.core.TestManager.props;
//import static java.sql.DriverManager.getDriver;


/**
 * @author PIM_TCOE_ADM
 */
public class TestUtility {
    private static Logger logger = LogManager.getLogger(TestUtility.class.getName());

    public static WebDriver getWebDriver(String browserName) {
        return WebDriverManager.getInstance(browserName).create();
    }

    static WebDriver driver = null;

    /*public static WebDriver getWebDriver(Browser browserName, TestExecutionMode executionMode,
                                         String remoteWebDriverURL) {


        switch (executionMode) {
            case Local: {
                if (browserName.toString().equalsIgnoreCase("chrome")) {
                   *//* String path = System.getProperty("user.dir")+"/Download";
                    path = path.replace("/", "\\");
                    HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
                    chromePrefs.put("profile.default_content_settings.popups", 0);
                    chromePrefs.put("download.default_directory", path);
                    chromePrefs.put("profile.password_manager_enabled", false);
                    chromePrefs.put("profile.password_manager_leak_detection", false);
                    ChromeOptions options = new ChromeOptions();
                    options.setExperimentalOption("prefs", chromePrefs);

                   System.setProperty("webdriver.http.factory", "jdk-http-client");
                  System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"//chromedriver.exe");
                   WebDriverManager.chromedriver().setup();
                    options.addArguments("--remote-allow-origins=*");
                    options.addArguments("--force-device-scale-factor=0.9");
                    driver = new ChromeDriver(options);*//*
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--remote-allow-origins=*");
                    options.addArguments("--force-device-scale-factor=0.9");

                    WebDriverManager.chromedriver()
                            .driverVersion("145.0.7632.76")
                            .setup();

                    driver = new ChromeDriver(options);

                } else {
                    driver = WebDriverManager.getInstance(browserName.toString()).create();
                }
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
                break;
            }

            case Remote:
            case Grid: {
                DesiredCapabilities dc = new DesiredCapabilities();
                dc.setCapability("browser", browserName);
                try {
                    driver = new RemoteWebDriver(new URL(remoteWebDriverURL), dc);
                } catch (MalformedURLException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }

                break;
            }
            default:
                driver = WebDriverManager.getInstance(browserName.toString()).create();
                break;
        }
        return driver;
    }*/

    public static WebDriver getWebDriver(Browser browserName, TestExecutionMode executionMode,
                                         String remoteWebDriverURL) {

        switch (executionMode) {
            case Local: {
                if (browserName.toString().equalsIgnoreCase("chrome")) {
                    // Define the absolute path to your project's Download folder
                    String downloadPath = System.getProperty("user.dir") + File.separator + "Download";

                    // Set Chrome Preferences to handle downloads automatically
                    HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
                    chromePrefs.put("profile.default_content_settings.popups", 0);
                    chromePrefs.put("download.default_directory", downloadPath);
                    chromePrefs.put("download.prompt_for_download", false);
                    chromePrefs.put("profile.password_manager_enabled", false);
                    chromePrefs.put("profile.password_manager_leak_detection", false);

                    ChromeOptions options = new ChromeOptions();
                    options.setExperimentalOption("prefs", chromePrefs);
                    options.addArguments("--remote-allow-origins=*");
                    options.addArguments("--force-device-scale-factor=0.9");

                    //HEADLESS MODE:
                   options.addArguments("--headless=new");
                    options.addArguments("--disable-gpu");
                    options.addArguments("--window-size=1920,1080");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");

                    // Setup ChromeDriver with the specific version used in your project
                    WebDriverManager.chromedriver()
                            .driverVersion("147.0.7727.56")
                            .setup();

                    driver = new ChromeDriver(options);

                } else {
                    driver = WebDriverManager.getInstance(browserName.toString()).create();
                }
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
                break;
            }

            case Remote:
            case Grid: {
                DesiredCapabilities dc = new DesiredCapabilities();
                dc.setCapability("browser", browserName);
                try {
                    driver = new RemoteWebDriver(new URL(remoteWebDriverURL), dc);
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                }
                break;
            }
            default:
                driver = WebDriverManager.getInstance(browserName.toString()).create();
                break;
        }
        return driver;
    }

    public static String extractRegex(String text, String regexPattern) {
        String result = "";
        try {
            if (text != null && !text.isEmpty()) {
                Pattern pattern = Pattern.compile(regexPattern);
                Matcher matcher = pattern.matcher(text);
                if (matcher.find()) {
                    result = matcher.group(0); // group(0) returns the entire match
                }
            }
        } catch (Exception e) {
            System.err.println("Error during Regex Extraction: " + e.getMessage());
        }
        return result;
    }

    public static Properties getTestConfig(String filename) {
        Properties prop = new Properties();
        try {
            FileInputStream file = new FileInputStream(filename);
            try {
                prop.load(file);
            } catch (IOException e) {
                e.printStackTrace();
            }

        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            logger.debug(ex);
        }
        return prop;
    }

    public String GetPropertyValue(Properties properties, String key) {
        return properties.getProperty(key);
    }

    public static void takeScreenShot(ITestResult result, Path Destination) throws Exception {
        ITestContext context = result.getTestContext();
        WebDriver driver = (WebDriver) context.getAttribute("driver");
        // System.out.println("getName() " + result.getName());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File screenshotFile = ts.getScreenshotAs(OutputType.FILE);
        try {
            Files.move(screenshotFile.toPath(), Destination, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception ex) {
            ex.printStackTrace();
            logger.debug(ex);
        }

    }

    public static Browser getBrowser(String browserName) {

        try {
            browserName = browserName.toLowerCase();
            return Browser.valueOf(browserName);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }

    }
//	public static void getAllTestNGMethods()
//	{
//		TestNG tng  = new TestNG();
//		TestMethodExtractor tle = new TestMethodExtractor();
//		tng.addListener(tle);
//		TestListenerAdapter tla = new TestListenerAdapter();
//		tng.addListener(tla);
//		tng.run();
//	}

    public static String getScreenShot(ITestResult Result, Properties props) throws Exception {
        var automationTool = (AutomationTool) Result.getTestContext().getAttribute("AutomationTool");
        Path destination;
        destination = Paths
                .get(props.getProperty("testResultOutputDirectory") + Result.getName() + "_" + "screenshot.png");
        // TestUtility.takeScreenShot(Result, destination);

        File destFile = null;
        String path = null;
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");
        String name=Result.getMethod().getMethodName();
        String filename = "";
        switch (automationTool) {
            case SELENIUM:
                WebDriver driver = (WebDriver) Result.getTestContext().getAttribute("driver");
                File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                try {
                    String reportDirectory = new File(System.getProperty("user.dir")).getAbsolutePath()
                            + "\\test_result\\";
                    //	String reportDirectory = String.valueOf(new File(TestManager.reportDirectpath));
                    filename =  name+"_"+formater.format(calendar.getTime()) + ".png";
                    //	path = reportDirectory + filename;
                    path = TestManager.reportDirectpath + "/" + filename;
                    destFile = new File(
                            (String) path);
                    FileUtils.copyFile(scrFile, destFile);
                } catch (Exception e) {
                    throw e;
                }
                break;
            case PLAYWRIGHT: {
                try {
                    Page page = (Page) Result.getTestContext().getAttribute("driver");
                    destination = Paths.get(
                            props.getProperty("testResultOutputDirectory") + Result.getName() + "_" + "screenshot.png");
                    byte[] screenshotfile = page
                            .screenshot(new Page.ScreenshotOptions().setPath(destination).setFullPage(true));

                    FileOutputStream out = new FileOutputStream(destination.toString());
                    out.write(screenshotfile);
                    out.close();
                } catch (Exception ex) {
                    // TODO Auto-generated catch block
                    ex.printStackTrace();
                    logger.debug(ex);
                }
                break;
            }
            default: {

            }

        }
        return filename;
    }

    public static void sendMail(Properties props) {
        String recipient = props.getProperty("emailAddress");
        String sender = "Karri@wns.com";
        Properties properties = System.getProperties();
        properties.setProperty("mail.smtp.host", props.getProperty("emailSMTPServer"));
        Session session = Session.getDefaultInstance(properties);

        try {
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(sender));
            // message.addRecipient(Message.RecipientType.TO, new
            // InternetAddress(recipient));
            message.setSubject("ETAF - Automation Test Result");

            message.addRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));

            // message.setText("Attached is the test Result of the test run on " + new
            // Date());

            BodyPart messageBodyPart = new MimeBodyPart();
            messageBodyPart.setText("Attached is the test Result of the test run on " + new Date());

            MimeBodyPart attachmentPart = new MimeBodyPart();
            File file = new File(
                    props.getProperty("testResultOutputDirectory") + props.getProperty("extentResultMainHtmlFileName"));

            //if (file.exists()) {
            attachmentPart.attachFile(props.getProperty("testResultOutputDirectory")
                    + props.getProperty("extentResultMainHtmlFileName"));

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart);
            multipart.addBodyPart(attachmentPart);

            message.setContent(multipart);
            //}
            Transport.send(message);
        } catch (Exception ex) {
            ex.printStackTrace();
            logger.debug(ex);
        }

    }




    public static void setPropertyFileData(String key, String value) {

        String path = System.getProperty("user.dir") + "/src/test/java/testData/runTimeTestData.properties";
        try {
            FileInputStream in = new FileInputStream(path);
            Properties props = new Properties();
            props.load(in);
            in.close();

            FileOutputStream out = new FileOutputStream(path);
            props.setProperty(key, value);
            props.store(out, null);
            out.close();
        } catch (Exception e) {

        }
    }

    public static String getPropertyFileData(String key) {

        Properties prop = new Properties();
        try {
            FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "/src/test/java/testData/runTimeTestData.properties");
            try {
                prop.load(file);
            } catch (IOException e) {
                e.printStackTrace();
            }

        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            logger.debug(ex);
        }
        return prop.getProperty(key);
    }

    public Map<String, String> readLocatorsFromExcel(String sheetName, String locatorName) {
        Map<String, String> rowData = null;
        rowData = new LinkedHashMap<String, String>();
        File f = new File("src\\test\\resources\\Locators.xlsx");
        InputStream is = null;

        try {
            is = new FileInputStream(f);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }

        Workbook book = null;
        try {
            book = new XSSFWorkbook(is);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        Map<Integer, Map<String, String>> sheetData = new LinkedHashMap<Integer, Map<String, String>>();
        Sheet sheet = book.getSheet(sheetName);
        String value = "";
        for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
            Row currRow = sheet.getRow(i);
            if (null == currRow)
                continue;
            int colCount = sheet.getRow(0).getLastCellNum();
            for (int j = 0; j < colCount; j++) {
                String header = sheet.getRow(0).getCell(j).getStringCellValue();
                Cell currCell = currRow.getCell(j);
                if (currRow.getCell(0).getStringCellValue().equalsIgnoreCase(locatorName)) {
                    if (null != currCell) {
                        //currCell.setCellType(CellType.STRING);
                        value = currCell.getStringCellValue();
                        rowData.put(header, value);
                    }
                }
            }
            sheetData.put(Integer.valueOf(i), rowData);
        }
        return rowData;
    }

    // To call the below function use below syntax
    //WebElement element = TestUtility.getWebElementFromTable(tc.getDriver(),"//table/tbody", 2, 10,1,3, "Test Main Category18112022");
    // System.out.println(element.getText());

    public static WebElement getWebElementFromTable(WebDriver driver, String tableXpath, int startRowNum, int endRowNum,
                                                    int startcolNum, int endColNum, String textTobeFound) {
        WebElement webelement = null;
        Boolean elementFound = false;
        for (int rownum = startRowNum; rownum <= endRowNum; rownum++) {
            for (int colnum = startcolNum; colnum <= endColNum; colnum++) {
                String element = tableXpath + "/tr[" + rownum + "]/td[" + colnum + "]";
                webelement = driver.findElement(By.xpath(element));
                try {
                    if (webelement != null && webelement.getText().toUpperCase().equals(textTobeFound.toUpperCase())) {
                        elementFound = true;
                        break;
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    return null;
                }
            }
            if (elementFound) break;
        }
        return webelement;
    }

///////////////////////////////////////common utils//////////////////////////////////////

    public void mousehoverwithElement(WebElement st1) {
        Actions a = new Actions(driver);
        WebElement we = st1;
        a.moveToElement(we).build().perform();
    }

    public void waitUntilPresence(By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public String getAttribute(String attribute, WebElement we) {
        String attributeVal = null;
        attributeVal = we.getAttribute(attribute);
        return attributeVal;
    }

    public static void jsClick(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;

            js.executeScript("arguments[0].scrollIntoView(true);", element);
            js.executeScript("arguments[0].click();", element);

        } catch (Exception e) {
            throw new RuntimeException("JS click failed on element: " + element, e);
        }
    }

    public static void scrollToBottom1(){
    ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");}

    public static void scrollTo(WebElement we, WebDriver driver) {
        try {
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            jse.executeScript("arguments[0].scrollIntoView()", we);

        } catch (Exception e) {

        }
    }

    public static void pagescroll(int i) {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0," + i + ")", "");
    }

    public void switchNewTab(){
        ArrayList<String> newTb = new ArrayList<String>(driver.getWindowHandles());
        //switch to new tab
        driver.switchTo().window(newTb.get(1));
        System.out.println("Page title of new tab: " + driver.getTitle());
    }

    public void switchOldTab(){
        ArrayList<String> newTb = new ArrayList<String>(driver.getWindowHandles());
        //switch to new tab
        driver.switchTo().window(newTb.get(0));
        System.out.println("Page title of new tab: " + driver.getTitle());
    }

    public void openNewTab(){
        try {
            Thread.sleep(5000);
            JavascriptExecutor js = (JavascriptExecutor)driver;
            js.executeScript("window.open();");
            Thread.sleep(5000);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public boolean handlingAlert(String expectText) {
        Alert alert = driver.switchTo().alert();
        boolean status = false;
        // Capturing alert message.
        String alertMessage = driver.switchTo().alert().getText().toUpperCase();
        System.out.println(alertMessage);
        if (alertMessage.contains(expectText.toUpperCase())) {

            alert.accept();
            status = true;
        } else {
            alert.accept();
            status = false;

        }
        return status;
    }
    public boolean handlingAlertDismiss(String expectText) {
        Alert alert = driver.switchTo().alert();
        boolean status = false;
        // Capturing alert message.
        String alertMessage = driver.switchTo().alert().getText().toUpperCase();
        System.out.println(alertMessage);
        if (alertMessage.contains(expectText.toUpperCase())) {
            alert.dismiss();
            status = true;
        }
        return status;
    }

    public String handlingAlertAccept() {
        waitFor(2);
        Alert alert = driver.switchTo().alert();
        boolean status = false;
        String txt = alert.getText();
        System.out.println(txt);
        // Capturing alert message.
            alert.accept();
        waitFor(2);
        return txt;
    }

    public static void clickAllowViaRobot() {
        try {
            Robot robot = new Robot();
            robot.delay(2000); // Wait for the pop-up to appear

            // Press TAB to move focus to 'Allow' button (often requires 2-3 tabs)
            robot.keyPress(KeyEvent.VK_TAB);
            robot.keyRelease(KeyEvent.VK_TAB);

            // Press ENTER to click the focused button
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }





    /*public static void handleCloudflareCaptcha(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            // 1. Switch to the Turnstile iframe
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//iframe[contains(@title, 'Cloudflare Turnstile')]")));
            driver.switchTo().frame(iframe);

            // 2. Click the checkbox via JavaScript (bypasses Shadow Root issues)
            ((JavascriptExecutor) driver).executeScript(
                    "const el = document.querySelector('input[type=\"checkbox\"]') || document.querySelector('label.cb-lb');" +
                            "if(el) el.click();"
            );

            // 3. Wait for the "Success!" state shown in your images
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[contains(text(), 'Success!')]")));

        } catch (Exception e) {
            System.out.println("Cloudflare check failed or was already verified: " + e.getMessage());
        } finally {
            // 4. Always return to the main page content
            driver.switchTo().defaultContent();
        }
    }*/

    public static void ScrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo({top: 0, behavior: 'smooth'});");
    }


    public static void clickCloudflareCheckbox(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            // 1. Switch to the iframe identified in your screenshot (image_8a44e7.png)
            WebElement cfIframe = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//iframe[contains(@src, 'cloudflare') or contains(@title, 'Turnstile')]")));
            driver.switchTo().frame(cfIframe);

            // 2. JavaScript to bypass the 'closed' shadow root and click the checkbox
            // We target the label wrapper 'cb-lb' which triggers the checkbox in Turnstile
            String jsClick =
                    "var label = document.querySelector('label.cb-lb');" +
                            "if (label) { label.click(); return true; }" +
                            "var check = document.querySelector('input[type=\"checkbox\"]');" +
                            "if (check) { check.click(); return true; }" +
                            "return false;";

            boolean clicked = (boolean) ((JavascriptExecutor) driver).executeScript(jsClick);

            if (clicked) {
                System.out.println("Cloudflare checkbox clicked successfully.");
            }

            // 3. Wait for the 'Success!' message shown in your image (image_888ace.png)
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[contains(text(), 'Success!')]")));

        } catch (Exception e) {
            System.err.println("Could not click Cloudflare checkbox: " + e.getMessage());
        } finally {
            // 4. Always return to the main document context
            driver.switchTo().defaultContent();
        }
    }


    public static void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void compareScreenShots(String path) throws IOException {

        BufferedImage expectedImage = ImageIO.read(new File(path));
        String actuleImageFilePath = takeScreenShot();
        System.out.println(actuleImageFilePath);
        BufferedImage actualImage = ImageIO.read(new File(actuleImageFilePath));


        ImageDiffer imgDiff = new ImageDiffer();
        ImageDiff diff = imgDiff.makeDiff(actualImage, expectedImage);
        System.out.println(diff.hasDiff());
        Assert.assertFalse(diff.hasDiff(), "Images are not Same");
    }

    public static String takeScreenShot() {

        File destFile = null;

        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");

        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String path = "";
        try {
            path = TestManager.reportDirectpath + "/" + "PASS_" + formater.format(calendar.getTime()) + ".png";
            destFile = new File(
                    (String) path);
            FileUtils.copyFile(scrFile, destFile);

        } catch (Exception e) {

        }
        return path;
    }

    ////////////////////////////////////////Assertion/////////////////////////////////

    public void validateCondition(boolean actual, boolean expected) {
        Assert.assertEquals(actual, expected);
    }

    public void validateText(String actual, String expected, String msg) {
        Assert.assertEquals(actual, expected, msg);
    }

    public static void validateIfTrue(boolean actual) {
        Assert.assertTrue(actual);
    }

    public static void validateIfTrue(boolean actual, String message) {
        Assert.assertTrue(actual, message);
    }

    public void validateNotEquals(boolean actual, boolean expected) {
        Assert.assertNotEquals(actual, expected);
    }

	/*public void validateNotEquals(int actual, int expected) {
		Assert.assertNotEquals(actual, expected);
	} */

    public void validateNotEquals(String actual, String expected, String msg) {
        Assert.assertNotEquals(actual, expected, msg);
    }

    public void validateIfFalse(boolean actual) {
        Assert.assertFalse(actual);
    }

    public void validateEquals(String actual, String expected) {
        Assert.assertEquals(actual, expected);
    }

    public void validateElement(WebElement we) {
        Assert.assertTrue(we.isDisplayed(), we.toString() + " element is not displaying");
    }


    ///////////////////////////////////////WAITS//////////////////////////////////////
    public WebElement waitVisibilityOf(By by, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    public void waitVisibilityOf(WebElement element, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitElementIsClickable(WebElement element, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForCondition(ExpectedCondition condition, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(condition);
    }

    public void waitFor(int time) {
        try {
            Thread.sleep(time * 1000);
        } catch (Exception e) {

        }
    }

    public void waitFor(String time) {
        try {
            int t = Integer.parseInt(time);
            Thread.sleep(t * 1000);
        } catch (Exception e) {

        }
    }

    public void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
                element
        );
    }

    public static void fileUpload(WebElement element, String filepath) {
        filepath = System.getProperty("user.dir") + filepath;
        filepath = filepath.replace("/", "\\");
        element.sendKeys(filepath);
    }

    public void waitUntilVisible(WebElement element, int timeOutInSec) {
        try {
            FluentWait<WebDriver> fWait = new FluentWait<WebDriver>(driver)
                    .withTimeout(Duration.ofSeconds(timeOutInSec))
                    .pollingEvery(Duration.ofMillis(50))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);
            fWait.until(ExpectedConditions.visibilityOf(element));
        } catch (Exception e) {
            throw new RuntimeException("element is either not displayed or enabled");
        }
    }

    public void scrollToTop() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            // Arguments: 0 (x-axis), 0 (y-axis)
            js.executeScript("window.scrollTo(0, 0);");
        } catch (Exception e) {
            throw new RuntimeException("Failed to execute scroll to top: " + e.getMessage());
        }
    }

    public void waitUntilEnabled(WebElement element, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(d ->
                element.isDisplayed() &&
                        element.isEnabled()
        );
    }

    public void waitUntilClickable(WebElement element, int timeOutInSec) {
        try {
            FluentWait<WebDriver> fWait = new FluentWait<WebDriver>(driver)
                    .withTimeout(Duration.ofSeconds(timeOutInSec))
                    .pollingEvery(Duration.ofMillis(50))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);
            fWait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (Exception e) {
            throw new RuntimeException("element is either not displayed or enabled " + e.getMessage());
        }
    }

    public void waitForNotVisible(WebElement element, int timeOutInSec) {
        try {
            FluentWait<WebDriver> fWait = new FluentWait<WebDriver>(driver)
                    .withTimeout(Duration.ofSeconds(timeOutInSec))
                    .pollingEvery(Duration.ofMillis(50));
            fWait.until(ExpectedConditions.invisibilityOf(element));
        } catch (NoSuchElementException ignored) {
        } catch (TimeoutException e) {
            throw new RuntimeException("element is either not displayed or enabled");
        }
    }

    public static String takeScreenShot(String filename) {
        String path = "";
        try {
            boolean getScreenshot = Boolean.parseBoolean(props.getProperty("getScreenshot"));
            if (getScreenshot) {
                File destFile = null;
                Calendar calendar = Calendar.getInstance();
                SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");
                File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                path = TestManager.reportDirectpath + "/" + "PASS_" + filename + "_" + formater.format(calendar.getTime()) + ".png";
                destFile = new File((String) path);
                FileUtils.copyFile(scrFile, destFile);
            }
        } catch (Exception e) {

        }
        return path;
    }

    public static int getRandomNumberInRange(int min, int max) {

        if (min >= max) {
            throw new IllegalArgumentException("max must be greater than min");
        }
        Random r = new Random();
        return r.nextInt((max - min) + 1) + min;
    }

    //grange utilities

    public void fileUploadFTP(String filename) {
      //  filename =  getPropertyFileData(filename);
        try {
            String server = props.getProperty("ftpserver");
            int port = Integer.parseInt(props.getProperty("ftpport"));
            String username = props.getProperty("ftpusername");
            String password = props.getProperty("ftppassword");

            JSch jsch = new JSch();
            com.jcraft.jsch.Session session = jsch.getSession(username, server, port);
            session.setPassword(password);
            Properties config = new Properties();
            config.put("StrictHostKeyChecking", "no");
            session.setConfig(config);


            session.connect(30000);
            Channel channel = session.openChannel("sftp");
            ChannelSftp sftp = (ChannelSftp) channel;
            sftp.connect(30000);
            sftp.cd(props.getProperty("ftpPath"));

            File f1 = new File(System.getProperty("user.dir") + "\\SFTP_Files\\" + filename);
            sftp.put(new FileInputStream(f1), f1.getName());

            sftp.exit();
            session.disconnect();
            System.out.println("File uploaded");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());

        }

    }

    public String createEnterData() {
        String wiendpart=getsubstring();
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat formater = new SimpleDateFormat("ddMMyyyyhhmmss");
        String filename = "InvPaymentAck_" + formater.format(calendar.getTime())+".txt";
      //  setPropertyFileData("filename", filename);
        try {
            File myObj = new File(System.getProperty("user.dir") + "\\SFTP_Files\\" + filename);
            if (myObj.createNewFile()) {
                System.out.println("File created: " + myObj.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        try {
            FileWriter myWriter = new FileWriter(System.getProperty("user.dir") + "\\SFTP_Files\\" + filename);
            myWriter.write("041203895 4239703566     010593769631             0518220000000045000051822GMCC 124600000000-0000000" + wiendpart + "        0051822     00TIA SERVICES INC                                            5516 STANSBURY DR                                                                                   \n" +
                    "DUBLIN                      OH43017    \n" +
                    "041203895 4239703566     010593769631             0518220000000045000051822GMCC 12460000000000000000" + wiendpart + "        0051822     00TIA SERVICES INC                                            5516 STANSBURY DR                                                                                                            ");
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        return filename;
    }

    public static String getsubstring() {
      String  workitemnumber= getPropertyFileData("WorkItemNumber");
      String  WIEndPart = workitemnumber.substring(workitemnumber.length() - 5, workitemnumber.length());
        return WIEndPart;
    }

    public String gettingLatestWorkItem(List<String> workItems) {
        String latestWI = null;
        List<Integer> listwino = new ArrayList<Integer>();

        for (String wi : workItems) {
            listwino.add(Integer.parseInt(wi));
        }
        Collections.sort(listwino);
        int temp = listwino.get(listwino.size() - 1);
        System.out.println(temp);

        for (String wi : workItems) {
            if (wi.contains(String.valueOf(temp))) {
                latestWI = wi;
            }
        }
        return latestWI;
    }

    public String sendEmailGrange(String filename) {
        String recipient = props.getProperty("grangeEmail");
        String sender = props.getProperty("emailAddress");
        Properties properties = System.getProperties();
        properties.setProperty("mail.smtp.host", props.getProperty("emailSMTPServer"));
        Session session = Session.getDefaultInstance(properties);
        String emailsubject = null;
        try {
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(sender));
//			message.addRecipient(Message.RecipientType.CC, new
//					InternetAddress(sender));

            // message.addRecipient(Message.RecipientType.TO, new
            // InternetAddress(recipient));
            Calendar calendar = Calendar.getInstance();
            SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss");
            emailsubject = "Introduction Queue: " + formater.format(calendar.getTime());

          //  setPropertyFileData("emailsubject", emailsubject);
            message.setSubject(emailsubject);

            message.addRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));

            // message.setText("Attached is the test Result of the test run on " + new
            // Date());

            //  BodyPart messageBodyPart = new MimeBodyPart();
            // messageBodyPart.setText("Attached is the test Result of the test run on " + new Date());

            MimeBodyPart attachmentPart = new MimeBodyPart();
            File file = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\" + filename);

            //if (file.exists()) {
            attachmentPart.attachFile(System.getProperty("user.dir") + "\\src\\test\\resources\\" + filename);

            Multipart multipart = new MimeMultipart();
            // multipart.addBodyPart(messageBodyPart);
            multipart.addBodyPart(attachmentPart);

            message.setContent(multipart);
            //}
            Transport.send(message);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return emailsubject;
    }
    public void switchToIframe(String xpath){
        WebElement we = driver.findElement(By.xpath(xpath));
        driver.switchTo().frame(we);
    }

    public void switchToMainFrame(){
        driver.switchTo().parentFrame();
        driver.switchTo().defaultContent();
    }
    public void optionIterator(List<WebElement> options, String text) {
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(text)) {
                waitUntilClickable(option, 20);

                try {
                    waitFor(2);
                    mousehoverwithElement(option);
                    option.click();
                    waitFor(2);
                } catch (ElementClickInterceptedException e) {
                    option.click();
                }
                waitFor(3);
                break;


            }
        }
    }

    public void selectTaskType(WebElement taskTypeDropdown, String taskTypeName) {

       // atc.InfoSteps("Opening Task Type dropdown");
        taskTypeDropdown.click();

        List<WebElement> taskTypeOptions = driver.findElements(
                By.xpath("//ul[contains(@class,'multiselect-container')]//li//label")
        );

        boolean isSelected = false;

        for (WebElement option : taskTypeOptions) {
            String optionText = option.getText().trim();

           // atc.InfoSteps("Found Task Type option : " + optionText);

            if (optionText.equalsIgnoreCase(taskTypeName)) {
               // ..atc.InfoSteps("Selecting Task Type : " + optionText);
                option.click();
                isSelected = true;
                break;
            }
        }

        if (!isSelected) {
           // atc.InfoSteps("Task Type not found : " + taskTypeName);
            Assert.fail("Task Type not available in dropdown : " + taskTypeName);
        }
    }



    public void selectworkgroup(WebElement dropdown, String optionToSelect) {

       // atc.InfoSteps("Opening dropdown");

        dropdown.click();

        List<WebElement> options = driver.findElements(
                By.xpath("//ul[contains(@class,'multiselect-container')]//li//label")
        );

        boolean isFound = false;

        for (WebElement option : options) {
            String optionText = option.getText().trim();

          //  atc.InfoSteps("Checking option : " + optionText);

            if (optionText.equalsIgnoreCase(optionToSelect)) {
               // atc.InfoSteps("Selecting option : " + optionText);
                option.click();
                isFound = true;
                break;
            }
        }

        if (!isFound) {
           // atc.InfoSteps("Option NOT found : " + optionToSelect);
            Assert.fail("Workgroup not found in dropdown : " + optionToSelect);
        }
    }


    public void clickOnAlloptionIterator(List<WebElement> options){

        for (WebElement option : options) {
            option.click();
            waitFor(1);
        }
    }

    public boolean isValidFormat(String format, String value) {
        Date date = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            date = sdf.parse(value);
            if (!value.equals(sdf.format(date))) {
                date = null;
            }
        } catch (ParseException ex) {
            ex.printStackTrace();
        }
        return date != null;
    }

    public String changeDateFormat(String month, String year, String day){
        Date date = new Date(month+" "+day+" "+year);
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
        String format = formatter.format(date);
        System.out.println(format);
        return format;
    }

    public void selectFromDropdownByText(String txt, WebElement we){
        Select drp = new Select(we);
        drp.selectByVisibleText(txt);
    }

    public static String currentDate(){
        SimpleDateFormat formDate = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
        // String strDate = formDate.format(System.currentTimeMillis()); // option 1
        Date date2 = new Date();
        String strDate = formDate.format(date2);
        return strDate;
    }

    public void enterTextInTextBox(WebElement element, String text) {
        try {
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            new Actions(driver)
                    .moveToElement(element)
                    .click()
                    .keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL)
                    .sendKeys(Keys.DELETE)
                    .sendKeys(text)
                    .perform();
        }
    }



    public void clickOnJS(WebElement element){
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            String scrpt = "arguments[0].click();";
            js.executeScript(scrpt, element);
        } catch (Exception e) {
            System.out.println("Not working11");
        }
    }



}
