package pageclasses;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PracticeHomePage {

    WebDriver driver;
    WebDriverWait wait;
    public PracticeHomePage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    By exceptionLink= By.xpath("//a[contains(text(),'Test Exceptions')]");
    By tableLink=By.xpath("//a[contains(text(),'Test Table')]");
    public void clickExceptionLink(){
      wait.until(ExpectedConditions.visibilityOfElementLocated(exceptionLink)).click();
    }
    public void clickTableLink(){
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(tableLink));

        wait.until(ExpectedConditions.visibilityOfElementLocated(tableLink)).click();
    }
}
