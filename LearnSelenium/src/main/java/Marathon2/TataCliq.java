package Marathon2;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class TataCliq {

	public static void main(String[] args) throws InterruptedException {
		
		// Launch the browser
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notification");
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options);
		
		// Load the url - get
		driver.get("https://www.tatacliq.com/");

		// Maximize the browser
		driver.manage().window().maximize();
		
		//Subscribe To Notifications
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		driver.findElement(By.id("moe-dontallow_button")).click();
		
		//MouseHover on 'Brands'
		WebElement mouseHoverBrands = driver.findElement(By.xpath("//div[text()='Brands']"));
		Actions act1 = new Actions(driver);
		act1.moveToElement(mouseHoverBrands).perform();
		
		//MouseHover on 'Watches & Accessories'
		WebElement mouseHoverWatAcc = driver.findElement(By.xpath("//div[text()='Watches & Accessories']"));
		Actions act2 = new Actions(driver);
		act2.moveToElement(mouseHoverWatAcc).perform();
		
		//Choose the first option from the 'Featured brands'.
		driver.findElement(By.xpath("//div[text()='Casio']")).click();
		
		//Select sortby: New Arrivals
		WebElement sourceElement1 = driver.findElement(By.xpath("//select[@class='SelectBoxDesktop__hideSelect']")); // Step1: Find the dropdown element
		Select dropdown1 = new Select(sourceElement1); // Step2: Select-Create an Object
		dropdown1.selectByVisibleText("New Arrivals"); // Step3: Use the method to Select - Visible Text
		
		//choose men from catagories filter.
		driver.findElement(By.xpath("(//div[text()='Men'])[1]")).click();
		
		//print all price of watches
		Thread.sleep(5000);
			//finding the price of watches 
			List<WebElement> priceOfElements = driver.findElements(By.xpath("//div[@class='ProductDescription__priceHolder']"));
			
			//To extract the price
			Thread.sleep(5000);
			for (int i = 0; i < priceOfElements.size(); i++)
			{
				System.out.println(priceOfElements.get(i).getText());	                    
			}
		
			
		// Extracting the price of first element
		WebElement priceFirst = driver.findElement(By.xpath("(//h3[@class='ProductDescription__boldText'])[2]"));
		String textFirst = priceFirst.getText();
		String priceNumberOnly1 = textFirst.replaceAll("[^0-9]", ""); 
		int price1 = Integer.parseInt(priceNumberOnly1);
		System.out.println("Price of the first product: " + price1);
		
		// click on the first resulting watch.
		driver.findElement(By.xpath("//div[@class='ProductModule__dummyDiv']")).click();
		
		//compare two price are similar 
									
				//getting all address
				Set<String> setAddress = driver.getWindowHandles();
							
				//declaring an empty List
				List<String>listAddress = new ArrayList <String>(setAddress);
								
				//Transferring the driver focus
				String childAddress = listAddress.get(1);
				driver.switchTo().window(childAddress);
											
			//Extracting the price of element on Next Page	
				WebElement priceSecond = driver.findElement(By.xpath("//h3[text()='MRP:  ₹4995']"));
				String textSecond = priceSecond.getText();
				String priceNumberOnly2 = textSecond.replaceAll("[^0-9]", ""); 
				int price2 = Integer.parseInt(priceNumberOnly2);
				System.out.println("Price of the Second product: " + price2);
				
				if(price1 == price2)
				{
					System.out.println("Price Clicked and price Opened are Same");
				}
		
		//click Add to cart and get count from the cart icon
		driver.findElement(By.xpath("//span[text()='ADD TO BAG']")).click();
		WebElement cartNumber = driver.findElement(By.xpath("//span[text()='1']"));
		String textCart = cartNumber.getText();
		System.out.println("Number in Cart: " + textCart);
		
		//Click on the cart
		driver.findElement(By.xpath("//span[text()='1']")).click();
		
		//Take a snap of the resulting page. 
		
		//Close All the opened windows one by one
		driver.close();
		driver.quit();
	}

}
