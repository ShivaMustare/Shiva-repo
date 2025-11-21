package endToEndTesting;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class SpiceJetEnd2End {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		selectFrom(driver);
		selectCurrentDate(driver);
		selectCheckBox(driver);
		selectTripType(driver);
		addPassengers(driver);
		selectCountry(driver);
		clickonSearch(driver);
		// driver.close();

	}

	public static void selectFrom(WebDriver driver) throws InterruptedException {
		// driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='BLR']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']"))
				.click();

	}

	public static void selectCurrentDate(WebDriver driver) {
		// driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.cssSelector("#ctl00_mainContent_view_date1")).click();
		driver.findElement(By.xpath("//a[contains(@class,'ui-state-active')]")).click();
	}

	public static void selectCheckBox(WebDriver driver) {
		// driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

		if (driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount")).isSelected()) {
			Assert.assertTrue(true);
		} else {
			driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount")).click();
		}
		// driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount")).click();
		// System.out.println(driver.findElement(By.id("ctl00_mainContent_chk_SeniorCitizenDiscount")).isSelected());
	}

	public static void selectTripType(WebDriver driver) {
		// driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.name("ctl00$mainContent$rbtnl_Trip")).click();

		if (driver.findElement(By.id("Div1")).getAttribute("style").contains("1")) {
			System.out.println("Test Failed Return date button is enabled with one way trip");
		}

	}

	public static void addPassengers(WebDriver driver) {
		// driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("divpaxinfo")).click();
		int i = 1;
		while (i < 5) {
			driver.findElement(By.id("hrefIncAdt")).click();
			i++;
		}
		// driver.findElement(By.id("divpaxinfo")).getText();
		Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5 Adult");
		driver.findElement(By.id("btnclosepaxoption")).click();
	}

	public static void addCurrencyType(WebDriver driver) {
		// driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		WebElement ele = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select option = new Select(ele);
		option.selectByValue("INR");
	}

	public static void selectCountry(WebDriver driver) throws InterruptedException {
		// driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.xpath("//input[contains(@class,'ui-autocomplete-input')]")).sendKeys("ind");
		Thread.sleep(2000);
		List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item']"));
		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase("india")) {
				option.click();
			}
		}
	}

	public static void clickonSearch(WebDriver driver) {
		driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();
	}

}
