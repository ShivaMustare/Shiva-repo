import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class dropdown2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	      driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	      driver.findElement(By.id("divpaxinfo")).click();
	      //driver.findElement(By.id("hrefIncAdt")).click(); // this will click once
	      //need to click + option 4 times then use for loop or while loop
	      //While loop 1.initialize, 2. condition, 3.increment
	      System.out.println( driver.findElement(By.xpath("//div/div[@id='divpaxinfo']")).getText());
	      int i = 1;
	      while(i<5)
	      {
	    	  driver.findElement(By.id("hrefIncAdt")).click(); 
	    	  i++;
	      }
	      driver.findElement(By.xpath("//div[@class='ad-row align-center']/input")).click();
	     // Assert.assertEquals(false, null)
	      Assert.assertEquals(driver.findElement(By.xpath("//div/div[@id='divpaxinfo']")).getText(), "5 Adult");
	    // System.out.println( driver.findElement(By.xpath("//div/div[@id='divpaxinfo']")).getText());
	     driver.close();
	}

}
