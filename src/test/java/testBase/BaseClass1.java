package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.text.RandomStringGenerator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass1 {
	
public static WebDriver driver;
public Logger logger;
public Properties p;
	
	@BeforeClass(groups= {"Sanity", "Regression", "Master"})
	@Parameters({"os", "browser"})
	public void setup(String os, String br) throws IOException {
		
		//Loading config.properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		
		logger = LogManager.getLogger(this.getClass());
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
		//if("remote".equalsIgnoreCase(p.getProperty("execution_env"))) {
			//DesiredCapabilities capabilities = new DesiredCapabilities();
			
			ChromeOptions options = new ChromeOptions();
			
			if(os.equalsIgnoreCase("Windows")) {
				options.setPlatformName("Windows 11");
			} else if(os.equalsIgnoreCase("mac")) {
				options.setPlatformName("MAC");
			} else 
			{
				System.out.println("No Matching OS");
				return;
			}
			
			switch(br.toLowerCase())
			{
			case "chrome": options.setCapability("chrome", "Chrome"); break;
			case "edge": options.setCapability("edge", "MicrosoftEdge"); break;
			default: System.out.println("No Matching Browser"); return;
			}
			
			String gridUrl = p.getProperty("grid_url");
			driver = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
		}
		
		ChromeOptions options = new ChromeOptions();
		
		// Disable notifications
				Map<String, Object> prefs = new HashMap<>();
				prefs.put("profile.default_content_setting_values.notifications", 2);
				prefs.put("credentials_enable_service", false);
				prefs.put("profile.password_manager_enabled", false);

				options.setExperimentalOption("prefs", prefs);

				// Disable info bar
				options.addArguments("--disable-infobars");

				// Ignore SSL errors
				options.setAcceptInsecureCerts(true);
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
		switch(br.toLowerCase())
		{
		case "chrome" : driver = new ChromeDriver(options); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		default : System.out.println("Invalid Browser Name...."); return;
		}
	}	
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
		
		String className = this.getClass().getSimpleName();
		String timeStamp = LocalDateTime.now()
		        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
		String logFileName = className + "_" + timeStamp;

		ThreadContext.put("testName", logFileName);

	}
	
	@AfterClass(groups= {"Sanity", "Regression", "Master"})
	public void tearDown() {
		if(driver !=null) {
			driver.quit();	
		}
	
	}
	
	public String randomString() {
		RandomStringGenerator generator = new RandomStringGenerator.Builder()
		        .withinRange('a', 'z').get();
		return (generator.generate(5));
	}

	public String randomNumeric() {
		RandomStringGenerator generator = new RandomStringGenerator.Builder()
		        .withinRange('0', '9').get();
		return (generator.generate(10));
	}
	
	public String randomAlphaNumeric() {
		RandomStringGenerator generator = new RandomStringGenerator.Builder()
		        .withinRange('a', 'z').get();
		RandomStringGenerator generator1 = new RandomStringGenerator.Builder()
		        .withinRange('0', '9').get();
		return (generator.generate(4)+generator1.generate(4));
	}
	
	/*@BeforeMethod
	public void setTestName(Method method) {
	    ThreadContext.put("testName", method.getName());
	}

	@BeforeMethod
	public void setClassName(Class<?> className) {
	    ThreadContext.put("testName", className.getName());
	}*/
	
/*	@BeforeMethod(alwaysRun = true)
    public void setTestName(Method method) {
        String testName = method.getName() + "_" + System.currentTimeMillis();
        ThreadContext.put("testName", testName);
    }

    @AfterMethod(alwaysRun = true)
    public void clearContext() {
        ThreadContext.clearAll();
    }*/
	
	/* @BeforeMethod(alwaysRun = true)
	    public void setClassName(Method method) {

	        String className = method.getDeclaringClass().getSimpleName();

	        // Optional: add timestamp to avoid overwrite
	        String logFileName = className + "_" + System.currentTimeMillis();

	        ThreadContext.put("testName", logFileName);
	    }
	 @AfterMethod(alwaysRun = true)
	    public void clearContext() {
	        ThreadContext.clearAll();
	    }*/
	
	@AfterClass(alwaysRun = true)
	public void clearContext() {
	    ThreadContext.clearAll();
	}
	
	public String captureScreen(String tname) throws IOException {
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);
		
		//sourceFile.renameTo(targetFile);
		FileUtils.copyFile(sourceFile, targetFile);
		
		return targetFilePath;
	}
	
}
