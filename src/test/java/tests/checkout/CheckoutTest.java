package tests.checkout;

import core.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.WallpaperSearchPage;
import tests.testData.TestData;

public class CheckoutTest extends BaseTest {
    @Test(dataProvider = "loginData", dataProviderClass = TestData.class)

    public void checkoutTest(String name, String phone) throws InterruptedException {
        new HomePage(driver)
                .acceptCity()
                .searchFor("обои");
                Thread.sleep(5);
                new WallpaperSearchPage(driver)
                .openLiquidWallpaperCategory()
                .filterByMaxPrice("5000")
                .addToCart()
                .openMiniCart()
                .goToCartPage()
                .proceedToCheckout()
                .enterUserFirstName(name)
                .enterUserPhone(phone);

    }

}
