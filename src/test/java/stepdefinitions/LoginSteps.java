package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import utils.DriverFactory;

import static java.sql.DriverManager.getDriver;

public class LoginSteps {

    WebDriver driver = DriverFactory.driver;

    @Given("user is on home Page")
    public void user_launches_the_application() {
        System.out.println(((RemoteWebDriver)driver).getCapabilities());
        driver.get("https://lambdatest.github.io/sample-todo-app/");

    }
    @When("^select First Item$")
    public void select_first_item() {

        driver.findElement(By.name("li1")).click();
    }

    @Then("^select second item$")
    public void select_second_item() throws InterruptedException {
        driver.findElement(By.name("li2")).click();
        driver.findElement(By.name("li3")).click();
        driver.findElement(By.name("li4")).click();

    }

    @Then("^add new item$")
    public void add_new_item() {
        WebElement text = driver.findElement(By.id("sampletodotext"));
        text.sendKeys("Yey, Let's add it to list");
        driver.findElement(By.id("addbutton")).click();
    }

    @Then("^verify added item$")
    public void verify_added_item() {
        String item = driver
                .findElement(By.xpath("//input[@name='li6']/following-sibling::span"))
                .getText();

        Assert.assertTrue(item.contains("Yey, Let's add it to list"));
        System.out.println("Item Verified"+ item);
    }


}
