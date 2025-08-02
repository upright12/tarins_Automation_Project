package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pageObjects.LoginPage;

import java.io.IOException;

public class LoginTest {

    /**
     * Created by Bashir on 08/02/2025
     * The purpose of this method...
     * @throws IOException
     * @throws InterruptedException
     */
    LoginPage obj = new LoginPage(BaseClass.getDriver());
    @Given("User is on the login page")
    public void user_is_on_the_login_page() throws IOException, InterruptedException {
        obj.clickOnIamge();
    }

    @When("user enter user name")
    public void user_enter_user_name() {
WebElement userNameField = BaseClass.getDriver().findElement(By.xpath("//input[@id = 'username-44']"));
userNameField.sendKeys("TestUser");
    }

    @When("user enter password")
    public void user_enter_password() {
        WebElement PasswordField = BaseClass.getDriver().findElement(By.xpath("//input[@id = 'user_password-44']"));
        PasswordField.sendKeys("Test@123");
    }

    @When("user click on login button")
    public void user_click_on_login_button() {

    }

    @Then("verify that user should be able to navigate to the Home page")
    public void verify_that_user_should_be_able_to_navigate_to_the_home_page() {

    }
}
