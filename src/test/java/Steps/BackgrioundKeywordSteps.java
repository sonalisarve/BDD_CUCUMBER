package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BackgrioundKeywordSteps
{
    @Given("open browser")
    public void open_browser() {
        System.out.println("Browser opened");
    }
    @When("user enter username")
    public void user_enter_username() {
        System.out.println("user name entered");
    }
    @When("user enter password")
    public void user_enter_password() {
        System.out.println("password entered");
    }
    @When("user click on login button")
    public void user_click_on_login_button() {
        System.out.println("login button clicked");
    }
    @Then("home page should be visible")
    public void home_page_should_be_visible() {
        System.out.println("home page is visible");
    }
    @When("user enter wrong password")
    public void user_enter_wrong_password() {
        System.out.println("user entered wrong password");
    }

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {
        System.out.println("Error Message is Displayed");
    }

}
