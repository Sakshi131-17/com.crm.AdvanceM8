package DDT;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.Data.Path;
import com.crm.FileUtility.ReadFromExcel;

public class RealTimeMultipleData {
	@Test
	public void main1() throws EncryptedDocumentException, IOException {
		String [][]str = ReadFromExcel.multipleData(Path.getDwsLogin(), "Login");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(str[1][0]);
		driver.findElement(By.id("Password")).sendKeys(str[1][1]);
		driver.close();
	
	}
	

}
