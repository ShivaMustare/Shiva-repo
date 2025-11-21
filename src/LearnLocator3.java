import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnLocator3 {

	public static void main(String[] args) {
		
      WebDriver driver = new ChromeDriver();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
      driver.get("https://rahulshettyacademy.com/AutomationPractice/");
      String buttonName = driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText();
      System.out.println(buttonName);
	}

}
