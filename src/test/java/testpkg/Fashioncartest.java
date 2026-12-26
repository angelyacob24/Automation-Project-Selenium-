package testpkg;

import org.testng.annotations.Test;

import basepkg.Fashionornarebase;

public class Fashioncartest extends Fashionornarebase {
	
	@Test
	public void cartverfy() throws Exception
	{
		fashionornareloginpageobj.loginmthd("angelyacob3@gmail.com", "Angel@2004");
		fashionhomeobj.homemthd();
		fashioncartobj.cartmthd();
	}
	

	
}
