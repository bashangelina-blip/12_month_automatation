package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WallpaperSearchPage extends BasePage{
    public WallpaperSearchPage(WebDriver driver) {
        super(driver);
        waitForPageToLoad();
    }

    @FindBy(css = ".product-categories-header-slim-title[href*='zhidkie']")
    private WebElement liquidWallpaper;

    private void waitForPageToLoad() {
        wait.until(ExpectedConditions.visibilityOf(liquidWallpaper));
    }

    public LiquidWallpaperPage openLiquidWallpaperCategory(){
        click(liquidWallpaper);
        return new LiquidWallpaperPage(driver);
    }
}
