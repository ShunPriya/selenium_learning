package marathon3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CreateAccount {

    public static void main(String[] args) throws InterruptedException {
    	ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        ChromeDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://login.salesforce.com/");
        driver.findElement(By.id("username")).sendKeys("vidyar@testleaf.com");
        driver.findElement(By.id("password")).sendKeys("Sales@123");
        driver.findElement(By.id("Login")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[@class='slds-icon-waffle']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//button[text()='View All']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@placeholder='Search apps or items...']")).sendKeys("Sales");
        Thread.sleep(5000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        WebElement salesApp = wait.until(ExpectedConditions.elementToBeClickable(
        	    By.xpath("(//mark[text()='Sales'])[3]")));
        	salesApp.click();
        WebElement Opportunities = driver.findElement(By.xpath("//span[text()='Opportunities']"));
        driver.executeScript("arguments[0].click();", Opportunities);
        driver.findElement(By.xpath("//a[@title='New']")).click();
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement oppName = wait1.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//label[text()='Opportunity Name']/following::input[1]")));
        oppName.sendKeys("Salesforce Automation by Priya");
        WebElement amount = wait.until(ExpectedConditions.visibilityOfElementLocated(
        	    By.xpath("//label[text()='Amount']/following::input[1]")));
        	amount.sendKeys("75000");
        //String accountName = "Gokul";
        //driver.findElement(By.xpath("//label[text()='Account Name']/following::input")).sendKeys(accountName);
        WebElement ownershipDD = driver.findElement(By.xpath("//button[@aria-label='Ownership']"));
        driver.executeScript("arguments[0].click();", ownershipDD);
        driver.findElement(By.xpath("//lightning-base-combobox-item[@data-value='public']")).click();
        driver.findElement(By.xpath("//button[@name='SaveEdit']")).click();
        String toastMessage = driver.findElement(By.xpath("//span[@class='toastMessage slds-text-heading--small forceActionsText']")).getText();
        //System.out.println(toastMessage);
        //Assert.assertTrue(toastMessage.contains(accountName),"Verify the Account name");
    }

}
