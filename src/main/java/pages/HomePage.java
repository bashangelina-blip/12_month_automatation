package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage{
    public HomePage(WebDriver driver) {
        super(driver);
        waitForPageToLoad();
    }

    @FindBy(css = "[data-ng-bind = 'city.Name']")
    private WebElement cityLink;

    @FindBy(xpath = "//input[contains(@class, 'input-big')]")
    private WebElement searchField;

//    @FindBy(xpath = "//span[contains(@class,'site-head')]")
//    private WebElement searchButton;

    private void waitForPageToLoad() {
        wait.until(ExpectedConditions.visibilityOf(cityLink));
    }

    public HomePage acceptCity(){
        click(cityLink);
        return this;
    }

    public WallpaperSearchPage searchFor(String text){
        type(searchField, text);
        searchField.sendKeys(Keys.ENTER);
        return new WallpaperSearchPage(driver);
    }
}
