package waitquestions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Question3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		
		
		driver.get("https://freelance-learn-automation.vercel.app");
		driver.findElement(By.xpath("//img[@alt='menu']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div//button[@class='nav-menu-item']"))).click();
	//	driver.findElement(By.xpath("//div//button[@class='nav-menu-item']")).click();
		driver.findElement(By.id("email1")).sendKeys("admin@email.com");
		driver.findElement(By.id("password1")).sendKeys("admin@123");
		driver.findElement(By.className("submit-btn")).click();
		WebElement manage = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//span[text()='Manage']")));
		action.moveToElement(manage).perform();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/category/manage']"))).click();
		System.out.println("Console");
		WebElement date = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(normalize-space(),'Add New Category')]")));
				date.click();	
		 System.out.println("Fail");
	//	 Alert alert = driver.switchTo().alert();
		//alert.sendKeys("Python");

	}

}
