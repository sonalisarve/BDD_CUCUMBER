package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class OrderSteps
{
    @Given("user should get logged in")
    public void user_should_get_logged_in()
    {
        System.out.println("logged in");
    }
    @Given("user is at order page")
    public void user_is_at_order_page()
    {
        System.out.println("at order page");
    }
    @When("user clicked on current order")
    public void user_clicked_on_current_order()
    {
        System.out.println("clicked on current order");
    }
    @Then("user should see currently placed orders")
    public void user_should_see_currently_placed_orders()
    {
        System.out.println("currently placed order is displayed");
    }
    @When("user clicked on past order")
    public void user_clicked_on_previous_order()
    {
        System.out.println("clicked on past order");
    }
    @Then("user should see previously placed orders")
    public void user_should_see_previously_placed_orders()
    {
        System.out.println("previously placed order is displayed");
    }
    @When("user clicked on cancel order")
    public void user_clicked_on_cancel_order()
    {
        System.out.println("clicked on cancel order");
    }
    @Then("user should see cancel order info")
    public void user_should_see_cancel_order_info()
    {
        System.out.println("cancel order is seen");
        String actrslt="Hi";
        String expctedrslt="Hello";
        Assert.assertEquals(actrslt,expctedrslt);
    }

}
