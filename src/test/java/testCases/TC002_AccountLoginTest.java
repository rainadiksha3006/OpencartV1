package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_AccountLoginTest extends BaseClass{
			
			
	@Test(groups={"Sanity","Master"})
	public void loginTest()
	{
		logger.info("****** Starting TC002_AccountLoginTest ******");
		try
		{
		HomePage hp= new HomePage(driver);
		hp.clickMyAccount();
		logger.info("****** Clicked on My Account Link ******");
		hp.clickLogin();
		logger.info("****** Clicked on Login Link ******");
		
		
		LoginPage lp = new LoginPage(driver);
		logger.info("****** Providing Login details... ******");
		lp.setEmailAddr(p.getProperty("email"));
		lp.setPassword(p.getProperty("password")); // p is Properties class object which is created in BaseClass & here in this class we are extending/inherting the BaseClass so all variables & methods can be used in the child class
		lp.clickLogin();

		
		MyAccountPage ap = new MyAccountPage(driver);
		logger.info("****** Validating My Account Page Exists ******");
		boolean targetPage=ap.isMyAccountpageExists();
		//Assert.assertEquals(targetPage, true,"Login failed");
		Assert.assertTrue(targetPage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("****** Finished TC002_AccountLoginTest ******");

	}
}
