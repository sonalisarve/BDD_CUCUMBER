package PageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabCheckoutCompletePage
{
    @FindBy(xpath = "//h2[text()='Thank you for your order!']") private WebElement orderplacedMsg;

    public SwagLabCheckoutCompletePage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }
    public String getOrderPlaceMsg()
    {
        String actualMsg = orderplacedMsg.getText();
        return actualMsg;
    }
}
