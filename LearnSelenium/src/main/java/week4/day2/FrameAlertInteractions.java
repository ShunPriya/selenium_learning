package week4.day2;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameAlertInteractions {

	public static void main(String[] args) {
		 // 1. Initialize ChromeDriver
        WebDriver driver = new ChromeDriver();
        
        // 2. Load the URL
        driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_prompt");
        
        // 3. Maximize the window
        driver.manage().window().maximize();
        
        // 4. Add implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // 5. Switch to iframe
        driver.switchTo().frame("iframeResult");
        
        // 6. Click "Try It" button
        driver.findElement(By.xpath("//button[text()='Try it']")).click();
        
        // 7. Handle alert (Prompt)
        Alert alert = driver.switchTo().alert();
        String name = "Priya";
        alert.sendKeys(name);   // Enter text into prompt
        alert.accept();         // Click OK
        //alert.dismiss();     // Use this for Cancel
        
        // 8. Verify the text after alert
        String outputText = driver.findElement(By.id("demo")).getText();
        
        if (outputText.contains(name)) {
            System.out.println("✅ OK button worked. Text displayed: " + outputText);
        } else {
            System.out.println("❌ Cancel clicked or wrong text: " + outputText);
        }
        
        // 9. Close the browser
        driver.quit();
    }

}
