	package com.crm.FileUtility;

	import java.io.File;
	import java.io.IOException;
	import java.time.LocalDateTime;

	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.io.FileHandler;

	public class Screenshot {
	public static String filename() {
		LocalDateTime dateTime = LocalDateTime.now();
		String dynamic = dateTime.toString().replaceAll(":", "-");
		String fileName = "DWSHome"+dynamic;
		return fileName;
	}
	public static void takeScreenshot(WebDriver driver,String path,String fileName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File(path+fileName+".png");
		FileHandler.copy(from, to);
	}
	

}
