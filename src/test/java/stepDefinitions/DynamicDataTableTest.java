package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.testng.Assert;
import pageclasses.HomePage;
import pageclasses.PracticeHomePage;
import pageclasses.TestTablePage;
import utils.ConfigReader;
import utils.DriverFactory;

import java.util.List;
import java.util.Map;

public class DynamicDataTableTest {
    HomePage page;
    PracticeHomePage practicePage;
    TestTablePage tablePage;
    @Given("the user to logged in practice page to test table")
    public void the_user_to_logged_in_practice_page_to_test_table() {
        page=new HomePage(DriverFactory.getDriver());
        practicePage=new PracticeHomePage(DriverFactory.getDriver());
        tablePage= new TestTablePage(DriverFactory.getDriver());
        DriverFactory.getDriver().get(ConfigReader.getInstance().getProperty("HomepageUrl"));
        page.verifyHomePage();
        page.navigateExceptionPageLink();
        practicePage.clickTableLink();
        tablePage.verifyTableTitle();
    }

    @When("the user is able to select the table content in table page")
    public void the_user_is_able_to_select_the_table_content_in_table_page() {
        Assert.assertTrue(tablePage.selectAndVerifylanguage(),"Language is not selected");
        Assert.assertTrue(tablePage.selectLevels(),"Levels are not selected");
        tablePage.setDropdown();
        Assert.assertTrue(tablePage.verifyDropDown(),"Dropdown is not set please check");
    }

    @Then("the user is able to get the selected test table results")
    public void the_user_is_able_to_get_the_selected_test_table_results() {
        System.out.println("Inside Step Definition");

        List<Map<String, String>> table = tablePage.getTableData();

        System.out.println("Table Size : " + table.size());

        for (Map<String, String> row : table) {
            System.out.println(row);
        }
    }
}
