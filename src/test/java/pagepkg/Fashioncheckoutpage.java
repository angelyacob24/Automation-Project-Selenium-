package pagepkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Fashioncheckoutpage {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"address1_1\"]") WebElement address;
	@FindBy(xpath="//*[@id=\"postal_code_1\"]") WebElement pincode;
	@FindBy(xpath="//*[@id=\"city_1\"]") WebElement city;
	@FindBy(xpath="//*[@id=\"state_1\"]") WebElement state;
	@FindBy(xpath="//*[@id=\"mobile\"]") WebElement phoneno;
	@FindBy(xpath="//*[@id=\"cod\"]") WebElement cod;
	@FindBy(xpath="//*[@id=\"place_order_btn\"]") WebElement placeorder;
	
	
	public Fashioncheckoutpage (WebDriver driver) {  
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void checkoutmthd(String ad,String pin,String ci,String st,String ph) throws Exception
	
	{
		address.sendKeys(ad);
		pincode.sendKeys(pin);
		city.sendKeys(ci);
		state.sendKeys(st);
		phoneno.clear();
		phoneno.sendKeys(ph);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 600);");
		Thread.sleep(2000);
		cod.click();
		placeorder.click();
		
	}
	
}
		
	
	


