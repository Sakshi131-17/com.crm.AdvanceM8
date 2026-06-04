package Assertions;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssertMethods {
	@Test
	public void main() {
//		String expected_url = "https://demowebshop.tricentis.com/";
		String expected_url = "https://demowebshop.tricentis.com";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		String actua_url = driver.getCurrentUrl();
//		assertEquals(actua_url, expected_url,"i am  in dws");
		assertEquals(actua_url, expected_url,"i am not in dws");
		driver.close();
	}

}
