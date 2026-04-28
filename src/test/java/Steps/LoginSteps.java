package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps
{
    @Given("Open Browser")
    public void open_browser()
    {
        System.out.println("Browser Opened");
    }

    @When("User Enter Username")
    public void user_enter_username()
    {
        System.out.println("Usernm entered");
    }

    @When("User Enter Password")
    public void user_enter_password()
    {
        System.out.println("Password Entered");
    }

    @When("User Click on login button")
    public void user_click_on_login_button()
    {
        System.out.println("Clicked on Login button");
    }

    @Then("Home page should be visible")
    public void home_page_should_be_visible()
    {
        System.out.println("Home page is displayed");
    }
    @When("User Enter invalid Password")
    public void user_enter_invalid_password()
    {
        System.out.println("Enter invalid password");
    }
    @Then("error MSG should be visible")
    public void error_msg_should_be_visible() {
        System.out.println("Error msg is displayed");
    }
    @When("User Enter Username as {string}")
    public void user_enter_username_as(String UN) {
        System.out.println("User Entered "+UN);
    }
    @When("User Enter Password as {string}")
    public void user_enter_password_as(String PW)
    {
        System.out.println("User Entered "+PW);
    }
    @Then("Home Page SHould be Visible With {string} Logo Text")
    public void home_page_s_hould_be_visible_with_logo_text(String expLogoText) {
        System.out.println("home page visible "+expLogoText);
    }

}
