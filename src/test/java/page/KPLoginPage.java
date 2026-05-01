package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KPLoginPage {

WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"ulogin\"]")
	WebElement kpUsername;
	@FindBy(xpath = "//*[@id=\"upass\"]")
	WebElement kpPassword;
	@FindBy(xpath = "//*[@id=\"sub_logbtn\"]")
	WebElement loginButton;
	
	public KPLoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String USERNAME, String PASSWORD)
	{
		
		kpUsername.clear();
		kpUsername.sendKeys(USERNAME);
		kpPassword.clear();
		kpPassword.sendKeys(PASSWORD);
	}
	
	public void loginClick()
	{
		loginButton.click();
	}

}
