package pagepkg;

import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Fashionhomepage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"navbarScroll\"]/ul/li[1]/a[2]") WebElement quickshop;
	@FindBy(xpath="//*[@id=\"navbarScroll\"]/ul/li[1]/ul/li[1]/a") WebElement casualwear;
	@FindBy(xpath="/html/body/div[2]/div/div/div/main/div/div/div[5]/div[2]/div/div[1]/div/div[3]/div[1]/h2/a") WebElement productlink;
	@FindBy(xpath="//*[@id=\"products_data_load\"]/div[1]/div/div[3]/div[2]/div[2]/button") WebElement cartbtn;
    @FindBy(xpath="/html/body/div[1]/div/div[2]/div/div[1]/div[3]/div[1]/span[10]/a") WebElement cartlist;
	
	
	public Fashionhomepage(WebDriver driver) {  
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void homemthd() throws Exception 
	{
	   
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		Actions act=new Actions(driver);
		WebElement quickShopEl = wait.until(ExpectedConditions.visibilityOf(quickshop));
		act.moveToElement(quickShopEl).pause(Duration.ofMillis(800)).perform();
		act.moveToElement(quickshop).perform();
		wait.until(ExpectedConditions.elementToBeClickable(casualwear)).click();
		//casualwear.click();
		//new Actions(driver).scrollByAmount(0, 250).perform();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 400);");
		Thread.sleep(2000);
		cartbtn.click();
		
		
		
		
	
		
		
		
		
		
	    
	    
	    
		//act.click(quickshop).perform();
		//quickshop.click();
		//casualwear.click();
		//productlink.click();
		//addtocart.click();
		
	}

}
