package week4.day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ListInterface {

	public static void main(String[] args) {
				// Launch the browser
				ChromeDriver driver = new ChromeDriver();
				
				// Load the url - get
				driver.get("https://www.amazon.in/");

				// Maximize the browser
				driver.manage().window().maximize();
				
				//Search phones in the search field 
				driver.findElement(By.id("twotabsearchtextbox")).sendKeys("phones");
				driver.findElement(By.id("nav-search-submit-button")).click();
				
				//finding the price of phones 
				List<WebElement> priceOfElements = driver.findElements(By.xpath("//span[@class='a-price-whole']"));
				
				//Getting the Size of List
				int sizeofList = priceOfElements.size();
				System.out.println("Size of List is "+ sizeofList);
				
				//Declare a List
				List<String> priceInString = new ArrayList <String>();
				
				//To extract the price
				for (int i = 0; i < sizeofList; i++)
				{
					String textofPrice = priceOfElements.get(i).getText().replace("₹", "").replace(",", "").trim();	                    
					priceInString.add(textofPrice);
				}
				
				System.out.println("Price of Phones: " + priceInString);
				
				//Sorting
				//Declare a List in Integer
				List<Integer> priceInInteger = new ArrayList <Integer>();
				
				//To convert to integer
				for (int i = 0; i < sizeofList; i++)
				{
					priceInInteger.add(Integer.parseInt(priceInString.get(i)));
					
				}
				
				Collections.sort(priceInInteger);
				System.out.println("Lowest Price: " + priceInInteger.get(0));
				
	}

}
