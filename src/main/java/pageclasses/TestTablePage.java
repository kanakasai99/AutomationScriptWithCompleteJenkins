package pageclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TestTablePage {
 WebDriver driver;
    WebDriverWait wait;
    By language=By.xpath("//input[contains(@type,'radio') and contains(@value,'Java')]");
    public TestTablePage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));

    }
public void verifyTableTitle() {
    String tableTitle = "Test Table | Practice Test Automation";
        String actualTitle= driver.getTitle();

        wait.until(ExpectedConditions.titleIs(tableTitle));
        if(actualTitle.equals(tableTitle)){
            System.out.println("user on correct table page");
        }
        else{
            System.out.println("title not match , not on correct url");
        }
    }
    public Boolean selectAndVerifylanguage() {

        WebElement radio=driver.findElement(language);
        radio.click();
       return radio.isSelected();



    }
}
