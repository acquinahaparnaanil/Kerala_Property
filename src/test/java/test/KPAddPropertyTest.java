package test;

import org.testng.annotations.Test;

import base.KPBaseClass;

public class KPAddPropertyTest extends KPBaseClass {

	@Test
	public void AddPropertyTest() throws InterruptedException
	{
	    test = extent.createTest("Add Property Test");

	   // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	   // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")));

	    ap.clickAddProperty();

	    ap.addPropertySetValues(
	        "sale", "regular", "Heavenly Homes – Plot No. 45", "4", "3500000",
	        "6", "3", "8", "Serene Haven 23/07",
	        "Invest in Growing Locations of Kerala",
	        "Prime property for sale in a sought-after location.");

	    ap.submitClick();
	}
}
