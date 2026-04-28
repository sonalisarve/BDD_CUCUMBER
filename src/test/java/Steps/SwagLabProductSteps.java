package Steps;
import LibraryFiles.DriverFactory;
import PageClasses.*;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class SwagLabProductSteps
{
    SwagLabHomePage home=new SwagLabHomePage(DriverFactory.driver);
    SwagLabYourCartPage yourCart=new SwagLabYourCartPage(DriverFactory.driver);
    SwagLaBYourInfoPage yourInfo=new SwagLaBYourInfoPage(DriverFactory.driver);
    SwagLabCheckoutOverviewPage overview=new SwagLabCheckoutOverviewPage(DriverFactory.driver);
    SwagLabCheckoutCompletePage complete=new SwagLabCheckoutCompletePage(DriverFactory.driver);
    SwagLabLoginPage login=new SwagLabLoginPage(DriverFactory.driver);
    @When("wait for {int} seconds")
    public void wait_for_seconds(Integer timeInSec) throws InterruptedException {
        Thread.sleep(timeInSec*1000);

    }

    @Then("user can see {int} products on home page")
    public void user_can_see_products_on_home_page(Integer expProductCount)
    {
        int actproductCount = home.getProductCount();
        Assert.assertEquals(actproductCount,expProductCount,"product count mismatch");
    }

    @Then("price of SauceLabBackPack product should {double}")
    public void price_of_sauce_lab_back_pack_product_should(Double expectedProductPrice)
    {
        double actProductPrice = home.getBackPackProductPrice();
        Assert.assertEquals(actProductPrice,expectedProductPrice,"act & exp product price mismatch");
    }
    @Then("total price of the products should {double}")
    public void total_price_of_the_products_should(Double exptotalProductPrices)
    {
        double actProductTotalprice = home.getTotalProductPrice();
        Assert.assertEquals(actProductTotalprice,exptotalProductPrices,"act & exp total price is mismatch ");
    }
    @When("user click on back Pack products add to cart btn")
    public void user_click_on_back_pack_products_add_to_cart_btn() {
        home.clickonBackPackProductAddTocartBtn();
    }

    @When("user click on cartlink")
    public void user_click_on_cartlink() {
        home.clickOnProductCart();
    }

    @When("user click on checkout btn")
    public void user_click_on_checkout_btn() {
        yourCart.clickOnCheckoutbtn();
    }

    @When("user enter FN as {string}")
    public void user_enter_fn_as(String firstname) {
     yourInfo.enterFN(firstname);
    }

    @When("user enter LN as {string}")
    public void user_enter_ln_as(String lastname) {
        yourInfo.enterLN(lastname);
    }

    @When("user enter zip code as {string}")
    public void user_enter_zip_code_as(String postalCode)
    {
        yourInfo.enterZipCode(postalCode);
    }

    @When("user click on continue button")
    public void user_click_on_continue_button() {
        yourInfo.clickOnContinueBtn();
    }

    @When("user click on finish button")
    public void user_click_on_finish_button() {
       overview.ClickOnFinishBtn();
    }

    @Then("order success msg should be visible with message {string}")
    public void order_success_msg_should_be_visible_with_message(String expctMsg)
    {
        String ActMsg = complete.getOrderPlaceMsg();
        Assert.assertEquals(ActMsg,expctMsg,"act & exp error msg mismatch");
    }
    @Then("login button should be enabled")
    public void login_button_should_be_enabled() {
        boolean actResult = login.checkLoginBtnIsEnabled();
        Assert.assertTrue(actResult);
    }

}
