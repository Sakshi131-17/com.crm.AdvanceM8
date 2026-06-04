package HelperMethods;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base;

public class usingConfigirationMethod extends Base {
	@Test
	public void tc_001() {
		driver.findElement(By.id("small-searchterms")).sendKeys("Laptop");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		System.out.println("TC_001");
	}
	

}
