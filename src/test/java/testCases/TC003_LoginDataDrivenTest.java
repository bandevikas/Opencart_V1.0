package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjeccts.HomePage;
import pageObjeccts.LoginPage;
import pageObjeccts.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDataDrivenTest extends BaseClass
{
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="DataDriven")
	public void verify_loginDDT(String email, String pwd, String expResult)
	{
		try
		{
		
		logger.info("*****Staring TC003_LoginDataDrivenTest****");
		//HomePage
		HomePage hp=new HomePage(driver);		//getting data provider from different package and class
		hp.clickMyAccount();
		logger.info("**** Clicked on My Acccount ***");
		hp.clickLogin();
		logger.info("**** Clicked on Login ***");
		
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.inpemail(email);
		logger.info("**** Email address entered ***");
		lp.inpPassword(pwd);	//from config.properties
		logger.info("**** Password entered ***");
		lp.clickLogin();
		logger.info("**** Clicked on Login button ***");
		
		//MyAccount
		MyAccountPage myAccPage=new MyAccountPage(driver);
		logger.info("**** Validating Account page is displayed. ***");
		boolean targetPage = myAccPage.isMyAccountPageExists();
		Assert.assertTrue(targetPage);	
		
		/* Data is valid - login success - test case pass - logout
		 				   login failed - test case failed
		 	Data is invalid - login success - test case failed - logout
		 					login failed - test case pass
		 
		 */
		
		if(expResult.equalsIgnoreCase("valid"))
		{
			if(targetPage==true)
			{
				Assert.assertTrue(true);
				myAccPage.clickLogout();
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(expResult.equalsIgnoreCase("invalid"))
		{
			if(targetPage==true)
			{
				myAccPage.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		
		}
		catch(Exception e)
		{
			Assert.fail();
		}

		logger.info("*****Finished TC003_LoginDataDrivenTest****");
		
		
	}
	

}
