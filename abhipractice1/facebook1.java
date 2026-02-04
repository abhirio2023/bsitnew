package abhipractice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebook1 {

	WebDriver Driver;
	
	
	
	public static void main(String[] args) {
		
		facebook1 obj=new facebook1();
		obj.facebook();
		
		facebook1 obj1=new facebook1();
		obj1.gmail();

facebook

	}

	public void facebook() {
		Driver=new ChromeDriver();
		Driver.get("https://www.facebook.com");
		Driver.findElement(By.name("email")).sendKeys("balayyababumansion@gmail.com");
		Driver.findElement(By.id("pass")).sendKeys("Ammurio@2023");
		Driver.findElement(By.name("login")).click();
	Driver.close();
		
	}
	
	public void gmail() {
		Driver=new ChromeDriver();
		Driver.get("https://www.google.com");
		Driver.findElement(By.linkText("Gmail")).click();
		
		
	}

public void method11(){

}
