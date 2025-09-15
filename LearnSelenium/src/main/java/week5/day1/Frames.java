package week5.day1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
				// Launch the browser
				ChromeDriver driver = new ChromeDriver();
				
				// Load the url - get
				driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");

				// Maximize the browser
				driver.manage().window().maximize();
				
				//Switch to the frame
				driver.switchTo().frame("iframeResult");
				
				 //Click "Try It" button
		        driver.findElement(By.xpath("//button[text()='Try it']")).click();
		        
		        //Handle alert (Prompt)
		        Alert alert = driver.switchTo().alert();
		        String name = alert.getText();
		        System.out.println("The text in dialog box: " + name);
		        alert.accept();         // Click OK
		        //alert.dismiss();     // Use this for Cancel	
		        
		        // Verify the result message displayed on the page
		        String resultText = driver.findElement(By.id("demo")).getText();
		        System.out.println("Result shown on page: " + resultText);

		        // Conditional verification
		        if (resultText.contains("OK")) {
		            System.out.println("✅ Test Passed: OK button was clicked");
		        } else if (resultText.contains("Cancel")) {
		            System.out.println("✅ Test Passed: Cancel button was clicked");
		        } else {
		            System.out.println("❌ Test Failed: Unexpected result text");
		        }
		          
		        //Close the browser
		        driver.quit();

	}

}
