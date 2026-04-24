package waitquestions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties.Value;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Question2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		driver.findElement(By.xpath("//input[@type='button']")).click();
		System.out.println("hi");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
	WebElement e = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//form//input[@id='passnew']")));
		System.out.println("Got it");
		
	/*	try {wait.until(ExpectedConditions.elementToBeSelected(e));
		Assert.assertTrue(e.isEnabled(), "Enabled");
		}
		finally {
			 Assert.fail( "Failed to enable password field");
		}
	*/
		e.sendKeys("password");
	 String value =       e.getAttribute("value");
	 System.out.println(value + "PASSWORD ENTERED SUCCESSFULLY");
		

        
       
     //   Assert.assertTrue(Value.c,"Failed")
		
		
		
		
		
		
		
		
		
		
		
	}

}
