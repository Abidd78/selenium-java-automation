package tutorialsninja.register;

import static org.testng.Assert.assertTrue;

//import java.sql.Date;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_001 {//used the timestamp for the checking the registration whenever try to register it will not give the error related that the user name already exist
	@Test
	public void REgirterwithvalied() {
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//*[@class='caret']")).click();
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("input-firstname")).sendKeys("Mohammad");
		driver.findElement(By.id("input-lastname")).sendKeys("Abid");
		driver.findElement(By.id("input-email")).sendKeys(generateEmail());
		driver.findElement(By.id("input-telephone")).sendKeys("8736075449");
		driver.findElement(By.id("input-password")).sendKeys("123456");
		driver.findElement(By.id("input-confirm")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@value='0']")).click();
		driver.findElement(By.xpath("//*[@type='checkbox']")).click();
		driver.findElement(By.xpath("//*[@value='Continue']")).click();
		Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());	
		String expected_heading= "Your Account Has Been Created!";
		
		
		Assert.assertTrue(driver.findElement(By.xpath("//div[@id='content']//h1")).
				getText().equals(expected_heading));
//		System.out.println(driver.findElement(By.xpath("//div[@id='content']//h1")).getText());
		driver.findElement(By.linkText("Continue")).click();
		Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());
		driver.quit();
				
	}
//	public static String generateemail() {
//		return new Date().toString().replaceAll(" ","").replaceAll(":", "")+"@gmail.com";
//	}
	public  String generateEmail() {
	    return "abid" + System.currentTimeMillis() + "@gmail.com";
//	}
}
}