package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass2;
import utilities.DataProviders2;

public class TC003_LoginDDT1 extends BaseClass2 {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders2.class, groups="DataDriven")
    public void verify_LoginDDT(String email, String pwd, String exp) {

        logger.info("**** Starting TC003_LoginDDT ****");
        try {
            // Trim Excel data to remove invisible spaces
            email = email.trim();
            pwd = pwd.trim();
            exp = exp.trim();

            // Home page
            HomePage homepage = new HomePage(getDriver());
            homepage.clickMyAccount();
            homepage.clickLogin();

            // Login page
            LoginPage loginpage = new LoginPage(getDriver());
            loginpage.setEmail(email);
            loginpage.setPassword(pwd);
            loginpage.clickLogin();

            // MyAccount page - wait until page loads
            MyAccountPage myaccountpage = new MyAccountPage(getDriver());
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            boolean targetPage = false;
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("css_selector_for_my_account_element")));
                targetPage = myaccountpage.isMyAccountPageExists();
            } catch (Exception e) {
                targetPage = false; // Element not found => login failed
            }

            logger.info("Test data: email=" + email + ", pwd=" + pwd + ", expected=" + exp + ", targetPage=" + targetPage);

            // Check expected vs actual
            if (exp.equalsIgnoreCase("Valid")) {
                if (targetPage) {
                    myaccountpage.clickLogout();
                    Assert.assertTrue(true, "Login succeeded as expected");
                } else {
                    Assert.fail("Login failed for valid credentials: " + email);
                }
            } else if (exp.equalsIgnoreCase("Invalid")) {
                if (targetPage) {
                    myaccountpage.clickLogout();
                    Assert.fail("Login succeeded with invalid credentials: " + email);
                } else {
                    Assert.assertTrue(true, "Login failed as expected for invalid credentials");
                }
            } else {
                Assert.fail("Unknown expected value in Excel: " + exp);
            }

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }

        logger.info("**** Finished TC003_LoginDDT ****");
    }
}
