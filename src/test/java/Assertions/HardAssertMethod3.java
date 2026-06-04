package Assertions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HardAssertMethod3 {
	public static WebDriver driver =null;
	@BeforeMethod
	public void pre() {
	assertNull(driver,"driver does not contain null");
	driver = new ChromeDriver();
	assertNotNull(driver,"driver contains null data");
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	}
	@Test
	public void main3() {
		String expected_url = "https://demowebshop.tricentis.com/";
		String actual_url1 =driver.getCurrentUrl();
		assertEquals(actual_url1, expected_url,"i am not in dws");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("priyaroy12@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Priya123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		String actual_url2 =driver.getCurrentUrl();
		assertNotEquals( expected_url,actual_url2,"defect is found becasue login is sucessfull with invalid credensial");
		WebElement forgotPassword = driver.findElement(By.className("forgot-password"));
		assertTrue(forgotPassword.isDisplayed(),"forrgot password element is not displyed");
		WebElement email = driver.findElement(By.id("Email"));
		String textValue = email.getAttribute("value");
		assertFalse(("".equals(textValue)));
		
		
	}
	@AfterMethod
	public void post() {
		driver.close();
	}

}
