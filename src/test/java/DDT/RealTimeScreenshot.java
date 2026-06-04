	package DDT;

	import java.io.IOException;
	import java.time.Duration;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	import com.crm.Data.Path;
	import com.crm.FileUtility.Screenshot;

	public class RealTimeScreenshot {
	@Test
	public void takeScreenshot() throws IOException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.selenium.dev/");
		Screenshot.takeScreenshot(driver,Path.getFilePath(),Screenshot.filename());
		Thread.sleep(2000);
		driver.close();
	}
	}


