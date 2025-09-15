package Marathon2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Ordering_mobile {

	public static void main(String[] args) {
		// Launch the browser
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notification");
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options);
		
		// Load the url - get
		driver.get("https://dev355356.service-now.com/");

		// Maximize the browser
		driver.manage().window().maximize();
		
		//Adding Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		
		//Login with valid credentials username as admin and password 
		driver.findElement(By.id("user_name")).sendKeys("admin");
		driver.findElement(By.id("user_password")).sendKeys("u-pN7/dGjKC4");
		driver.findElement(By.id("sysverb_login")).click();
		
		//Click-All Enter Service catalog in filter navigator and press enter or Click the ServiceCatalog
		Shadow shadow = new Shadow(driver);
		
		
		

	}

}
