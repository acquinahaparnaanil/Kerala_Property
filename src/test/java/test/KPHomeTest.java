package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.KPBaseClass;

public class KPHomeTest extends KPBaseClass {
 
	
	@Test(priority=1)
	public void titleVerify()
	{
		test = extent.createTest("Title Verify Test");

	    String actualTitle = hp.homePageTitleVerification();
	    System.out.println(actualTitle);

	    Assert.assertTrue(actualTitle.contains("Kerala Property"));
		     
	}
	
	@Test(priority=2)
	public void textVerify() 
	{
		test = extent.createTest("Text Verify Test");
	    String actualText = hp.homeTextVerify();  
        System.out.println("TextVerify--- " + actualText);
        Assert.assertTrue(actualText.contains("My Properties"));
    }
	
}
