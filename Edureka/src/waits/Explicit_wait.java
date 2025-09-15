package waits;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicit_wait {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\Java\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		WebElement username = driver.findElement(By.name("email"));
		WebElement Password = driver.findElement(By.name("pass"));
		WebElement LoginButton = driver.findElement(By.name("login"));
		sendKeys1(driver, username, 20, "Priya");
		Thread.sleep(3000);
		sendKeys1(driver, Password, 30, "Shun");
		Thread.sleep(3000);
		click(driver, LoginButton, 10);
		Thread.sleep(3000);
		driver.quit();
	}

	public static void sendKeys1(WebDriver driver1, WebElement element1, int timeout1, String value1) {
		
		new WebDriverWait(driver1,Duration.ofSeconds(timeout1)).until(ExpectedConditions.visibilityOf(element1));
		element1.sendKeys(value1);
		
	}
	public static void sendKeys(WebDriver driver2,WebElement element2, int timeout2, String value2)
	{
		new WebDriverWait(driver2,Duration.ofSeconds(timeout2)).until(ExpectedConditions.visibilityOf(element2));
		element2.sendKeys(value2);
	}
	public static void click(WebDriver driver3, WebElement element3, int timeout3)
	{
		new WebDriverWait(driver3,Duration.ofSeconds(timeout3)).until(ExpectedConditions.elementToBeClickable(element3));
		element3.click();
	}

}
