package week5.day1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTables {

	public static void main(String[] args) {
		// Launch the browser
		ChromeDriver driver = new ChromeDriver();
		
		// Load the url - get
		driver.get("https://erail.in/");

		// Maximize the browser
		driver.manage().window().maximize();
		
		//Add an implicit wait to ensure the webpage elements are fully loaded
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Enter "MAS" as the "From" station. 
		WebElement fromStation = driver.findElement(By.id("txtStationFrom"));
		fromStation.clear();
		fromStation.sendKeys("MAS");
		fromStation.sendKeys(Keys.ENTER);
		
		//Enter "MDU" as the "To" station. 
		WebElement toStation = driver.findElement(By.id("txtStationTo"));
		toStation.clear();
		toStation.sendKeys("MDU");
		toStation.sendKeys(Keys.ENTER);
		
		// Uncheck the "Sort on Date" checkbox. 
		driver.findElement(By.id("chkSelectDateOnly")).click();
		
		//Retrieve the train names from the web table
		driver.findElement(By.id("buttonFromTo")).click();
		List<WebElement> trainNames = driver.findElements(By.xpath("//table[@class='DataTable TrainList TrainListHeader stickyTrainListHeader']//tr/td[2]"));
		System.out.println("Total trains found: " + trainNames.size());
		for (int i = 0; i < trainNames.size() ; i++) 
			{
				String allTrainNames = trainNames.get(i).getText();
				System.out.println("All Train names are "+ allTrainNames);
			}

	}

}
