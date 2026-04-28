package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.sl.In;

public class SubmitFormSTeps
{
    @Given("user is at signup page")
    public void user_is_at_signup_page() {
        System.out.println("User is at the sign up page");
    }
    @When("user enters {string} inside form")
    public void user_enters_inside_form(String name) {
        System.out.println("User entered name:"+name);
    }

    @When("user confirms gender as {string}")
    public void user_confirms_gender_as(String gender) {
        System.out.println("User confirmed gender:"+gender);
    }
    @Then("user gets created")
    public void user_gets_created() {
        System.out.println("user is created");
    }
    @When("user enter {string} inside the form")
    public void user_enter_inside_the_form(String name)
    {
        System.out.println("Entered Name "+name);
    }
    @When("user enters age as {int}")
    public void user_enters_age_as(Integer Age)
    {
        System.out.println("Entered Age "+Age);
    }

}
