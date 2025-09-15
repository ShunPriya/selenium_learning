package realtime;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MalabarGold {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Program Files\\Java\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.malabargoldanddiamonds.com/stores/qatar");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement qatarRow = wait.until(ExpectedConditions.visibilityOfElementLocated
				(By.xpath("//td[normalize-space(text())='Qatar']/parent::tr")));
		
		WebElement oldRate = qatarRow.findElement(By.xpath("td[2]"));
        WebElement newRate = qatarRow.findElement(By.xpath("td[3]"));

        System.out.println("Old Rate: " + oldRate.getText());
        System.out.println("New Rate: " + newRate.getText());
        
        List<WebElement> rows = driver.findElements(By.xpath("//table//tr[position() > 1]"));

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 3) {
                String country = cells.get(0).getText();
                String rate22kt = cells.get(1).getText();
                String rate24kt = cells.get(2).getText();
                System.out.println(country + " → 22kt: " + rate22kt + ", 24kt: " + rate24kt);
            }
        }
        
		driver.quit();

	}

}
