package practice;

import java.awt.RenderingHints.Key;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeJavaPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriverManager.chromedriver().setup();
		
		//WebDriver initialization
	//	WebDriver driver = new ChromeDriver();
		
		
		
//Driver options
		//chrome options
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		//options.addArguments("--incognito");
		//options.addArguments("--headless");
		WebDriver driver = new ChromeDriver(options);
		System.out.println("Hi");
		driver.get("https://www.google.com");
	WebElement e = driver.findElement(By.xpath("//textarea[@name='q']"));
			e.sendKeys("amazon.in" );
			
	//	driver.navigate().forward();
	//	driver.navigate().back();
	//	driver.quit();
		
		
		driver.manage().window().minimize();
		
		String currenturl = driver.getCurrentUrl();
		System.out.println("this is " +currenturl);
		
		String title = driver.getTitle();
		System.out.println("this is " +title);
		
		//String pagesource = driver.getPageSource();
		//System.out.println("this is " +pagesource);
	
	
	//WebElement element = driver.findElement(By.className("gb_Z"));
	
	
	}

}
