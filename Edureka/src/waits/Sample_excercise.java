package waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sample_excercise {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\Java\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		Thread.sleep(3000);
		WebElement Username = driver.findElement(By.name("username"));
		WebElement Password = driver.findElement(By.name("password"));
		WebElement Login = driver.findElement(By.xpath("//button[.//div[text()='Log in']]"));
		
		sendKeys1(driver, Username, 20, "Priya");
		sendKeys2(driver, Password, 30, "ShunPriya*1");
		click(driver, Login, 20);
		
		Thread.sleep(3000);
		driver.quit();		
		
	}

	private static void click(WebDriver driver3, WebElement element3, int timeout3) {
		 new WebDriverWait(driver3, Duration.ofSeconds(timeout3)).until(ExpectedConditions.elementToBeClickable(element3));
		 element3.click();
	}

	private static void sendKeys1(WebDriver driver1, WebElement element1, int timeout1, String Value1) {
		new WebDriverWait(driver1,Duration.ofSeconds(timeout1)).until(ExpectedConditions.visibilityOf(element1));
		element1.sendKeys(Value1);
		}

	private static void sendKeys2(WebDriver driver2, WebElement element2, int timeout2, String Value2) {
		new WebDriverWait(driver2, Duration.ofSeconds(timeout2)).until(ExpectedConditions.visibilityOf(element2));
		element2.sendKeys(Value2);
		}
}
