package Assertions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HardAssertMethod2 {
	WebDriver driver =null;
	@BeforeMethod
	public void pre() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	}
	@Test
	public void main() {
		String expected_url = "https://demowebshop.tricentis.com";
		String actual_url1 =driver.getCurrentUrl();
		assertEquals(actual_url1, expected_url,"i am not in dws");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("priyaroy1@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Priya@123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		String actual_url2 =driver.getCurrentUrl();
		assertNotEquals( expected_url,actual_url2,"defect is found becasue login is sucessfull with invalid credensial");
		
	}
	@AfterMethod
	public void post() {
		driver.close();
	}
}
