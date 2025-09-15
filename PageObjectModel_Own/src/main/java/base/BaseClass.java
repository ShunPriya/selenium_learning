package base;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseClass {
	public static ChromeDriver driver;
	
	public void preConditions()
	{
		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		option.addArguments("--disable-notifications");
		driver=new ChromeDriver(option);
		driver.get("http://leaftaps.com/opentaps/control/login");
		driver.manage.window.maximize();
		
	}
	public void postConditions()
	{
		driver.quit();
		
	}
	
	
}
