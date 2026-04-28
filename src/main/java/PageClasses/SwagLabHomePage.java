package PageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

//pom/regular class 2
public class SwagLabHomePage {
    @FindBy(xpath = "//div[@class='app_logo']") private WebElement logoText;  // private WebElement logoText = driver.findElement(By.xpath(""))
    @FindBy(xpath = "//div[@class='inventory_item_name ']") private List<WebElement> allProducts;
    @FindBy(xpath = "(//div[@class='inventory_item_price'])[1]") private WebElement backPackProductPrice;
    @FindBy(xpath = "//div[@class='inventory_item_price']") private List<WebElement> totalProductPrices;
    @FindBy(xpath = "(//button[text()='Add to cart'])[1]") private WebElement addToCartBtn;
    @FindBy(xpath = "//a[@class='shopping_cart_link']") private WebElement productCartBtn;


    public SwagLabHomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }


    public String getLogoText() {
        String actLogoText = logoText.getText();
        return actLogoText;
    }

    public int getProductCount() {
        int size = allProducts.size();
        return size;
    }

    public double getBackPackProductPrice() {
        String price = backPackProductPrice.getText();
        price = price.substring(1);
        //convert string to double
        double priceInDouble = Double.parseDouble(price);
        return priceInDouble;
    }
    public double getTotalProductPrice()
    {
        double TotalOfAllProduct=0;
        for (WebElement singleProdprice:totalProductPrices)
        {
            String price1 = singleProdprice.getText();
            price1=price1.substring(1);
            double priceInDouble = Double.parseDouble(price1);
            TotalOfAllProduct=TotalOfAllProduct+priceInDouble;

        }
        return TotalOfAllProduct;
    }
    public void clickonBackPackProductAddTocartBtn()
    {
        addToCartBtn.click();
    }
    public void clickOnProductCart()
    {
        productCartBtn.click();
    }

}


