package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test(groups= {"Sanity","Master"})
	public void testRegistration() {
		try {
			
			HomePage hp = new HomePage(driver);
			logger.info("*** Starting TC001_AccountRegistrationTest ***");
			hp.clickAccount();
			hp.clickRegister();

			logger.info("---Register an account---");
			RegistrationPage regp = new RegistrationPage(driver);
			regp.setFirstName(randomString().toUpperCase());
			regp.setLastName(randomString().toUpperCase());
			regp.setEmail(randomString() + "@gmail.com");
			regp.setTelephone(randomNumber());

			String pwd = randomAlphaNumeric();
			regp.setPassword(pwd);
			regp.setConfPassword(pwd);
			regp.clickPolicy();
			regp.clickContinue();

			logger.info("---Validating confirmation message---");
			String confirmmsg = regp.getmsgConfirmation();
			Assert.assertEquals(confirmmsg, "Your Account Has Been Created!");
		} catch (Exception e) {
			logger.error("Test Failed");
//			logger.debug("Debug logs");
            Assert.fail();
		}

		logger.info("*** Finished TC001_AccountRegistrationTest ***");
	}
}
