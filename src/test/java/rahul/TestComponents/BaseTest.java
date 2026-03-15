package rahul.TestComponents;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {

    public WebDriver driver;

    public WebDriver initializeDriver() throws IOException {

        Properties prop = new Properties();
        FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/GlobalData.properties");
        prop.load(file);
        String browserName = prop.getProperty("browser").toLowerCase();

        switch (browserName) {
            case  "firefox" -> {}
            case  "edge" -> {}
            case  "ie" -> {}
            case  "opera" -> {}
            case  "safari" -> {}
            default -> {
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
            }
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;


    }



    @BeforeMethod
    public void launchApplication() throws IOException {
        initializeDriver();
        driver.get("https://rahulshettyacademy.com/client");

    }
}
