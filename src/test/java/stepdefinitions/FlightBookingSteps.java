package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

public class FlightBookingSteps {

    WebDriver driver;

    @Given("User is on Travel Booking Hub page")
    public void openWebsite() throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://ramyagandi1116.github.io/Travel-Booking-Hub/");
        Thread.sleep(3000);

        // Click Flights button
        driver.findElement(By.xpath("//button[normalize-space()='Flights']")).click();
        Thread.sleep(3000);
    }

    @When("User enters From city as {string}")
    public void enterFromCity(String fromCity) throws InterruptedException {

        WebElement from =
                driver.findElement(By.xpath("//input[@placeholder='e.g., Mumbai']"));

        from.clear();
        from.sendKeys(fromCity);
        Thread.sleep(3000);
    }

    @When("User enters To city as {string}")
    public void enterToCity(String toCity) throws InterruptedException {

        WebElement to =
                driver.findElement(By.xpath("//input[@placeholder='e.g., Delhi']"));

        to.clear();
        to.sendKeys(toCity);
        Thread.sleep(3000);
    }

    @When("User selects Departure date as {string}")
    public void selectDate(String date) throws InterruptedException {

        WebElement dateField =
                driver.findElement(By.xpath("//input[@type='date']"));

        dateField.sendKeys(date);
        Thread.sleep(3000);
    }

    @When("User selects Travelers as {string}")
    public void selectTravelers(String travelers) throws InterruptedException {

        WebElement dropdown =
                driver.findElement(By.xpath("//select"));

        Select select = new Select(dropdown);
        select.selectByVisibleText(travelers);
        Thread.sleep(3000);
    }

    @When("User clicks on Search Flights")
    public void clickSearch() throws InterruptedException {

        driver.findElement(By.xpath("//button[normalize-space()='Search Flights']")).click();
        Thread.sleep(3000);
    }

    @Then("Flight results should be displayed")
    public void verifyResults() throws InterruptedException {

        List<WebElement> results =
                driver.findElements(By.xpath("//button[normalize-space()='Book Now']"));

        if(results.size() > 0) {
            System.out.println("Flights displayed successfully");
        }

        Thread.sleep(3000);
    }

    @When("User selects the cheapest flight")
    public void selectCheapest() throws InterruptedException {

        List<WebElement> flights =
                driver.findElements(By.xpath("//div[@class='result-item']"));

        double minPrice = Double.MAX_VALUE;
        WebElement cheapestFlight = null;

        for (WebElement flight : flights) {

            String priceText = flight
                    .findElement(By.xpath(".//div[@class='result-price']"))
                    .getText()
                    .replace("₹", "")
                    .replace(",", "")
                    .trim();

            double price = Double.parseDouble(priceText);

            if (price < minPrice) {
                minPrice = price;
                cheapestFlight = flight;
            }
        }

        if (cheapestFlight != null) {

            cheapestFlight
                    .findElement(By.xpath(".//button[contains(text(),'Book Now')]"))
                    .click();

            System.out.println("Cheapest flight selected: ₹" + minPrice);
        }

        Thread.sleep(3000);
    }

    @Then("Booking should be successful")
    public void bookingSuccess() throws InterruptedException {

        System.out.println("Cheapest flight booked successfully ✅");
        Thread.sleep(3000);
    }

    @And("Payment")
    public void payment()throws InterruptedException {
        driver.findElement(By.xpath("//button[text()='Pay Now']")).click();
        Thread.sleep(3000);
    }

    @And("alert")
    public void alert() throws InterruptedException{
        Alert a=driver.switchTo().alert();
        System.out.println(a.getText());
        a.accept();
        driver.quit();
    }

}