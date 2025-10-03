package mpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.SearchResultPage;

public class FlightBookingTest {

	WebDriver driver;
    HomePage homePage;
    SearchResultPage resultPage;

    @BeforeClass
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.cleartrip.com/flights"); // demo site
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@data-testid='closeIcon']")).click();
        homePage = new HomePage(driver);
        resultPage = new SearchResultPage(driver);
    }

    @Test
    public void testFlightSearch() {
        homePage.enterFrom("New Delhi");
        homePage.enterTo("Mumbai");
        homePage.selectDepartureDate("2025-10-05");
        homePage.searchFlights();

        Assert.assertTrue(resultPage.isResultDisplayed(), "No flight results displayed!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
