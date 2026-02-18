package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

//this file actually contains 3 parts
//constructors
//locators
//action methods

public class HomePage extends BasePage 
{
	WebDriver driver;
	
	public HomePage(WebDriver driver) 
	{
		super(driver);
	}
	
@FindBy(xpath = "//span[text()='My Account']")
WebElement lnkMyAccount;

@FindBy(xpath = "//a[text()='Register']")
WebElement lnkRegister;

@FindBy(linkText="Login")
WebElement lnkLogin;

public void clickMyAccount() 
{
lnkMyAccount.click();
}

public void clickRegister() 
{
lnkRegister.click();
}

public void clickLogin() 
{
lnkLogin.click();
}
}
