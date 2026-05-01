package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KPAddPropertyPage {

	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement AddProperty;
	
	@FindBy(id="proptype")
	WebElement propertyfor;
	
	@FindBy(id="listtype")
	WebElement listingplan;
	
	@FindBy(id="proplabel")
	WebElement propertylabel;
	
	@FindBy(id="propcategory")
	WebElement Category;
	
	@FindBy(id="propcost")
	WebElement expectedprice;
	
	@FindBy(id="propbeds")
	WebElement noofBeds;
	
	@FindBy(id="propbaths")
	WebElement noofBaths;
	
	@FindBy(id="district")
	WebElement District;
	
	@FindBy(id="proplocation")
	WebElement Location;
	
	@FindBy(id="propaddress")
	WebElement Address;
	
	@FindBy(id="introlabel")
	WebElement titleforAdvertisement;
	
	@FindBy(xpath="//iframe") 
	WebElement iframeSummary;
	
	@FindBy(xpath="/html/body") 
	WebElement Summaryelement;
	
	@FindBy(id="userfile")
	WebElement propertyphoto;
	
	@FindBy(id="sub_frmproperty")
	WebElement submitbutton;


	public KPAddPropertyPage(WebDriver driver) {
		this.driver = driver;
	    PageFactory.initElements(driver, this);
	}
	
	public void clickAddProperty()
	{
		AddProperty.click();
	}
	
	public void addPropertySetValues(String propertyFor, String listingPlan, String label, String category, String price, 
	        String beds, String baths, String district, String address, String title, String summary) throws InterruptedException
	{
	    //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    new Select(propertyfor).selectByValue(propertyFor);
	    new Select(listingplan).selectByValue(listingPlan);

	    propertylabel.clear();
	    propertylabel.sendKeys(label);

	    new Select(Category).selectByValue(category);

	    expectedprice.clear();
	    expectedprice.sendKeys(price);

	    noofBeds.clear();
	    noofBeds.sendKeys(beds);

	    noofBaths.clear();
	    noofBaths.sendKeys(baths);

	    new Select(District).selectByValue(district);

	   // wait.until(ExpectedConditions.elementToBeClickable(Location));
	    Thread.sleep(3000);
	    Location.click();
	    new Select(Location).selectByValue("31");
	   
	    Address.clear();
	    Address.sendKeys(address);

	    titleforAdvertisement.clear();
	    titleforAdvertisement.sendKeys(title);

	    //wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframeSummary));
	    driver.switchTo().frame(iframeSummary);
	    Summaryelement.sendKeys("Prime property for sale in a sought-after location.");
	    driver.switchTo().defaultContent();

	    propertyphoto.sendKeys("C:\\Users\\ACQUINAH\\Pictures\\KeralaProperty.jpg");
	}

	public void submitClick() {
		submitbutton.click();
		
	}
}

