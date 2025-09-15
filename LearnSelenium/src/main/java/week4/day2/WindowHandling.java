package week4.day2;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WindowHandling {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notification");
		options.addArguments("guest");
		
		// Launch the browser
		ChromeDriver driver = new ChromeDriver(options);
		
		// Load the url - get
		driver.get("https://www.irctc.co.in/");

		// Maximize the browser
		driver.manage().window().maximize();
		
		// Adding an implicit wait 		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		
		// Pressing the OK button in Alert
		driver.findElement(By.xpath("//button[text()='OK']")).click();
		
		//click on the "FLIGHTS" link
		driver.findElement(By.xpath("//a[contains(@aria-label, 'Menu Flight')]")).click();
		
		//checking the focus
		String parentTitle = driver.getTitle();
		System.out.println("Title of the Parent Window is " + parentTitle);
		
		//getting all address
		Set<String> setAddress = driver.getWindowHandles();
		System.out.println("Address of all tabs from Set: " + setAddress);
		
		//declaring an empty List
		List<String>listAddress = new ArrayList <String>(setAddress);
		System.out.println("Address of all tabs from List: " + listAddress);
		
		//Transferring the driver focus
		String childAddress = listAddress.get(1);
		System.out.println("Child Address is: " + childAddress);		
		driver.switchTo().window(childAddress);
		
		//Checking whether the Child Window is the Focus
		String childTitle = driver.getTitle();
		System.out.println("Title of the Child Window is " + childTitle);
		
		//Close the parent tab (Train ticket booking) alone
		String parentAddress = listAddress.get(0);
		driver.switchTo().window(parentAddress);
		driver.close();
				
	}

}
