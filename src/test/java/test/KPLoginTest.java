package test;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.KPBaseClass;


public class KPLoginTest extends KPBaseClass{
	
	@Test
	public void loginTest()
	{
		test = extent.createTest("Valid Login Test"); 
		lp.setValues("acquinahaparnaanil@gmail.com", "Acquinah123");
		lp.loginClick();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.urlContains("myhome"));
		
		String expectedUrl = "https://keralaproperty.in/member/myhome/";
		String actualUrl = driver.getCurrentUrl();
		
		Assert.assertEquals(actualUrl, expectedUrl);
	}
	
}
