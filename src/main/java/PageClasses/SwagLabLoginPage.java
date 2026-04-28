package PageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabLoginPage
{
    //variable declaration
   @FindBy (xpath ="//input[@placeholder='Username']" )private WebElement UN;
   @FindBy(xpath ="//input[@placeholder='Password']" ) private WebElement PWD;
   @FindBy(xpath ="//input[@id='login-button']") private WebElement lgnbtn;
   @FindBy(xpath = "//h3[@data-test='error']") private WebElement errorMsg;
   //variable initialization
    public SwagLabLoginPage(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }
    //create UN
    public void enterUN(String username)
    {
        UN.sendKeys(username);
    }
    public void enterPWD(String password)
    {
        PWD.sendKeys(password);
    }
    public void loginBtn()
    {
        lgnbtn.click();
    }
    public String getErrorMsg()
    {
        String errorMsgText = errorMsg.getText();
        return errorMsgText;
    }
    public boolean checkLoginBtnIsEnabled()
    {
        boolean result = lgnbtn.isEnabled();
        return result;
    }

}
