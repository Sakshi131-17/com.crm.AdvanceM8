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
import org.testng.annotations.Test;

public class MultipleExcelData {
	@Test
	public void main() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Selenium\\DwsLogin.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Login");
//		String[][]str = new String[10][2];
		int row = sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println("Row :"+row);
		System.out.println("Colom :"+colom);
		String[][]str = new String[row][colom];
		for(int i = 0;i<10;i++) {
			for(int j = 0;j<2;j++) {
				str[i][j] =sh.getRow(i).getCell(j).toString();
	
			}
			
		}
//		FileInputStream fis = new FileInputStream("C:\\Selenium\\DwsLogin.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Login");
//		String[][]str = new String[10][2];
//		for(int i = 0;i<10;i++) {
//			for(int j = 0;j<2;j++) {
//				str[i][j] =sh.getRow(i).getCell(j).toString();
//				System.out.println(str[i][j]);
//	
//			}
//			System.out.println("=================");
//			
//		}
		
		
		System.out.println(str[1][0]);
		System.out.println(str[1][1]);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(str[1][0]);
		driver.findElement(By.id("Password")).sendKeys(str[1][1]);
		driver.close();
	}

}
