package pagepkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Fasionornareloginpage {
	
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[2]/div/div/div/main/div/div/div/div/div/div/div/form/div[1]/div/input") WebElement Email;
	@FindBy(xpath="/html/body/div[2]/div/div/div/main/div/div/div/div/div/div/div/form/div[2]/div/input") WebElement password;
	//@FindBy(xpath="//*[@id=\"customer_login\"]/button") WebElement loginbtn;
	
	
	
	public Fasionornareloginpage(WebDriver driver) {  
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void loginmthd(String em,String pwd)
	{

		Email.sendKeys(em);
		password.sendKeys(pwd);
		
		new Actions(driver).scrollByAmount(0, 250).perform();
	
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[2]/div/div/div/main/div/div/div/div/div/div/div/form/div[3]/button"))).click();
		//Thread.sleep(3000);
        
    }
		
	}
	
	


