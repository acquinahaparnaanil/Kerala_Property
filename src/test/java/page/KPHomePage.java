package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KPHomePage {

WebDriver driver;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[2]/div/div[1]/h2")
	WebElement myProperty;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[2]/div/div[1]/h2")
	WebElement titleText;
	
	public KPHomePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public String homePageTitleVerification()
	{
		return driver.getTitle();
	}
	
	public String homeTextVerify()
	{
	    return titleText.getText();
	}
}
