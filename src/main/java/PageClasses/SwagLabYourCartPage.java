package PageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabYourCartPage
{
    //variable declaration
   @FindBy(xpath = "//button[@id='checkout']") private WebElement checkout;
    public SwagLabYourCartPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }
    public void clickOnCheckoutbtn()
    {
        checkout.click();
    }
}
