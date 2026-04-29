package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage{
    public CartPage(WebDriver driver) {
        super(driver);
        waitForPageToLoad();
    }

    @FindBy(css = "a.btn-submit[href*='checkout']")
    private WebElement checkoutButton;

    private void waitForPageToLoad() {
        wait.until(ExpectedConditions.visibilityOf(checkoutButton));
    }

    public CheckoutPage proceedToCheckout(){
        click(checkoutButton);
        return new CheckoutPage(driver);
    }
}
