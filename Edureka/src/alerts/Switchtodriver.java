package alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Switchtodriver {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Program Files\\Java\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
		driver.findElement(By.id("alert")).click();
		Alert alert = driver.switchTo().alert();
		String AlertMessage = driver.switchTo().alert().getText();
		System.out.println(AlertMessage);
		alert.accept();
		Thread.sleep(3000);
		driver.quit();
		

	}

}
