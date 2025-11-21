import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownStatic {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	     // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	      driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	      WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
	      // select is a class in selenium 
	      Select dropdown = new Select(staticDropdown);
	      dropdown.selectByIndex(1);
	      // to check whether we are selecting right option 
	      // getfirstselectedOption will return selected option
	     System.out.println(dropdown.getFirstSelectedOption().getText());
	     dropdown.selectByVisibleText("AED");
	     System.out.println(dropdown.getFirstSelectedOption().getText());
	    // <option value="USD" xpath="1">USD</option>
	     dropdown.selectByValue("USD");
	     System.out.println(dropdown.getFirstSelectedOption().getText());
	     driver.close();
	   
	      
	      

	}

}
