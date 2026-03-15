import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import rahul.TestComponents.BaseTest;
import rahul.pageObjects.LandingPage;
import rahul.pageObjects.ProductCatalogue;
import org.testng.annotations.BeforeTest;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Test
@Listeners(rahul.TestComponents.Listeners.class)
public class StandAloneTest extends BaseTest {



    @DataProvider(name="TestData")
    public Object[][] createData() throws IOException {
        List<Map<String, String>> map = getJsonData();

        return new Object[][] {{map.get(0)}, {map.get(1)}};
    }


    public List<Map<String, String>> getJsonData() throws IOException {
        String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir") + "//src/main//resources//TestData.json"), StandardCharsets.UTF_8);
        System.out.println(jsonContent);
        ObjectMapper mapper = new ObjectMapper();
        List<Map<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<Map<String, String>>>() {});
        return data;

    }


    @Test(dataProvider = "TestData")
    public void Test1(Map<Integer, Integer> abc) throws IOException {
        System.out.println(abc.get("name"));
        String name = "ZARA COAT 3";
        getJsonData();
        LandingPage landingPage = new LandingPage(driver);
        landingPage.loginApplication("rahul2103@gmail.com", "Rahul210397*");

        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        productCatalogue.addProductToCart("ZARA COAT 3");
    }

    @Test(dependsOnMethods = {"Test1"})
    public void Test2() throws IOException {}


}
