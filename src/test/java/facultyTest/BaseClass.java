/*

package facultyTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    public static String baseUrl = "http://10.206.3.221/test_cleaned_db";
    public static String emailId = "ankita11nikose@gmail.com";
    public static String password = "anki";
    public static WebDriver driver;
   
    
    public static Logger logger;
  
    @BeforeClass
    public void setUp() throws InterruptedException
    {
    	
              WebDriverManager.chromedriver().setup();
              driver = new ChromeDriver();
     
    	
    	/*
    	 WebDriverManager.firefoxdriver().setup();
         driver = new FirefoxDriver();
         
         */
    	
    
        /*      // Configure driver settings
              WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
              driver.manage().window().maximize();
              
              logger = Logger.getLogger("FacultyPosition");
              PropertyConfigurator.configure("log4j2.properties");
              
              System.out.println("Starting automation test...");
              
              System.out.println("✅ Browser setup completed");
              driver.get(baseUrl);
              
              // Step 1: URL is already opened in BaseClass setUp()
           //   System.out.println("✅ Step 1: URL opened successfully");

              // Step 2: Click on login button
              WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Login Here']")));
              loginButton.click();
              System.out.println("✅ Step 2: Login button clicked");

              // Step 3: Enter email-id
              WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Your email']")));
              emailInput.clear();
              emailInput.sendKeys(emailId);
              System.out.println("✅ Step 3: Email entered: " + emailId);

              // Step 4: Enter password
              WebElement passwordInput = driver.findElement(By.xpath("//input[@placeholder='Enter your password']"));
              passwordInput.clear();
              passwordInput.sendKeys(password);
              System.out.println("✅ Step 4: Password entered");
            
              // Wait for page to load
              Thread.sleep(3000);
              
              // Step 5: Click on login button
              WebElement submitLogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));
              submitLogin.click();
              System.out.println("✅ Step 5: Login submitted");

              // Wait for page to load after login
              Thread.sleep(3000);
    }
    
                
    /*
    @Parameters("browser")
    @BeforeClass
    public void setUp(String br) {
        System.out.println("Starting browser setup...");
        
        if (br.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (br.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else if (br.equals("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Browser not supported: " + br);
        }
        
        
       
      
    }
    */
    /*
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully");
        }
    }

*/

    /*
    
    public static String captureSceenshot(String fileName) throws IOException
	  {
		  TakesScreenshot ts= (TakesScreenshot) driver;
		  File src=ts.getScreenshotAs(OutputType.FILE);
		  File trg=new File("./screenshots/"+fileName+".png");
		  FileUtils.copyFile(src, trg);
		  
		  System.out.println("screenshot saved successfully");
		  return trg.getAbsolutePath();
		
		
	  }
}


*/
























/*



package facultyTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

// Updated imports for Log4j 2
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    public static String baseUrl = "http://10.206.3.221/test_cleaned_db";
    public static String emailId = "ankita11nikose@gmail.com";
    public static String password = "anki";
    public static WebDriver driver;
   
    // Updated logger declaration for Log4j 2
    public static Logger logger = LogManager.getLogger("FacultyPosition");
  
    @BeforeClass
    public void setUp() throws InterruptedException {
        
        logger.info("=== Starting Faculty Test Automation ===");
        logger.info("Base URL: " + baseUrl);
        logger.info("Email ID: " + emailId);
        
        try {
            // Browser setup
            logger.info("Setting up Chrome browser...");
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            logger.info("Chrome driver initialized successfully");
            
            // Configure driver settings
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            driver.manage().window().maximize();
            logger.info("Browser window maximized");
            
            logger.info("Starting automation test...");
            
            // Navigate to base URL
            driver.get(baseUrl);
            logger.info("Navigated to URL: " + baseUrl);
            
            // Step 1: Click on login button
            logger.info("Step 1: Looking for login button...");
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Login Here']")));
            loginButton.click();
            logger.info("✅ Step 1: Login button clicked successfully");

            // Step 2: Enter email-id
            logger.info("Step 2: Entering email credentials...");
            WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Your email']")));
            emailInput.clear();
            emailInput.sendKeys(emailId);
            logger.info("✅ Step 2: Email entered: " + emailId);

            // Step 3: Enter password
            logger.info("Step 3: Entering password...");
            WebElement passwordInput = driver.findElement(By.xpath("//input[@placeholder='Enter your password']"));
            passwordInput.clear();
            passwordInput.sendKeys(password);
            logger.info("✅ Step 3: Password entered successfully");
            
            // Wait for page to load
            Thread.sleep(3000);
            logger.debug("Waited 3 seconds for page load");
            
            // Step 4: Click on login button
            logger.info("Step 4: Submitting login form...");
            WebElement submitLogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));
            submitLogin.click();
            logger.info("✅ Step 4: Login form submitted successfully");

            // Wait for page to load after login
            Thread.sleep(3000);
            logger.info("Login process completed successfully");
            logger.info("=== Browser Setup and Login Completed ===");
            
        } catch (Exception e) {
            logger.error("Error during setup: " + e.getMessage(), e);
            throw e;
        }
    }
    
    @AfterClass
    public void tearDown() {
        logger.info("=== Starting Test Cleanup ===");
        if (driver != null) {
            driver.quit();
            logger.info("Browser closed successfully");
        }
        logger.info("=== Test Cleanup Completed ===");
    }
    
    public static String captureScreenshot(String fileName) throws IOException {
        logger.info("Capturing screenshot: " + fileName);
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            File trg = new File("./screenshots/" + fileName + ".png");
            FileUtils.copyFile(src, trg);
            
            logger.info("Screenshot saved successfully: " + trg.getAbsolutePath());
            return trg.getAbsolutePath();
            
        } catch (IOException e) {
            logger.error("Failed to capture screenshot: " + e.getMessage(), e);
            throw e;
        }
    }
}


*/








package facultyTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(BaseClass.class)
public class BaseClass implements ITestListener {

    public static String baseUrl = "http://10.206.3.221/test_cleaned_db";
    public static String emailId = "ankita11nikose@gmail.com";
    public static String password = "anki";
    public static WebDriver driver;
    public static Logger logger = LogManager.getLogger("FacultyPosition");
  
    @BeforeClass
    public void setUp() throws InterruptedException {
        logger.info("Starting Faculty Test Automation");
        
        try {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            
            driver.get(baseUrl);
            logger.info("Navigated to URL: " + baseUrl);
            
            // Login process
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Login Here']")));
            loginButton.click();

            WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Your email']")));
            emailInput.clear();
            emailInput.sendKeys(emailId);

            WebElement passwordInput = driver.findElement(By.xpath("//input[@placeholder='Enter your password']"));
            passwordInput.clear();
            passwordInput.sendKeys(password);
            
            Thread.sleep(3000);
            
            WebElement submitLogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));
            submitLogin.click();
            
            Thread.sleep(3000);
            logger.info("Login completed successfully");
            
        } catch (Exception e) {
            logger.error("Setup failed: " + e.getMessage());
            captureFailureScreenshot("SetupFailure");
            throw e;
        }
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            logger.info("Browser closed");
        }
    }
    
    // Automatic screenshot on test failure
    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.error("TEST FAILED: " + testName);
        
        String screenshotPath = captureFailureScreenshot(testName + "_Failed");
        if (screenshotPath != null) {
            logger.info("Screenshot captured: " + screenshotPath);
        }
    }
    
    // Capture screenshot for failed tests
    public static String captureFailureScreenshot(String testName) {
        if (driver == null) return null;
        
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String fileName = testName + "_" + timestamp;
            
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            File trg = new File("./screenshots/failures/" + fileName + ".png");
            
            trg.getParentFile().mkdirs();
            FileUtils.copyFile(src, trg);
            
            return trg.getAbsolutePath();
            
        } catch (Exception e) {
            logger.error("Screenshot capture failed: " + e.getMessage());
            return null;
        }
    }
    
    // Regular screenshot method
    public static String captureScreenshot(String fileName) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File trg = new File("./screenshots/" + fileName + ".png");
        
        trg.getParentFile().mkdirs();
        FileUtils.copyFile(src, trg);
        
        logger.info("Screenshot saved: " + trg.getAbsolutePath());
        return trg.getAbsolutePath();
    }
}




























