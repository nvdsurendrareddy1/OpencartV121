package testBase;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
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
/*Your Framework Level Now

After this fix your framework becomes:

✅ Parallel safe
✅ Selenium Grid compatible
✅ Allure + Extent compatible
✅ Log4j thread safe
✅ Enterprise scalable

This is 7+ years level design. */

public class BaseClass2 {
	//public static WebDriver driver;
	public Logger logger;
	public Properties p;
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	public static WebDriver getDriver() {
	    return driver.get();
	}

	public static void setDriver(WebDriver driverInstance) {
	    driver.set(driverInstance);
	}

	
	@BeforeClass(groups= {"Sanity", "Regression", "Master"})
	@Parameters({"os", "browser"})
	public void setup(String os, String br) throws IOException 
	{
	    // Load config file (Classpath Safe)
	    p = new Properties();
	    p.load(getClass().getClassLoader()
	            .getResourceAsStream("config.properties"));

	    logger = LogManager.getLogger(this.getClass());

	    String executionEnv = p.getProperty("execution_env");

	    if (executionEnv == null) {
	        throw new RuntimeException(
	                "execution_env not defined in config.properties");
	    }

	 /*   if ("remote".equalsIgnoreCase(executionEnv)) {

	        ChromeOptions options = new ChromeOptions();

	        if ("Windows".equalsIgnoreCase(os)) {
	            options.setPlatformName("Windows 11");
	        } else if ("mac".equalsIgnoreCase(os)) {
	            options.setPlatformName("macOS");
	        } else {
	            throw new RuntimeException("Invalid OS parameter");
	        }

	        String gridUrl = p.getProperty("grid_url");

	        if (gridUrl == null) {
	            throw new RuntimeException("grid_url not defined in config.properties");
	        }

	        driver = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);

	    } 
	    else if ("local".equalsIgnoreCase(executionEnv)) {

	        ChromeOptions options = new ChromeOptions();
	        //EdgeOptions options1 = new EdgeOptions();

	        switch (br.toLowerCase()) {
	            case "chrome":
	                driver = new ChromeDriver(options);
	                break;
	            case "firefox":
	                driver = new FirefoxDriver();
	                break;
	            case "edge":
	            	//options1.addArguments("--headless=new");
	                driver = new EdgeDriver();
	                break;
	            default:
	                throw new RuntimeException("Invalid Browser Name");
	        }
	    } 
	    else {
	        throw new RuntimeException(
	                "Invalid execution_env value in config.properties");
	    }

	    driver.manage().deleteAllCookies();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get(p.getProperty("appURL"));
	    driver.manage().window().maximize();*/
	    
	    
	    WebDriver driverInstance = null;

	    if ("remote".equalsIgnoreCase(executionEnv)) {

	        ChromeOptions options = new ChromeOptions();

	        if ("Windows".equalsIgnoreCase(os)) {
	            options.setPlatformName("Windows 11");
	        } else if ("mac".equalsIgnoreCase(os)) {
	            options.setPlatformName("macOS");
	        }  else if ("linux".equalsIgnoreCase(os)) {
	            options.setPlatformName("linux");
	        }


	        String gridUrl = p.getProperty("grid_url");
	        driverInstance = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);

	    } 
	    else if ("local".equalsIgnoreCase(executionEnv)) {

	        ChromeOptions options = new ChromeOptions();

	        switch (br.toLowerCase()) {
	            case "chrome":
	                driverInstance = new ChromeDriver(options);
	                break;
	            case "firefox":
	                driverInstance = new FirefoxDriver();
	                break;
	            case "edge":
	                driverInstance = new EdgeDriver();
	                break;
	            default:
	                throw new RuntimeException("Invalid Browser Name");
	        }
	    }
	    else {
	        throw new RuntimeException("Invalid execution_env value");
	    }

	    // 🔥 IMPORTANT
	    setDriver(driverInstance);

	    getDriver().manage().deleteAllCookies();
	    getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    getDriver().get(p.getProperty("appURL"));
	    getDriver().manage().window().maximize();

	    
	    String className = this.getClass().getSimpleName();
		String timeStamp = LocalDateTime.now()
		        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
		String logFileName = className + "_" + timeStamp;

		ThreadContext.put("testName", logFileName);
	}
	
	@AfterClass(groups= {"Sanity", "Regression", "Master"})
	public void tearDown() {
		if(getDriver() != null) {
		    getDriver().quit();
		    driver.remove();   /* VERY IMPORTANT in parallel Memory leak happens
ThreadLocal keeps stale driver
Parallel tests randomly fail
Senior automation engineers ALWAYS remove ThreadLocal.*/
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
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) getDriver();
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);
		
		//sourceFile.renameTo(targetFile);
		FileUtils.copyFile(sourceFile, targetFile);
		
		return targetFilePath;
	}
	


}
