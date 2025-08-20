package daynamic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Amazon {

	public static void main(String[] args) throws InterruptedException {

		

		        WebDriver driver = new ChromeDriver();
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		        driver.manage().window().maximize();

		        // Step 1: Open Amazon India
		        driver.get("https://www.amazon.in");

		        // Step 2: Search for product
		        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.id("twotabsearchtextbox")));
		        searchBox.sendKeys("LG 185 L refrigerator", Keys.ENTER);
		        
		        // Step 3:Click on Product
		        WebElement productLink =
						 wait.until(ExpectedConditions.elementToBeClickable( By.
						 xpath("//span[contains(text(),'Whirlpool 184 L 5 Star Direct-Cool Single Door Refrigerator with Intellisense Inverter Compressor (205 WDE ROY 5S Inv SAPPHIRE SPRING-Z)')]/ancestor::a/parent::div/following-sibling::div//button[text()='Add to cart']"
						 ) ));
		        productLink.click();
		        
		        Thread.sleep(5000);
		        

			 //
				
		        WebElement cartConfirmation =wait.until(ExpectedConditions.visibilityOfElementLocated( By.
						  xpath("//h1[text()='Subtotal']")));
						  if (cartConfirmation.isDisplayed()) {
						  System.out.println("✅ Product added to cart successfully."); } 
						  else {
						  System.out.println("❌ Product may not have been added to the cart."); }
				 

		        // Optional: Navigate to cart page and confirm product
		        // driver.get("https://www.amazon.in/gp/cart/view.html");

		      //  driver.quit();
		    
		}

	}
