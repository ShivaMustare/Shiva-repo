import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamicDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	      driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	      driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
	      driver.findElement(By.xpath("//a[@value='BLR']")).click();
	      Thread.sleep(2000);
	      
	     // driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();// This is one type
	      
	      
	      //if you dont need index then use parent - child reletionship Xpath
	      // Parent is complete section of TO where states are there in that we are selection one state from TO section
	      driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
	      

	}

}
