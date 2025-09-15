package week5.day2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class ProjectSpecificMethod {
	
	//Declaration
	ChromeOptions options;
    ChromeDriver driver;
	
	
	@BeforeMethod
	public void PreConditions() 
	{
		  // Setup ChromeOptions
        options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("guest");

        // Launch the browser with options
        driver = new ChromeDriver(options);
		
			// Load the url - get
			driver.get("https://login.salesforce.com/");

			// Maximize the browser
			driver.manage().window().maximize();
				
			//Add an implicit wait to ensure the web page elements are fully loaded
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
			//Login Details
			 driver.findElement(By.id("username")).sendKeys("vidyar@testleaf.com");
			 driver.findElement(By.id("password")).sendKeys("Sales@123");
			 driver.findElement(By.id("Login")).click();
	}
	
	@AfterMethod
	public void PostConditions()
	{
			
		// Launch the browser
		ChromeDriver driver = new ChromeDriver(options);
		//close the browser
		driver.quit();
			
	}

}
