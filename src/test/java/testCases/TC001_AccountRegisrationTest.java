package testCases;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjeccts.AccountRegistrationPage;
import pageObjeccts.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegisrationTest extends BaseClass
{
	
	@Test(groups={"Regression","Master"})
	public void verify_Account_registration()
	{
		
		logger.info("**** Starting TC001_AccountRegisrationTest ****");
		
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("**** Clicked on my account link ****");
		
		hp.clickRegister();
		logger.info("**** Clicked on Register link ****");
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		logger.info("**** Providing customer detail ****");
		regpage.inpFirstName(randomeString().toUpperCase());
		regpage.inpLastName(randomeString().toUpperCase());
		regpage.inpEMail(randomeString()+"@gmail.com");
		regpage.inpTelephone(randomeNumber());
		
		String password=randomeAlphaNumber();
		regpage.inpPassword(password);
		regpage.inpConfirmPassword(password);
		
		regpage.chkPolicy();
		regpage.clickContinue();
		
		logger.info("**** Validating expected message... ****");
		Assert.assertEquals(regpage.getConfirmationMsg(), "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			logger.error("Test Fail...");
//			logger.debug("Debug logss...");
			Assert.fail();
		}
		
		
	}
	
	public String randomeString()
	{
		String genaratedstring = RandomStringUtils.randomAlphabetic(5);
		return genaratedstring;
	}
	
	public String randomeNumber()
	{
		String genaratedNumber=RandomStringUtils.randomNumeric(10);
		return genaratedNumber;
	}
	
	public String randomeAlphaNumber()
	{
		String genaratedstring = RandomStringUtils.randomAlphabetic(3);
		String genaratedNumber=RandomStringUtils.randomNumeric(3);
		
		return (genaratedstring+"@"+genaratedNumber);
	}
}
