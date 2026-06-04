package system;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Pim {
		@Test(priority = 8)
		public void tc_009() {
			org.testng.Reporter.log("i am tc_009",false);
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.royalenfield.com/in/en/home/");
			driver.close();
			
		}
	@Test(priority = 9)
	public void tc_010() {
		    org.testng.Reporter.log("i am tc_010",false);
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.yamaha-motor-india.com/");
			driver.close();
			
		}

}
