package pageObjeccts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage
{

	public AccountRegistrationPage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']") WebElement txtFirstName;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement txtLastName;
	@FindBy(xpath="//input[@id='input-email']") WebElement txteMail;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement txtTelephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement txtPassword;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement txtConfirmPassword;
	@FindBy(xpath="//input[@name='agree']") WebElement chkPolicyCheckBox;
	@FindBy(xpath="//input[@value='Continue']") WebElement btnContinue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfirmation;
//	@FindBy(xpath="") WebElement as;
	
	public void inpFirstName(String fname)
	{
		txtFirstName.sendKeys(fname);
	}
	
	public void inpLastName(String lname)
	{
		txtLastName.sendKeys(lname);
	}
	
	public void inpEMail(String email)
	{
		txteMail.sendKeys(email);
	}
	
	public void inpTelephone(String telephone)
	{
		txtTelephone.sendKeys(telephone);
	}
	
	public void inpPassword(String pwd)
	{
		txtPassword.sendKeys(pwd);
	}
	
	public void inpConfirmPassword(String confirmPwd)
	{
		txtConfirmPassword.sendKeys(confirmPwd);
	}
	
	public void chkPolicy()
	{
		chkPolicyCheckBox.click();
	}
	
	public void clickContinue()
	{
		btnContinue.click();
	}
	
	public String getConfirmationMsg()
	{
		try
		{
			return (msgConfirmation.getText());
		}
		catch(Exception e)
		{
			return (e.getMessage());
		}
	}
}
