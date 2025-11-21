import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LearnLocators2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		String Name = "Rahul";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7000));
		String password = getPassword(driver);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys(Name);
		driver.findElement(By.name("inputPassword")).sendKeys(password);
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(2000);
		String loginMsg = driver.findElement(By.xpath("//div/p")).getText();
		Assert.assertEquals(loginMsg,"You are successfully logged in.");
		String personName =driver.findElement(By.xpath("//div[@class='login-container']/h2")).getText();
		Assert.assertEquals(personName, "Hello "+Name+ ",");
		driver.findElement(By.xpath("//button[text()='Log Out']")).click();		//System.out.println(personName);
		driver.close();
	}
	
	public static String getPassword(WebDriver driver) throws InterruptedException
	{
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
		String errpwd = driver.findElement(By.cssSelector("p.infoMsg")).getText();
		String[] splitpwd =errpwd.split("'");
		String password = splitpwd[1].split("'")[0];
		return password;
	}

}
