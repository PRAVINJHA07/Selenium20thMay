package locator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		// xpath by attribute
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		
		// xpath by attribute
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		
		//xpath by attribute
		//driver.findElement(By.xpath("//button[@type='submit']")).submit();
		
		//xpath by text()
		driver.findElement(By.xpath("//button[text()=' Login ']")).submit();
		
		Thread.sleep(3000);
		driver.close();
		
	}
	
	
	

}
