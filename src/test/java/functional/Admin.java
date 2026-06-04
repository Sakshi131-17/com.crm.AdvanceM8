package functional;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class Admin {
	
	WebDriver driver = null;
	@Test(priority = 0,groups = "smoke")
	public void tc_001(){
			org.testng.Reporter.log("i am tc_001",true);
			driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://demowebshop.tricentis.com/");
			driver.close();
	}		
		
	@Test(priority = 1,groups = "smoke" )
	public void tc_002() {
		org.testng.Reporter.log("i am tc_002",true);
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.close();

		
	}

}
