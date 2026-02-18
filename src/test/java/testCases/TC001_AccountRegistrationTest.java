package testCases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass2;
import utilities.AllureListenerReports;

@Listeners(AllureListenerReports.class)
public class TC001_AccountRegistrationTest extends BaseClass2 {
	
	@Step("TC001_AccountRegistrationTest")
	@Description("Account Registration Page Checking")
	@Epic("TC001")
	@Feature("Feature1: Verifying the account registration page features")
	@Story("Story: Account Details")
	@io.qameta.allure.Severity(SeverityLevel.MINOR)
	@Test(groups={"Regression", "Master"})
	public void VERIFY_ACCOUNT_REGISTRATION() throws InterruptedException 
	{
		logger.info("**** Starting TC001_AccountRegistrationTest ****");
		
		try {
		HomePage hp = new HomePage(getDriver());
		hp.clickMyAccount();
		logger.info("**** Clicked on My Account Link ****");
		hp.clickRegister();
		logger.info("**** Clicked on Register Link ****");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(getDriver());
		
		logger.info("Providing Customer Details....");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		
		regpage.setTelephone(randomNumeric());
		Thread.sleep(2000);
		
		String password = randomAlphaNumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		regpage.selectSubscribe();
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("Validating Expected Message....");
		String confmsg = regpage.getConfirmationMsg();
		
		if(confmsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		} 
		else
		{
			logger.error("Test Failed....");
			logger.debug("Debug Logs....");
			Assert.assertTrue(false);
		}
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		} 
		catch(Exception e) 
		{
			Assert.fail();
		}
		logger.info("**** Finished TC001_AccountRegistrationTest ****");
	}
	
}
