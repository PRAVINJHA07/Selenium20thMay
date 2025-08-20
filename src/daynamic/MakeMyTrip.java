package daynamic;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MakeMyTrip {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        
        // Set Firefox to open in private/incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("-private"); // 👈 this is key

        try {
            // Step 1: Open MakeMyTrip
            driver.get("https://www.makemytrip.com/");

            // Step 2: Close login popup (click anywhere outside or close it)
            Thread.sleep(3000); // Wait for modal to load
            driver.findElement(By.xpath("//span[@class='commonModal__close']")).click(); // Close modal

            // Step 3: Click on "From" field
            WebElement fromInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@for='fromCity']")));
            fromInput.click();

            // Step 4: Enter From City (e.g., Darbhanga)
            WebElement fromText = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='From']")));
            fromText.sendKeys("Darbhanga");
            Thread.sleep(1000); // Wait for auto-suggestions
            fromText.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

            // Step 5: Click on "To" field
            WebElement toInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='toCity']")));
            toInput.click();

            // Step 6: Enter To City (e.g., Patna)
            WebElement toText = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='To']")));
            toText.sendKeys("Kolkata");
            Thread.sleep(1000);
            toText.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

            // Step 7: Select Departure Date (7 days from now)
            LocalDate targetDate = LocalDate.now().plusDays(7);
            String monthYear = targetDate.format(DateTimeFormatter.ofPattern("MMMM yyyy"));
            String day = String.valueOf(targetDate.getDayOfMonth());

            String dynamicXpath = String.format(
                "//div[text()='%s']/parent::div/following-sibling::div/child::div//p[text()='%s']",
                monthYear, day
            );

            WebElement dateElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(dynamicXpath)));
            dateElement.click();

            // Step 8: Click on return date section
            WebElement returnDayText = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//p[text()='Tap to add a return date for bigger discounts']")));
            returnDayText.click();

         // Step 9: Return date = departureDate + 4 days
            LocalDate returnDate = targetDate.plusDays(4);
            String retMonth = returnDate.getMonth().getDisplayName(java.time.format.TextStyle.FULL, java.util.Locale.ENGLISH);
            String retYear = String.valueOf(returnDate.getYear());
            String retDay = String.valueOf(returnDate.getDayOfMonth());

            // Step 10: Select Return Date using split <div><span> format
            String returnXpath = String.format(
                "//div[text()='%s']/span[text()='%s']/parent::div/parent::div/following-sibling::div/child::div//p[text()='%s']",
                retMonth, retYear, retDay
            );

            Thread.sleep(3000); // Let the return calendar render
            WebElement returnDateElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(returnXpath)));
            returnDateElement.click();

            // Step 11: Click Search Button
            WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Search']")));
            searchButton.click();

            System.out.println("✅ Round-trip flight search initiated.");
            
            Thread.sleep(5000);

            
        } catch (Exception e) {
            System.out.println("❌ Error during automation: " + e.getMessage());
        } finally {
            // Optional: Quit driver (uncomment if needed)
             driver.quit();
        }
    }
}
