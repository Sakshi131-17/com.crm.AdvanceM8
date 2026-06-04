package com.crm.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage {
@FindBy(className = "ico-login")
private WebElement login_link;

@FindBy(id = "Email")
private WebElement email;


@FindBy(id = "Password")
private WebElement password;

@FindBy
}