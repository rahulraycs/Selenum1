package rahul.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import rahul.TestComponents.Abstraction;

import java.util.List;

public class ProductCatalogue extends Abstraction {

    WebDriver driver;
    public ProductCatalogue(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//*[contains(@class,'mb-3')]")
    List<WebElement> productsList;

    public List<WebElement> getProductList(){

        waitForTheElementToAppear(By.xpath("//*[contains(@class,'mb-3')]"));
        return productsList;
    }

    public WebElement getProductByName(String name){
        List<WebElement> productsList = getProductList();

        WebElement ele = productsList.stream().filter(product -> product.findElement(By.xpath(".//b")).getText().equals(name)).findFirst().orElse(null);

        return ele;
    }

    public void addProductToCart(String name){
        WebElement ele = getProductByName(name);
        ele.findElement(By.xpath(".//button[text()=' Add To Cart']")).click();
        waitForTheElementToDisAppear(By.cssSelector("#toast-container"));
    }

}
