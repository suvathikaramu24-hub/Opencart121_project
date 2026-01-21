package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_Verify_LoginTest extends BaseClass {
	
	@Test(groups= {"Sanity","Regression"})
	public void LoginTest()
	{
		try
		{
		logger.info("*** Starting TC002_Verify_LoginTest ***");
		HomePage hp=new HomePage(driver);
		hp.clickAccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(prop.getProperty("email"));
		lp.setPassword(prop.getProperty("password"));
		lp.clkbutton();
		
		logger.info("---- Validating Login Test ----");
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetPage=macc.isMyAccountPageExists();
		Assert.assertEquals(targetPage, true, "Login Failed");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("*** Finished TC002_Verify_LoginTest ***");
		
	}

}
