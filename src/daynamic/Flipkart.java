package daynamic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Flipkart {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com");

        // Close login popup if present
        try {
            WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'✕')]")));
            closePopup.click();
        } catch (Exception e) {
            System.out.println("Login popup not shown.");
        }

        // Search for a product
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
        searchBox.sendKeys("LG 185 L 5 Star Refrigerator", Keys.ENTER);

        // Wait for results to load and click product using data-id (unique product identifier)
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[@data-id='RFRGHMVYEGSA9XTT']//a")));

        // Click the product link (freshly located element)
        WebElement productLink = driver.findElement(By.xpath(
                "//div[@data-id='RFRGHMVYEGSA9XTT']//a"));
        productLink.click();

        // Switch to new tab (Flipkart opens product in new tab)
        String originalWindow = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        // Wait and click "Add to cart"
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Add to cart']")));
        addToCartBtn.click();

        System.out.println("✅ Product added to cart successfully.");

        // Optional: Wait or assert something in the cart
        Thread.sleep(5000);

        driver.quit();
    }
}
