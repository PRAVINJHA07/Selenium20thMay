package locator;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAxis {

	public static void main(String[] args) {

		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		
		//self node
		WebElement ele = driver.findElement(By.xpath("//a[text()='Blue Star']"));
		String text=ele.getText();
		
		System.out.println(text);//Blue Star
		
		
		//parent
		WebElement ele1 = driver.findElement(By.xpath("//a[text()='Blue Star']/parent::td"));
		String text1=ele1.getText();
		System.out.println(text1);//Blue Star
		
		//ancestor
		WebElement ele2 = driver.findElement(By.xpath("//a[text()='Blue Star']/ancestor::tr"));
		String text2=ele2.getText();
		System.out.println(text2);
		
		//child
		List<WebElement> a=driver.findElements(By.xpath("//a[text()='Blue Star']/ancestor::tr/child::td"));
		int number=a.size();
		System.out.println(number);//6
		
		//descendant
		WebElement ele4 = driver.findElement(By.xpath("//a[text()='Blue Star']/parent::td/parent::tr/descendant::a[text()='Buy']"));
		String text4=ele4.getText();
		System.out.println(text4);//Buy
		
		//following-sibling
		List<WebElement> followinSibling = driver.findElements(By.xpath("//a[text()='Blue Star']/ancestor::tr/following-sibling::tr"));
		System.out.println(followinSibling.size());//319
		
		//following
		List<WebElement> following = driver.findElements(By.xpath("//a[text()='Blue Star']/ancestor::tr/following::*"));
		System.out.println(following.size());
	
				
		//preceding-sibling
		List<WebElement> precedinSibling = driver.findElements(By.xpath("//a[text()='Blue Star']/ancestor::tr/preceding-sibling::tr"));
		System.out.println(precedinSibling.size());
		
		//preceding
		List<WebElement> precedin = driver.findElements(By.xpath("//a[text()='Blue Star']/ancestor::tr/preceding::tr"));
		System.out.println(precedin.size());
		
		
		driver.close();
	}

}
