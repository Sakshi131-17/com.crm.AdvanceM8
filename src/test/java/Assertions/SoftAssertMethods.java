package Assertions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertMethods {
	public static WebDriver driver =null;
	public static SoftAssert soft = null;
	@BeforeMethod
	public void pre() {
		soft = new SoftAssert();
		soft.assertNotNull(driver,"driver contains null data");
		driver = new ChromeDriver();
		soft.assertNull(driver,"driver does not contain null");
		System.out.println("Before Method");
	}
	@Test
	public void main() {
		String expected_url = "https://demowebshop.tricentis.com/";
		String actual_url1 =driver.getCurrentUrl();
		soft.assertEquals(actual_url1, expected_url,"i am not in dws");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("priyaroy12@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("priya123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		String actual_url2 =driver.getCurrentUrl();
		soft.assertNotEquals( expected_url,actual_url2,"defect is found becasue login is sucessfull with invalid credensial");
		WebElement forgotPassword = driver.findElement(By.className("forgot-password"));
		soft.assertTrue(forgotPassword.isDisplayed(),"forrgot password element is not displyed");
		WebElement email = driver.findElement(By.id("Email"));
		String textValue = email.getAttribute("value");
		soft.assertFalse(("".equals(textValue)));
		
	}
	@AfterMethod
	public void post() {
		driver.close();
		System.out.println("After method");
		soft.assertAll();
	}
	


}
