package testpkg;

import org.testng.annotations.Test;

import basepkg.Fashionornarebase;

public class Checkoutest extends Fashionornarebase{

	@Test
	public void cartverfy() throws Exception
	{
		fashionornareloginpageobj.loginmthd("angelyacob3@gmail.com", "Angel@2004");
		fashionhomeobj.homemthd();
		fashioncartobj.cartmthd();
		checkoutobj.checkoutmthd("abchouse", "67890", "paravur", "kerala","8656330976");
		
	}
	

	
}

