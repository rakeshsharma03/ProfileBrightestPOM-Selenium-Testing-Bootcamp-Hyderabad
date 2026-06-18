package com.ProfileBrightestPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class  ProfileBrightestLoginPage
{
	WebDriver driver;
	
	public ProfileBrightestLoginPage(WebDriver driver) 
	{
		this.driver = driver;
	}
	
	@FindBy(xpath = "//input[@id='id_login']")
	WebElement Username;
	
	@FindBy(xpath = "//input[@id='id_password']")
	WebElement password;
	
	@FindBy(xpath = "//button[@id='signin-button']")
	WebElement signinbtn;
	
	public void login_Practice(String uname,String pass) throws Exception 
	{
		Thread.sleep(5000);
		Username.sendKeys(uname);
		password.sendKeys(pass);
		signinbtn.click();
	}
}
