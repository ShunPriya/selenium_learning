package exception;

import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NoSuchAlert {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Program Files\\Java\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.google.com");
		try 
		{
			//driver.switchTo().alert();
			//driver.switchTo().window("New");
			driver.switchTo().frame("Frames");
		}
		catch(NoAlertPresentException e)
		{
			System.out.println("Handled here");
			throw(e);
		}
			
		System.out.println("Flow maintained");
		
	}

	}


