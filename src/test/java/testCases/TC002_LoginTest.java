package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjeccts.HomePage;
import pageObjeccts.LoginPage;
import pageObjeccts.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass
{
	
	@Test(groups={"Sanity", "Master"})
	public void verify_login()
	{
		logger.info("**** Starting TC002_LoginTest ***");
		
		try
		{
		//HomePage
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("**** Clicked on My Acccount ***");
		hp.clickLogin();
		logger.info("**** Clicked on Login ***");
		
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.inpemail(p.getProperty("email"));		//from config.properties
		logger.info("**** Email address entered ***");
		lp.inpPassword(p.getProperty("password"));	//from config.properties
		logger.info("**** Password entered ***");
		lp.clickLogin();
		logger.info("**** Clicked on Login button ***");
		
		//MyAccount
		MyAccountPage myAccPage=new MyAccountPage(driver);
		logger.info("**** Validating Account page is displayed. ***");
		Assert.assertTrue(myAccPage.isMyAccountPageExists());
		}
		catch(Exception e)
		{
			Assert.fail();
		}
	}

}
