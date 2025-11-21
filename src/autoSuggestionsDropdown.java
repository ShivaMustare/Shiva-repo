import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class autoSuggestionsDropdown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	      driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	      //checkbox = isSelected, 
	      Assert.assertFalse(driver.findElement(By.cssSelector("input[id*='chk_friendsandfamily']")).isSelected());
	     // assert.asserttrue will accept only true condition
	    // System.out.println(driver.findElement(By.cssSelector("input[id*='chk_friendsandfamily']")).isSelected());
	     
	     //Testng assertion
	     //selecting checkbox
	     driver.findElement(By.cssSelector("input[id*='chk_friendsandfamily']")).click();
	     //check whether it is selected or not
	     Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='chk_friendsandfamily']")).isSelected());
	    // System.out.println(driver.findElement(By.cssSelector("input[id*='chk_friendsandfamily']")).isSelected());
	      //autosuggestions
	      driver.findElement(By.id("autosuggest")).sendKeys("ind");
	      
	      //Now grab all auto suggested names 
	      
	     List<WebElement>options = driver.findElements(By.cssSelector("li[class='ui-menu-item']"));
	     
	    // now read the options
	     for(WebElement option :options)
	     {
	    	if( option.getText().equalsIgnoreCase("India")) // check if option matches
	    	{
	    		option.click();
	    		break;
	    	}
	     }

	}

}
