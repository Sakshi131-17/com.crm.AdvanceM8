package com.crm.pom;




import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.w3c.dom.html.HTMLTableRowElement;

public class Launch {
	
@FindBy(xpath = "//a[text()='Features']")
public WebElement features;

@FindBy(xpath = "//a[text()='Demo']")
public WebElement demo;

@FindBy(xpath = "//a[text()='Marketplace']")
public WebElement marketplace;

@FindBy(xpath = "//a[text()='Blog']")
public WebElement blog;

@FindBy(xpath = "//a[text()='Download']")
public WebElement download;

@FindBy(xpath= " //li[@class='dropdown']/a[1] ")
public WebElement resources;

@FindBy(className = "btn btn-link navbar-btn")
public WebElement login;

@FindBy(className = "btn btn-black navbar-btn")
public WebElement register;

@FindBy(className = "btn btn-success btn-xl")
public WebElement Start_Now;

@FindBy(linkText = "Quick Guide")
public WebElement quick_guide;

@FindBy(className = "btn btn-white btn-xl")
public WebElement free_download;

@FindBy(xpath = "//a[@class='hero-demo']")
public WebElement view_demo;

@FindBy(xpath = "//a[text()='Get Started']")
public WebElement get_started;

@FindBy(xpath = "//div[@class='page-header']/../ul/li/a")
private List<WebElement> powers;

@FindBy(xpath = "btn btn-primary btn-xl")
private WebElement visit_marketplace;

@FindBy(className = "btn btn-ghost-dark btn-lg hidden-xs")
private WebElement visitAll;

@FindBy(xpath = "//div[@class='col-md-12']/ul/li/a")
private List<WebElement> featured;

@FindBy(xpath = "//div[@class='col-sm-2'][1]/section/ul/li/a")
private List<WebElement> opencart;



public Launch(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public WebElement getFeatuers() {
	return features;
}
public WebElement getDemo() {
	return demo;
}
public WebElement getMarketplace() {
	return marketplace;
}
public WebElement getDownload() {
	return download;
}
public WebElement getResources() {
	return resources;
}
public WebElement getLogin() {
	return login;
}
public WebElement getRegister() {
	return register;
}
public WebElement getStartNow() {
	return Start_Now;
}
public WebElement getQuickGuide() {
	return quick_guide;
}
public WebElement getFreeDownload() {
	return free_download;
}
public WebElement getViewDemo() {
	return view_demo;
}
public WebElement getGetStarded() {
	return get_started;
}
public List<WebElement> getPawers(){
	return powers;
}
public WebElement getVisitMarketplace() {
	return visit_marketplace;
}
public WebElement getVisitAll() {
	return visitAll;
}
public List<WebElement> getFeatured(){
	return featured;
}
public List<WebElement> getOpencart(){
	return opencart;
}
}
