package testCases;


import org.testng.Assert;
import org.testng.annotations.*;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{

	@Test(groups={"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info("****** Starting TC001_AccountRegistrationTest ******");
		
		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		
		logger.info("****** Clicked on My Account Link ******");

		hp.clickRegister();
		logger.info("****** Clicked on Register Link ******");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		logger.info("****** Providing customer details... ******");
		
		
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com"); //randomly generated email 
		regpage.setPhone(randomNumbers());
		
		String password =randomAlphaNumeric();
		
		regpage.setPassword(password);
		
		regpage.acceptPolicy();
		regpage.clickContinue();
		
		logger.info("Validating expected message");
		
		String  confirmationMsg = regpage.getConfirmationMsg();
		if(confirmationMsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
	
		else
		{
			logger.error("Test Failed....");
			logger.debug("Debug Logs....");
			Assert.assertTrue(false);
		}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("****** Finished TC001_AccountRegistrationTest ******");
	}
	
}
