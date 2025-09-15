package alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prompt2 {

	public static void main(String[] args) throws InterruptedException {
	
		
		        System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\Java\\chromedriver-win64\\chromedriver.exe");
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		        // Click the "Click for JS Prompt" button
		        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

		        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		        //wait.until(ExpectedConditions.alertIsPresent());

		        Alert alert = driver.switchTo().alert();
		        alert.sendKeys("Just a try");
		        
		        String AlertMessage = driver.switchTo().alert().getText();
				System.out.println(AlertMessage);


		        // Accept the alert
		        alert.accept();

		        // Verify the result text on page
		        String result = driver.findElement(By.id("result")).getText();
		        System.out.println("Result on page: " + result); // Should say "You entered: Sample"

		        Thread.sleep(3000);
		        driver.quit();
		    }
		

	}


