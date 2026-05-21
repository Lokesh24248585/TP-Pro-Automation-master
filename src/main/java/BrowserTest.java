import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserTest {

    public static void main(String[] argc)
    {
        System.out.println("Hi");

        WebDriverManager.chromedriver()
                .driverVersion("143.0.7499.193")  // specify Chrome version
                .setup();

        WebDriver driver = new ChromeDriver();
        driver.get("https://tpprogb-uat.azurewebsites.net/");
    }
}
