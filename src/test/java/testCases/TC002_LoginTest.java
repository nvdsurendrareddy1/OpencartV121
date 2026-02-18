package testCases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Step;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass2;
import utilities.AllureListenerReports;

@Listeners(AllureListenerReports.class)
public class TC002_LoginTest extends BaseClass2
{
	@Step("TC002_LoginTest")
	@Test(groups={"Sanity", "Master"})
	public void verifyLogin() 
	{
		logger.info("**** Starting TC002_LoginTest ****");
		try 
		{
		//Home page
		HomePage homepage = new HomePage(getDriver());
		homepage.clickMyAccount();
		homepage.clickLogin();
		
		//Login page
		LoginPage loginpage = new LoginPage(getDriver());
		loginpage.setEmail(p.getProperty("email"));
		loginpage.setPassword(p.getProperty("password"));
		loginpage.clickLogin();
		
		//MyAccount page
		MyAccountPage myaccountpage = new MyAccountPage(getDriver());
		boolean targetPage = myaccountpage.isMyAccountPageExists();
		
		//Assert.assertEquals(targetPage, true, "Login Failed");
		Assert.assertTrue(targetPage);
		
		} catch (Exception e) 
		{
			Assert.fail();
		}
		logger.info("**** Finished TC002_LoginTest ****");
	}
}
