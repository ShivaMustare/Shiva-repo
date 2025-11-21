import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningLocaters {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7000));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("raghugunnali231@gmail.com");
		driver.findElement(By.name("inputPassword")).sendKeys("Welcomencr#2026");
		driver.findElement(By.className("signInBtn")).click();
		String errmsg =driver.findElement(By.cssSelector("p.error")).getText();
		System.out.println(errmsg);
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("bharathkumari");
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("bharathkumari123@gmail.com");
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("1234567890");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
		//driver.close();
		String errpwd = driver.findElement(By.cssSelector("p.infoMsg")).getText();
		System.out.println(errpwd);
		String[] splitpwd =errpwd.split("'");
		String password =splitpwd[1].trim();
		driver.findElement(By.cssSelector("div button:nth-child(1)")).click();
		driver.findElement(By.xpath("//form/input[@placeholder='Username']")).sendKeys("RaghuGunalli");
		driver.findElement(By.name("inputPassword")).sendKeys(password);
		Thread.sleep(2000);
		// regular expression xpath //tagname[contains(@attribute,'value')]
		driver.findElement(By.className("signInBtn")).click();
	}

}
