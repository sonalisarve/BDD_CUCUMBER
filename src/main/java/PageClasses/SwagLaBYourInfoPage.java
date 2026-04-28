package PageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLaBYourInfoPage
{
    //Variable Declaration
    @FindBy(xpath = "//input[@id='first-name']") private WebElement FN;
    @FindBy(xpath = "//input[@id='last-name']") private WebElement LN;
    @FindBy(xpath = "//input[@id='postal-code']") private WebElement ZipCode;
    @FindBy(xpath = "//input[@id='continue']") private WebElement Continuebtn;

    //variable initialization
    public SwagLaBYourInfoPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }
    public void enterFN(String firstName)
    {
        FN.sendKeys(firstName);
    }
    public void enterLN(String lastName)
    {
        LN.sendKeys(lastName);
    }
    public void enterZipCode(String postalCode)
    {
        ZipCode.sendKeys(postalCode);
    }
    public void clickOnContinueBtn()
    {
        Continuebtn.click();
    }

}
