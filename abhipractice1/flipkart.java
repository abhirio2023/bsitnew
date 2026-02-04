package abhipractice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class flipkart {
	
	WebDriver driver;

	public static void main(String[] args) {
flipkart obj=new flipkart();
obj.flipproduct();


	}

	
	public void flipproduct() {
//		driver=new ChromeDriver();
//		driver.get("https://www.flipkart.com/");
//		driver.findElement(By.className("lNPl8b")).sendKeys("samsung mobiles");
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
//		driver.findElement(By.className("RG5Slk")).click();
		
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.className("nav-a")).click();
		driver.findElement(By.linkText("Payment Settings")).click();
		
		
	}
}
