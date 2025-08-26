package shadow;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;

public class ShadowDomAssignment {
    public static void main(String[] args) {
        ChromeOptions options=new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver=new ChromeDriver(options);
        driver.get("https://jatin99.github.io/ShadowDomAssignment/");

        By inputTextBoxLocator=By.cssSelector("input#email");
        WebElement inputTextBox=driver.findElement(inputTextBoxLocator);
                inputTextBox.sendKeys("priyagarg34@gmail.com");

       By divHeaderLocator=By.cssSelector("div.header");
        WebElement divHeader= driver.findElement(divHeaderLocator);
        System.out.println(divHeader.getText());

        By usernameTextBoxLocator=By.cssSelector("input[name='username']");
        WebElement usernameTextBox= driver.findElement(usernameTextBoxLocator);
        usernameTextBox.sendKeys("12345");

        By submitButtonLocator=By.cssSelector("button[type='submit']");
        WebElement submitButton=driver.findElement(submitButtonLocator);
        submitButton.click();

        By divCombinedClassLocator=By.cssSelector("div.main.header");
        WebElement divCombinedClass=driver.findElement(divCombinedClassLocator);
        System.out.println(divCombinedClass.getText());

        By itemOneLocator=By.cssSelector("ul>li");
        WebElement itemOne=driver.findElement(itemOneLocator);
        System.out.println(itemOne.getText());

        List<WebElement> itemList=driver.findElements(itemOneLocator);
        System.out.println(itemList.size());

        By itemThirdLocator=By.cssSelector("ul>li:nth-child(3)");
        WebElement itemThird= driver.findElement(itemThirdLocator);
        System.out.println(itemThird.getText());

        By nestedSpanTextLocator=By.cssSelector("div>span");
        WebElement nestedSpanText=driver.findElement(nestedSpanTextLocator);
        System.out.println(nestedSpanText.getText());

        By checkBoxLocator=By.cssSelector("input:checked");
        WebElement checkBox=driver.findElement(checkBoxLocator);

        //finding the div inside the shadow dom

        By myComponentLocator = By.xpath("//my-component");
WebElement myComponent=driver.findElement(myComponentLocator);
SearchContext shadowContext=myComponent.getShadowRoot();
By shadowDivHeaderLocator=By.cssSelector("div.header");
WebElement shadowDivHeader=shadowContext.findElement(shadowDivHeaderLocator);
        System.out.println(shadowDivHeader.getText());
    }
}
