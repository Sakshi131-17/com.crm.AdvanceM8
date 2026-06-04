package system;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Leave {
	@Test(priority = 7)
	public void tc_007() {
		org.testng.Reporter.log("i am tc_007",true);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.toingit.com/");
		driver.close();
		
	}
	@Test(priority = 8)
	public void tc_008() {
		org.testng.Reporter.log("i am tc_008",true);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://magicpin.in/");
		driver.close();
		
	}

}
