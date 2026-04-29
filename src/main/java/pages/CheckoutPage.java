package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage{
    public CheckoutPage(WebDriver driver) {
        super(driver);
        waitForPageToLoad();
    }

    @FindBy(id = "Data_User_FirstName")
    private WebElement userFirstName;

    @FindBy(name = "Data.User.Phone")
    private WebElement userPhoneNumber;

    private void waitForPageToLoad() {
        wait.until(ExpectedConditions.visibilityOf(userFirstName));
    }


    public CheckoutPage enterUserFirstName(String userName){
        type(userFirstName, userName);
        return this;
    }

    public CheckoutPage enterUserPhone(String userPhone){
        type(userPhoneNumber, userPhone);
        return this;
    }
}
