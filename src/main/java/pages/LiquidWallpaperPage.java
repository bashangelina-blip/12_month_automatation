package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LiquidWallpaperPage extends BasePage{
    public LiquidWallpaperPage(WebDriver driver) {
        super(driver);
        waitForPageToLoad();
    }

    @FindBy (name = "filteredModelMax")
    private WebElement priceMaxFilterField;

    @FindBy(xpath = "//input[@type='button' and @value='Показать']")
    private WebElement showButton;

    @FindBy(css = "[class*='btn-buy'][data-product-id = '100459']")
    private WebElement avroraWallpaperInCartButton;

    @FindBy(xpath = "//a[@data-cart-mini-trigger]")
    private WebElement minicart;

    @FindBy(xpath = "//a[contains(@class, 'btn-buy')][contains(.,'Корзина')]")
    private WebElement goToCartButton;

    private void waitForPageToLoad() {
        wait.until(ExpectedConditions.visibilityOf(priceMaxFilterField));
    }

    public LiquidWallpaperPage filterByMaxPrice(String price){
        type(priceMaxFilterField, price);
        click(showButton);
        return this;
    }

    public LiquidWallpaperPage addToCart(){
        click(avroraWallpaperInCartButton);
        return this;
    }

    public LiquidWallpaperPage openMiniCart(){
        click(minicart);
        return this;
    }

    public CartPage goToCartPage(){
        click(goToCartButton);
        return new CartPage(driver);
    }






}
