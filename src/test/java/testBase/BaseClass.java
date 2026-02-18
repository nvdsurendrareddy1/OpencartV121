package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.text.RandomStringGenerator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass
	@Parameters({"os", "browser"})
	public void setup(String os, String br) throws IOException {
		
		// Load config properties file
		FileReader file = new FileReader("./src/test/resources/config.properties");
		p = new Properties();
		p.load(file);
		
		logger = LogManager.getLogger(this.getClass());
		
		switch(br.toLowerCase()) {
			case "chrome":
				ChromeOptions options = new ChromeOptions();
				
				// Disable notifications and password manager popups
				Map<String, Object> prefs = new HashMap<>();
				prefs.put("profile.default_content_setting_values.notifications", 2);
				prefs.put("credentials_enable_service", false);
				prefs.put("profile.password_manager_enabled", false);
				options.setExperimentalOption("prefs", prefs);
				
				// Disable info bar
				options.addArguments("--disable-infobars");
				
				// Accept insecure certs
				options.setAcceptInsecureCerts(true);
				
				driver = new ChromeDriver(options);
				break;
				
			case "firefox":
				driver = new FirefoxDriver();
				break;
				
			case "edge":
				driver = new EdgeDriver();
				break;
				
			default:
				System.out.println("Invalid Browser Name: " + br);
				return;
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
	}
	
	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
	
	public String randomeString() {
		RandomStringGenerator generator = new RandomStringGenerator.Builder()
		        .withinRange('a', 'z').get();
		return generator.generate(5);
	}

	public String randomeNumeric() {
		RandomStringGenerator generator = new RandomStringGenerator.Builder()
		        .withinRange('0', '9').get();
		return generator.generate(10);
	}
	
	public String randomeAlphaNumeric() {
		RandomStringGenerator generatorAlpha = new RandomStringGenerator.Builder()
		        .withinRange('a', 'z').get();
		RandomStringGenerator generatorNum = new RandomStringGenerator.Builder()
		        .withinRange('0', '9').get();
		return generatorAlpha.generate(4) + generatorNum.generate(4);
	}
	
	@BeforeClass(alwaysRun = true)
	public void setClassName(ITestContext context) {
	    String className = this.getClass().getSimpleName();
	    String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
	    String logFileName = className + "_" + timeStamp;
	    ThreadContext.put("testName", logFileName);
	}
	
	@AfterClass(alwaysRun = true)
	public void clearContext() {
	    ThreadContext.clearAll();
	}
	
}
