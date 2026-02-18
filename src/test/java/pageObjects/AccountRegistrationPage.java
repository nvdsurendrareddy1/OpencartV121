package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
	
	public AccountRegistrationPage(WebDriver driver) 
	{
		super(driver);
	}
	
@FindBy(xpath = "//input[@id='input-firstname']")
WebElement txtFirstName;

@FindBy(xpath = "//input[@id='input-lastname']")
WebElement txtLastName;

@FindBy(xpath = "//input[@id='input-email']")
WebElement txtEMail;

@FindBy(xpath = "//input[@id='input-telephone']")
WebElement txtTelephone;

@FindBy(xpath = "//input[@id='input-password']")
WebElement txtPassword;

@FindBy(xpath = "//input[@id='input-confirm']")
WebElement txtConfirmPassword;

@FindBy(xpath = "//label[normalize-space()='Yes']")
WebElement selectSubscribe;

@FindBy(xpath = "//input[@type='checkbox']")
WebElement ckdPolicy;

@FindBy(xpath = "//input[@value='Continue']")
WebElement btnContinue;

@FindBy(xpath = "//h1[text()='Your Account Has Been Created!']")
WebElement msgConfirmation;

public void setFirstName(String fname) {
	txtFirstName.sendKeys(fname);
}

public void setLastName(String lname) {
	txtLastName.sendKeys(lname);
}

public void setEmail(String email) {
	txtEMail.sendKeys(email);
}

public void setTelephone(String tel) {
	txtTelephone.sendKeys(tel);
}

public void setPassword(String pwd) {
	txtPassword.sendKeys(pwd);
}

public void setConfirmPassword(String pwd) {
	txtConfirmPassword.sendKeys(pwd);
}

public void selectSubscribe() {
	selectSubscribe.click();
}

public void setPrivacyPolicy() {
	ckdPolicy.click();
}

public void clickContinue() {
	//solution 1
	btnContinue.click();
	
	//solution 2
	//btnContinue.submit();
	
	//solution 3
	//Actions act = new Actions(driver);
	//act.moveToElement(btnContinue).click().perform();
	
	//solution 4
	//JavascriptExecutor js = (JavascriptExecutor)driver;
	//js.executeScript("arguments[0].click();", btnContinue);
	
	//solution 5
	//btnContinue.sendKeys(Keys.RETURN);
	
	//solution 6
	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	//wait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
}

public String getConfirmationMsg() {
	try {
	return (msgConfirmation.getText());
	} catch (Exception e) {
		return (e.getMessage());
	}
}
}
