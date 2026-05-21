package testcomponents;

import com.aventstack.extentreports.Status;
import com.tppro.core.ITestComponent;
import com.tppro.core.ITestResultManager;
import com.tppro.selenium.SeleniumWebActionManager;
import com.tppro.utils.TestUtility;
import com.aventstack.extentreports.ExtentTest;
import io.qameta.allure.Allure;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

@Log4j2
public class ApplicationTestComponents extends SeleniumWebActionManager implements ITestComponent {

    public static ITestResultManager testResultManager;
    TestUtility tu = new TestUtility();
    public static ExtentTest extentTest;

    public ITestResultManager getTestResultManager() {
        return testResultManager;
    }

    public void setTestResultManager(ITestResultManager resultManager) {
        testResultManager = resultManager;
    }

    @Override
    public <SeleniumPageObject> void setPageobject(SeleniumPageObject pageobject) {
    }

    public static boolean status = true;
    Date old = null;
    Date inputDate = null;

    public void validateDateTimeRange(String inpputdatetime) throws ParseException {
        try {
            Date currentdate = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            String format = dateFormat.format(currentdate);
            currentdate = dateFormat.parse(format);
            Calendar cal = Calendar.getInstance();
            cal.setTime(currentdate);
            cal.add(Calendar.DAY_OF_MONTH, -30);
            Date prevdate = cal.getTime();
            String format1 = dateFormat.format(prevdate);
            prevdate = dateFormat.parse(format1);
            inputDate = dateFormat.parse(inpputdatetime);
            if (inputDate.after(prevdate) && inputDate.before(currentdate)) {
                InfoSteps("PASS");
            }
        } catch (Exception e) {
        }
    }

    public String getCurrentDate() throws ParseException {
        try {
            Date currentdate = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm");
            String format = dateFormat.format(currentdate);
            System.out.println(format);
            return format;
        } catch (Exception e) {
            Date date = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm");
            String format = dateFormat.format(date);
            System.out.println(format);
            return format;
        }
    }

    public String getCurrentDateForExcel() throws ParseException {
        try {
            Date currentdate = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd-yyyy");
            String format = dateFormat.format(currentdate);
            System.out.println(format);
            return format;
        } catch (Exception e) {
            Date date = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd-yyyy");
            String format = dateFormat.format(date);
            System.out.println(format);
            return format;
        }
    }

    public void validateDateTimeOrder(String prevDate, String date) throws ParseException {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            Date inputDate = dateFormat.parse(date);
            Date earlierDate = dateFormat.parse(prevDate);
            if (earlierDate != null && inputDate.before(earlierDate)) {
            } else {
                Assert.fail(inputDate + " Not in descending order");
            }
        } catch (Exception e) {
        }
    }

    public void InfoSteps(String text) {
        extentTest.log(Status.INFO, text);
        Allure.step(text);
        log.info(text);
    }

    public void PassSteps(String text) {
        extentTest.log(Status.PASS, text);
        Allure.step(text, io.qameta.allure.model.Status.PASSED);
        log.info(text);
    }

    public void FailSteps(String text) {
        extentTest.log(Status.FAIL, text);
        Allure.step(text, io.qameta.allure.model.Status.FAILED);
        log.info(text);
    }

    public String getDateTime(String date, String hours) throws ParseException {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
            Date rdt = dateFormat.parse(date);
            System.out.println(date);
            Calendar c1 = Calendar.getInstance();
            c1.setTime(rdt);
            Calendar cal = Calendar.getInstance();
            cal.setTime(rdt);
            cal.add(Calendar.HOUR_OF_DAY, Integer.parseInt(hours));
            Date otherdate = cal.getTime();
            String date2 = String.valueOf(otherdate);
            String tokens1[] = date2.split(" ");
            Calendar c2 = Calendar.getInstance();
            c2.setTime(otherdate);

            int saturday = 0;

            while (!c1.after(c2)) {
                if (c1.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
                    saturday++;
                }
                c1.add(Calendar.DATE, 1);
            }

            int hours1 = saturday * 48;
            c2.add(Calendar.HOUR_OF_DAY, hours1);
            Date newdate = c2.getTime();
            String updatedDate = dateFormat.format(newdate);
            System.out.println(updatedDate);
            return updatedDate;

        } catch (Exception e) {
            return date;
        }
    }

    static int count = 0;

    public void selectDate(WebElement monthHeader, WebElement yearheader, String calXpath, String yearvalue, String monthvalue, String dayvalue) {
        if (count == 0) {
            TestUtility.scrollTo(monthHeader, getDriver());
            Click(monthHeader);
            tu.waitFor(1);
            Click(yearheader);
            tu.waitFor(1);
            count++;
        }
        try {
            WebElement selectYear = getDriver().findElement(By.xpath("" + calXpath + "//span[contains(@class,'year')][text() = '" + yearvalue + "']"));
            Click(selectYear);
            tu.waitFor(1);

            count = 0;
        } catch (Exception e) {
            WebElement yearPrevList = getDriver().findElement(By.xpath("(" + calXpath + "//th[@class = 'prev'])[3]"));
            Click(yearPrevList);
            tu.waitFor(1);

            selectDate(monthHeader, yearheader, calXpath, yearvalue, monthvalue, dayvalue);
        }
        tu.waitFor(1);

        WebElement selectMonth = getDriver().findElement(By.xpath("" + calXpath + "//span[contains(@class,'month')][text() = '" + monthvalue + "']"));
        Click(selectMonth);
        tu.waitFor(1);

        WebElement selectDay = getDriver().findElement(By.xpath("" + calXpath + "//td[contains(@class,'day')][text() = '" + dayvalue + "']"));
        Click(selectDay);
        tu.waitFor(1);
    }

    public String getRequiredsubstring(String text, String from, String to) {
        String str = text.substring(text.indexOf(from) + 1, text.indexOf(to));
        return str;
    }
}