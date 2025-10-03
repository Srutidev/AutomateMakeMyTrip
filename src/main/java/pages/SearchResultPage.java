package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultPage {

	WebDriver driver;

    By resultSection = By.cssSelector(".listingCard");

    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isResultDisplayed() {
        return driver.findElements(resultSection).size() > 0;
    }
}
