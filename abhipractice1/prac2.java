package abhipractice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac2 {
WebDriver driver;

	public static void main(String[] args) {

		prac2 obj=new prac2();
		obj.rahulsettypage();
		
		obj.tutorialpoint();
	}

	public void rahulsettypage() {
		driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("//button[text()='Practice']")).click();
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		driver.findElement(By.xpath("//button[text()='Signup']")).click();
		driver.findElement(By.xpath("//input[@value='radio3']")).click();
		driver.findElement(By.id("dropdown-class-example")).click();
		driver.findElement(By.xpath("//input[@value='option1']")).click();
		//driver.close();
	
	}
	
	public void tutorialpoint() {
		
		driver.get("https://www.tutorialspoint.com/selenium/practice/");
		driver.findElement(By.xpath("//a[@href='text-box.php']")).click();
		
		
	}
}


