package com.ProfileBrightestTestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.ProfileBrightestPages.ProfileBrightestLoginPage;

import Helper.BrowserFactory;

public class LoginProfileBrightest {
	@Test
	public void CheckValidUser() throws Exception 
	{
		WebDriver driver = BrowserFactory.BrowserOption("chrome", "https://profile.brightest.org/accounts/login/");
	ProfileBrightestLoginPage loginPagePractice = PageFactory.initElements(driver, ProfileBrightestLoginPage.class);
		loginPagePractice.login_Practice("raka9777741262@gmail.com", "pass@123");
	}
}
