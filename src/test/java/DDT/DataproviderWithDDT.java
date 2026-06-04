package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.Data.Path;
import com.crm.FileUtility.ReadFromExcel;

public class DataproviderWithDDT {
	@DataProvider(name = "dwsLogin")
	public Object[][] sender2() throws EncryptedDocumentException, IOException{
//		Object[][] obj = new Object[3][2];
//		FileInputStream fis = new FileInputStream(Path.getDwsLogin());
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Login");
//		obj[0][0]=sh.getRow(0).getCell(0).toString();
//		obj[0][1]=sh.getRow(0).getCell(1).toString();
//		obj[1][0]=sh.getRow(1).getCell(0).toString();
//		obj[1][1]=sh.getRow(1).getCell(1).toString();
//		obj[2][1]=sh.getRow(2).getCell(0).toString();
//		obj[2][0]=sh.getRow(2).getCell(1).toString();
//		return obj;
		
		String[][] obj = ReadFromExcel.multipleData(Path.getDwsLogin(),"Login");
		return obj;
		
	} 
	@Test(dataProvider ="dwsLogin")
	public void receiver2(String username, String password) {
		System.out.println(username);
		System.out.println(password);
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.close();
	}
	

}
