package pagepkg;


import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Fashioncart {
	
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[1]/div/div[2]/div/div[1]/div[3]/div[1]/span[10]/a") WebElement Viewcart;
	@FindBy(xpath="/html/body/div[2]/div/div/div/main/div/div/div/div/div/div[2]/a/button") WebElement proceedtobuy;
	
	public Fashioncart(WebDriver driver) {  
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void cartmthd() throws Exception
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, -500);");
		Thread.sleep(2000);
		
		//Alert alert = driver.switchTo().alert();
        //alert.accept();
		
		wait.until(ExpectedConditions.visibilityOf(Viewcart)).click();
		proceedtobuy.click();
		
		
	}
	

}
