package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
    WebDriverWait wait;

    By fromInput = By.xpath("//input[@placeholder='Where from?']");
    By toInput = By.xpath("//input[@placeholder='Where to?']");
    By departureDate = By.xpath("//div[@class='flex flex-middle p-relative homeCalender']");
    By searchButton = By.xpath("//button[contains(text(),'Search flights')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterFrom(String fromCity) {
        wait.until(ExpectedConditions.elementToBeClickable(fromInput)).click();
        driver.findElement(fromInput).sendKeys(fromCity);

        // Select first suggestion from dropdown
        By firstSuggestion = By.xpath("//ul[contains(@class,'airportList')]/li[1]");
        wait.until(ExpectedConditions.elementToBeClickable(firstSuggestion)).click();
    }

    public void enterTo(String toCity) {
        wait.until(ExpectedConditions.elementToBeClickable(toInput)).click();
        driver.findElement(toInput).sendKeys(toCity);

        // Select first suggestion from dropdown
        By firstSuggestion = By.xpath("//ul[contains(@class,'airportList')]/li[1]");
        wait.until(ExpectedConditions.elementToBeClickable(firstSuggestion)).click();
    }

    public void selectDepartureDate(String date) {
        // Example input: "2025-10-05"
        String[] parts = date.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]); // 1-12
        int day = Integer.parseInt(parts[2]);

        // Open calendar
        wait.until(ExpectedConditions.elementToBeClickable(departureDate)).click();

        // Locator for month-year title in calendar
        By monthYearTitle = By.xpath("//div[@class='DayPicker-Caption']//div");

        // Keep clicking next until target month-year is visible
        while (true) {
            String displayed = wait.until(ExpectedConditions.visibilityOfElementLocated(monthYearTitle)).getText();
            // Example: "October 2025"
            if (displayed.contains(getMonthName(month)) && displayed.contains(String.valueOf(year))) {
                break;
            }
            // Click next button
            driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
        }

        // Click day
        String dayXpath = String.format("//div[@class='DayPicker-Day' and text()='%d']", day);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(dayXpath))).click();
    }
    
    private String getMonthName(int month) {
        return java.time.Month.of(month).name().substring(0, 1) +
               java.time.Month.of(month).name().substring(1).toLowerCase();
    }

    public void searchFlights() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }
}
