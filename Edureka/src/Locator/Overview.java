package Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Overview {

	public static void main(String[] args) throws InterruptedException {
		System.getProperty("webdriver.chrome.driver","C:\\Program Files\\Java\\chromedriver-win64\\chromedriver.exe\\");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=AdBytiNqb2Kar7MaQXefnJfmr3K6TFZ6ZfjixtgIxmSuggoW6TdecPmJEmjqRJqlyIWmXmaayRhF_g&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S253096810%3A1751652833429415");;
		driver.findElement(By.id("identifierId")).sendKeys("csshunmugapriya@gmail.com");
		Thread.sleep(3000);	
		driver.quit();
	}

}
