package Steps;
import LibraryFiles.DriverFactory;
import LibraryFiles.UtilityClass;
import PageClasses.SwagLabHomePage;
import PageClasses.SwagLabLoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.io.IOException;

public class SwagLabLoginSteps
{
    SwagLabLoginPage login=new SwagLabLoginPage(DriverFactory.driver);
    SwagLabHomePage home=new SwagLabHomePage(DriverFactory.driver);
    @Given("user is on swag lab login")
    public void user_is_on_swag_lab_login() throws IOException {
        String urlValue = UtilityClass.getPFData("URL"); //get url from propertyfile
        DriverFactory.driver.get(urlValue);
    }

    @When("user enter username on swaglab login page {string}")
    public void user_enter_username_on_swaglab_login_page(String username)
    {
       login.enterUN(username);
    }

    @When("user enter password on swaglab login page {string}")
    public void user_enter_password_on_swaglab_login_page(String password)
    {
      login.enterPWD(password);
    }

    @When("user click on login button on swaglab login page")
    public void user_click_on_login_button_on_swaglab_login_page()
    {
       login.loginBtn();
    }

    @Then("homepage visible with logo text {string}")
    public void homepage_visible_with_logo_text(String expLogotxt)
    {
        String actllogotxt = home.getLogoText();
        Assert.assertEquals(actllogotxt,expLogotxt,"Failed-act and exp logotxt are different");
    }

    @Then("login failed error message should be visible with  message {string}")
    public void login_failed_error_message_should_be_visible_with_message(String expctErrorMsg) {
        String actualErrormsg = login.getErrorMsg();
        Assert.assertEquals(actualErrormsg,expctErrorMsg,"act & exp error message mismatch");
    }


}
