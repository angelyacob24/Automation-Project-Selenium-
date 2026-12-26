package basepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.Fashioncart;
import pagepkg.Fashioncheckoutpage;
import pagepkg.Fashionhomepage;
import pagepkg.Fasionornareloginpage;

public class Fashionornarebase {
	
	public static WebDriver driver;
	public Fasionornareloginpage fashionornareloginpageobj;
	public Fashionhomepage fashionhomeobj;
	public Fashioncart fashioncartobj;
	public Fashioncheckoutpage checkoutobj;
	
	@BeforeTest
	
	public void browsersetup()
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("incognito");
		driver=new ChromeDriver(options);
		driver.get("https://fashionfromornare.in/login-signup");
		driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
       
	}
	
	@BeforeMethod
	
	public void objmethods()
	{
		fashionornareloginpageobj=new Fasionornareloginpage(driver);
		fashionhomeobj=new Fashionhomepage(driver);
		fashioncartobj=new Fashioncart(driver);
		checkoutobj=new Fashioncheckoutpage(driver);
	}

}
