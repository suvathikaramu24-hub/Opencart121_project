package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*
 * Data is valid - login success -test pass- logout
 *               -login failed - test fail
 *               
 *  Data is invalid - login sucess- test fail - logout
 *                   -login failes - test pass 
 */


public class TC003_Verify_LoginDDT extends BaseClass {
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups= {"Regression"}) //getting data providers from diff package
	public void testLoginDDT(String email,String pwd,String exp)
	{
		
		try
		{
		logger.info("*** Starting TC003_Verify_LoginDDT ***");
		HomePage hp=new HomePage(driver);
		hp.clickAccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clkbutton();
	
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetPage=macc.isMyAccountPageExists();
		
		logger.info("---- Validating LoginDDT Test ----");
		if(exp.equalsIgnoreCase("valid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
			
		}
		
		if(exp.equalsIgnoreCase("invalid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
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
		
		logger.info("*** finished TC003_Verify_LoginDDT ***");
	}	

}
