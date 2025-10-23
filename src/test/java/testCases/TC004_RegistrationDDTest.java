package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC004_RegistrationDDTest extends BaseClass{

	
	@Test(dataProvider="RegistrationData", dataProviderClass=DataProviders.class,groups="Datadriven")
	public void verify_registrationDDT(String fname, String lname, String email, String phone, String pwd) 
	{
		logger.info("****** Starting TC004_RegistrationDDTest ******");
		
		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		
		logger.info("****** Clicked on My Account Link ******");

		hp.clickRegister();
		logger.info("****** Clicked on Register Link ******");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		logger.info("****** Providing customer details... ******");
		
		
		regpage.setFirstName(fname);
		regpage.setLastName(lname);
		regpage.setEmail(email);
		regpage.setPhone(phone);		
		regpage.setPassword(pwd);
		regpage.acceptPolicy();
		regpage.clickContinue();
		
		MyAccountPage map = new MyAccountPage(driver);
		
		
		String  confirmationMsg = regpage.getConfirmationMsg();
		if(confirmationMsg.equals("Your Account Has Been Created!"))
		{
			hp.clickMyAccount();
			map.drpLogout();
			Assert.assertTrue(true);
		}
	
		else
		{
			logger.error("Test Failed....");
			Assert.assertTrue(false);
		}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		
		logger.info("****** Finished TC004_RegistrationDDTest ******");
	}
	
}
