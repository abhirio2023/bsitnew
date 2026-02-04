package abhipractice1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac1 {
	WebDriver Driver;

	public static void main(String[] args) {

prac1 obj=new prac1();
obj.newsite();

	}

	public void newsite() {
		Driver=new ChromeDriver();
		Driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		Driver.findElement(By.name("radioButton")).click();
		Driver.findElement(By.id("dropdown-class-example")).click();
		Driver.findElement(By.id("openwindow")).click();
		Driver.close();
	}

public void method898(){

system.out.println("");

}
