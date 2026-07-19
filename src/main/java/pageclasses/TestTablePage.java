package pageclasses;

import io.cucumber.java.eo.Se;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TestTablePage {
 WebDriver driver;
    WebDriverWait wait;

    By language=By.xpath("//input[contains(@type,'radio') and contains(@value,'Java')]");
  By level3= By.xpath("//input[contains(@type,'checkbox') and contains(@value,'Advanced')]");
    By level2= By.xpath("//input[contains(@type,'checkbox') and contains(@value,'Intermediate')]");
    By level1= By.xpath("//input[contains(@type,'checkbox') and contains(@value,'Beginner')]");

    By dropdown=By.xpath("//select[contains(@id,'sortBy')]");
  By headers=By.xpath("//table[contains(@id,'courses_table')]/descendant::tr/th");
    By rows=By.xpath("//table[contains(@id,'courses_table')]/descendant::tbody/tr");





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
    public boolean selectAndVerifylanguage() {
        WebElement radio = wait.until(ExpectedConditions.elementToBeClickable(language));

        if (!radio.isSelected()) {
            radio.click();
        }
        return radio.isSelected();
    }

    public boolean selectLevels(){
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(level1));

        WebElement checkBox1 = wait.until(
                ExpectedConditions.elementToBeClickable(level1));
        if (!checkBox1.isSelected()) {
            checkBox1.click();
        }

        WebElement checkBox2 = wait.until(
                ExpectedConditions.elementToBeClickable(level2));
        if (!checkBox2.isSelected()) {
            checkBox2.click();
        }

        WebElement checkBox3 = wait.until(
                ExpectedConditions.elementToBeClickable(level3));
        if (!checkBox3.isSelected()) {
            checkBox3.click();
        }

        return checkBox1.isSelected()
                && checkBox2.isSelected()
                && checkBox3.isSelected();
    }

    public void setDropdown(){
      Select select=new Select(driver.findElement(dropdown));
        List<WebElement>options =select.getOptions();
                select.selectByVisibleText("Level");


    }
    public boolean verifyDropDown(){
        Select select=new Select(driver.findElement(dropdown));
        String actualValue=select.getFirstSelectedOption().getText();
        return actualValue.equals("Level");
    }

    public List<Map<String,String>> getTableData(){

        List<Map<String,String>> tableData= new ArrayList<>();

        //collect header first
        wait.until(ExpectedConditions.visibilityOfElementLocated(headers));
        List<WebElement> headerData=driver.findElements(headers);

        //collect All rows
        wait.until(ExpectedConditions.visibilityOfElementLocated(rows));
        List<WebElement> rowData=driver.findElements(rows);


        System.out.println("Rows found: " + rowData.size());

        // get all rows and iterate through each row

        for(WebElement row: rowData){

            //get the cells in each row
           List<WebElement> cells= row.findElements(By.tagName("td"));

            //create map for storing header and cell data for each row
           Map<String,String> eachRowData=new LinkedHashMap<>();


           for(int i=0;i< headerData.size();i++){
               eachRowData.put(headerData.get(i).getText(),cells.get(i).getText());
           }
           tableData.add(eachRowData);

        }
        return tableData;
    }


}
