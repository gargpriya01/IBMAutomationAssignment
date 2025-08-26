package shadow;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class IBMAutomation {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options=new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver=new ChromeDriver(options);
        driver.get("https://www.ibm.com/in-en");
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));

        By hybricCloudMenuLocator = By.xpath("//c4d-megamenu-top-nav-menu[@menu-label='Hybrid Cloud']");
    //WebElement hybridCloudMenu=driver.findElement(hybricCloudMenuLocator);
        WebElement hybridCloudMenu= wait.until(ExpectedConditions.visibilityOfElementLocated(hybricCloudMenuLocator));
    SearchContext hybridCloudMenuShadow=hybridCloudMenu.getShadowRoot();
    By hybridCloudLinkLocator=By.cssSelector("a");
    WebElement hybridCloudMenuLink=hybridCloudMenuShadow.findElement(hybridCloudLinkLocator);
     hybridCloudMenuLink.click();

     //Thread.sleep(4000);
     By itInfrastructureLocator=By.xpath("//c4d-megamenu-category-heading[@title='IT infrastructure']");
     //WebElement itInfrastructure=driver.findElement(itInfrastructureLocator);
        WebElement itInfrastructure=wait.until(ExpectedConditions.visibilityOfElementLocated(itInfrastructureLocator));
     itInfrastructure.click();

    }
}
