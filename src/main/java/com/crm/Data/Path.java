package com.crm.Data;

public class Path {
	private final String conPath = ".\\src\\test\\resources\\Configuration.properties";
	public String getConPath(){
		return this.conPath;
		
	}
	
private static final String dwsLogin ="C:\\Selenium\\DwsLogin.xlsx";
public static String getDwsLogin() {
	return dwsLogin;
}

private static final String pathFile="";
public static String getFilePath() {
	return pathFile;
}

}
