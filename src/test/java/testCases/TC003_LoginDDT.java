package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass1;
import utilities.DataProviders2;

public class TC003_LoginDDT extends BaseClass1 {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders2.class)
	public void verify_LoginDDT(String email, String pwd, String exp) {

		logger.info("**** Starting TC003_LoginDDT ****");
		try {
			// Home page
			HomePage homepage = new HomePage(driver);
			homepage.clickMyAccount();
			homepage.clickLogin();

			// Login page
			LoginPage loginpage = new LoginPage(driver);
			loginpage.setEmail(email);
			loginpage.setPassword(pwd);
			loginpage.clickLogin();

			// MyAccount page
			MyAccountPage myaccountpage = new MyAccountPage(driver);
			boolean targetPage = myaccountpage.isMyAccountPageExists();

			/*
			 * Data is valid - login success - test pass - logout Data is valid - login
			 * failed - test fail
			 * 
			 * Data is invalid - login success - test fail - logout Data is invalid - login
			 * failed - test pass
			 */

			if (exp.equalsIgnoreCase("Valid")) 
			{
				if (targetPage == true) 
				{
					myaccountpage.clickLogout();
					logger.info("Valid login credentials: Test Case Passed");
					Assert.assertTrue(true);
				} else 
				{
					Assert.assertTrue(false);
				}
			}
			if (exp.equalsIgnoreCase("Invalid")) 
			{
				if (targetPage == false) 
				{
					logger.info("Invalid login credentials: Test Case Failed");
					myaccountpage.clickLogout();
					Assert.assertTrue(false);
				} else 
				{
					Assert.assertTrue(true);
				}
			}
		} catch (Exception e) {
			Assert.fail("Test failed due to exception: " + e.getMessage());
		}
		logger.info("**** Finished TC003_LoginDDT ****");
	}

}
