package testpkg;

import org.testng.annotations.Test;

import basepkg.Fashionornarebase;

public class Fashionornaretest extends Fashionornarebase {
	@Test
	
	public void loginvalidationmthd() throws Exception  
	{
		fashionornareloginpageobj.loginmthd("angelyacob3@gmail.com", "Angel@2004");
		fashionhomeobj.homemthd();
	
	}
	
}
