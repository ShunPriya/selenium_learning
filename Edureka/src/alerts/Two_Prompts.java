package alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Two_Prompts {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Program Files\\Java\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
		Thread.sleep(3000);
		driver.findElement(By.id("double-prompt")).click();
		Thread.sleep(3000);
		Alert alert1 = driver.switchTo().alert();
		alert1.sendKeys("NumberOne");
		String AlertMessage1 = driver.switchTo().alert().getText();
		System.out.println(AlertMessage1);
		Thread.sleep(3000);
		alert1.accept();
		Thread.sleep(3000);
		Alert alert2 = driver.switchTo().alert();
		Thread.sleep(3000);
		alert2.sendKeys("NumberTwo");
		String AlertMessage2 = driver.switchTo().alert().getText();
		Thread.sleep(3000);
		System.out.println(AlertMessage2);
		alert2.accept();
		Thread.sleep(3000);
		driver.quit();
		
	}

}
