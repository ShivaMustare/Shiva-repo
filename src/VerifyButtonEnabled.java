import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class VerifyButtonEnabled {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	      driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	      
	      System.out.println(driver.findElement(By.id("Div1")).getAttribute("style"));
	      
	      driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
	      
	      if(driver.findElement(By.id("Div1")).getAttribute("style").contains("1"))
	      {
	    	  System.out.println("button enabled");
	    	  Assert.assertTrue(true);
	      }else
	      {
	    	  System.out.println("button is not enabled");
	    	  Assert.assertFalse(false);
	      }
	      
	      //System.out.println(driver.findElement(By.id("Div1")).getAttribute("style"));
	      

	}

}
