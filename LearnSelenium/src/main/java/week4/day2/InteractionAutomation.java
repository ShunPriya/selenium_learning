package week4.day2;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InteractionAutomation {

	public static void main(String[] args) {
		// Launch the browser
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-notifications");
		options.addArguments("--disable-blink-features=AutomationControlled");
		options.addArguments("--password-store=basic"); // Prevents Chrome password prompts
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options);
				
				// Load the url - get
				driver.get("http://leaftaps.com/opentaps/control/login");

				// Maximize the browser
				driver.manage().window().maximize();

				driver.findElement(By.id("username")).sendKeys("DemoCSR");

				// Enter the password
				driver.findElement(By.id("password")).sendKeys("crmsfa");
			
				// Click the Login button
				driver.findElement(By.className("decorativeSubmit")).click();

				// Click on the CRMSFA link
				driver.findElement(By.partialLinkText("CRM")).click();
											
				//Click on the Contacts button. 
				 driver.findElement(By.partialLinkText("Contacts")).click();
				 
				 //Click on Merge Contacts. 
				 driver.findElement(By.partialLinkText("Merge Contacts")).click();
				 
				 //Click on the widget of the "From Contact". 
				 driver.findElement(By.xpath("//img[@alt='Lookup']")).click();
				 
				// Switch to new window
			        Set<String> windowHandles = driver.getWindowHandles();
			        List<String> windows = new ArrayList<>(windowHandles);
			        driver.switchTo().window(windows.get(1));
				 
				 // Click on the first resulting contact. 
			        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			        WebElement firstContact = wait.until(
			                ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='13782']"))
			        );
			        firstContact.click();
				 
			     // Switch back to parent
			        driver.switchTo().window(windows.get(0));

			        // --- To Contact lookup ---
			        driver.findElement(By.xpath("(//img[@alt='Lookup'])[2]")).click();

			        // Switch to new window again
			        windowHandles = driver.getWindowHandles();
			        windows = new ArrayList<>(windowHandles);
			        driver.switchTo().window(windows.get(1));

			        // Click second contact
			        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			        WebElement secondContact = wait1.until(
						    ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='13790']"))
						);
						secondContact.click();
			        

			        // Switch back to parent
			        driver.switchTo().window(windows.get(0));
				 
				 //Click on the Merge button. 
				 driver.findElement(By.xpath("//a[text()='Merge']")).click();
				 
				 // Handle alert confirmation
			        Alert alert = driver.switchTo().alert();
			        alert.accept();

			        // Verify title after merge
			        System.out.println("Page title after merge: " + driver.getTitle());

			        driver.quit();
				
	}

	

}
