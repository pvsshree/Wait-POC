package waitquestions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.github.dockerjava.api.command.PullImageCmd;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WaitPracticeQuestions
{
	public static void main(String[] args) {
	
	WebDriverManager.chromedriver().setup();
	
    WebDriver driver = new ChromeDriver();
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    driver.get("https://seleniumpractise.blogspot.com/2025/03/title-changes-after-few-seconds.html");
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));



String title = driver.getTitle();
System.out.println(title);

String expected = "Selenium";
if(title.equals(expected))
{
System.out.println("Verified");
}
else
{	
	System.out.println("Title not verified");
}

//driver.quit();




	}

}