
/*

package com.test.reports;

import java.time.Duration;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import facultyTest.BaseClass;
import io.github.bonigarcia.wdm.WebDriverManager;



//--------------------------->INCOMPLETE<---------------------------------------------

public class GenerateBasicExtentReport extends BaseClass {
    
    private WebDriver driver;
    private ExtentReports extent;
    private ExtentTest test;
    private ExtentSparkReporter sparkReporter;
    private WebDriverWait wait;
    
    @BeforeClass
    public void setupExtentReport() {
        // Create reports directory if it doesn't exist
        File reportsDir = new File("extent-reports");
        if (!reportsDir.exists()) {
            reportsDir.mkdirs();
        }
        
        // Initialize Extent Report
        sparkReporter = new ExtentSparkReporter("extent-reports/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        
        // Configure report appearance
        sparkReporter.config().setDocumentTitle("Faculty Position Test Report");
        sparkReporter.config().setReportName("Final Declaration Test Results");
        sparkReporter.config().setTheme(Theme.DARK);
        
        // Add system information
        extent.setSystemInfo("Operating System", System.getProperty("os.name"));
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("Base URL", baseUrl);
        extent.setSystemInfo("Test Environment", "QA");
        
        System.out.println("📊 ExtentReports initialized successfully");
    }
    
    @BeforeMethod
    public void setupDriver() {
        // Setup WebDriver
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        System.out.println("🚀 WebDriver setup completed");
    }
    
    
    
    
    
    @Test(priority = 2, description = "Faculty Login and Final Declaration Test")
    public void testFacultyLoginAndDeclaration() {
        // Create test instance
        test = extent.createTest("Faculty Login and Declaration Test", 
                                "Complete test flow for faculty login and final declaration submission");
        
        test.assignCategory("Functional Test");
        test.assignAuthor("Test Automation Team");
        
        try {
            // Step 1: Open URL
            test.log(Status.INFO, "🌐 Opening base URL: " + baseUrl);
            driver.get(baseUrl);
            test.log(Status.PASS, "✅ Step 1: URL opened successfully");
            captureScreenshot("URL_Opened");

            // Step 2: Click login button
            test.log(Status.INFO, "🔍 Locating and clicking login button");
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Login Here']")));
            loginButton.click();
            test.log(Status.PASS, "✅ Step 2: Login button clicked successfully");
            captureScreenshot("Login_Button_Clicked");

            // Step 3: Enter email
            test.log(Status.INFO, "📧 Entering email credentials: " + emailId);
            WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Your email']")));
            emailInput.clear();
            emailInput.sendKeys(emailId);
            test.log(Status.PASS, "✅ Step 3: Email entered successfully");

            // Step 4: Enter password
            test.log(Status.INFO, "🔐 Entering password credentials");
            WebElement passwordInput = driver.findElement(
                By.xpath("//input[@placeholder='Enter your password']"));
            passwordInput.clear();
            passwordInput.sendKeys(password);
            test.log(Status.PASS, "✅ Step 4: Password entered successfully");

            // Step 5: Click login
            test.log(Status.INFO, "🚪 Attempting to login");
            driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
            Thread.sleep(3000); // Wait for login to process
            test.log(Status.PASS, "✅ Step 5: Login completed successfully");
            captureScreenshot("Login_Successful");
            
            // Navigation through form pages
            test.log(Status.INFO, "🔄 Starting navigation through form pages");
            By submitButtonLocator = By.xpath("//button[@id='submit']");
            int successfulNavigations = 0;
            
            for (int i = 0; i < 9; i++) {
                try {
                    WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
                    submitBtn.click();
                    Thread.sleep(2000);
                    successfulNavigations++;
                    test.log(Status.PASS, "✅ Navigation step " + (i+1) + " completed successfully");
                } catch (Exception e) {
                    test.log(Status.INFO, "ℹ️ Navigation step " + (i+1) + " - Reached final page or button not available");
                    break;
                }
            }
            
            test.log(Status.INFO, "📊 Total successful navigations: " + successfulNavigations);
            captureScreenshot("Final_Page_Reached");
            
            // Test final page elements
            test.log(Status.INFO, "🔍 Testing final page elements");
            testElementWithReporting("ci_csrf_token", "CSRF Token");
            testElementWithReporting("my_state", "Declaration Text");
            testElementWithReporting("decl_status", "Checkbox");
            
            // Test checkbox interaction
            test.log(Status.INFO, "☑️ Testing checkbox interaction");
            try {
                WebElement checkbox = driver.findElement(By.name("decl_status"));
                boolean initialState = checkbox.isSelected();
                test.log(Status.INFO, "📋 Checkbox initial state: " + initialState);
                
                checkbox.click();
                boolean afterClickState = checkbox.isSelected();
                test.log(Status.INFO, "📋 Checkbox state after click: " + afterClickState);
                
                String checkboxValue = checkbox.getAttribute("value");
                test.log(Status.INFO, "📋 Checkbox value: " + checkboxValue);
                test.log(Status.PASS, "✅ Checkbox interaction completed successfully");
                
            } catch (Exception e) {
                test.log(Status.FAIL, "❌ Checkbox interaction failed: " + e.getMessage());
            }
            
            // Save and preview
            test.log(Status.INFO, "💾 Clicking Save & Preview button");
            driver.findElement(By.xpath("//button[.='SAVE & PREVIEW']")).click();
            Thread.sleep(2000);
            test.log(Status.PASS, "✅ Save & Preview button clicked successfully");
            captureScreenshot("Save_Preview_Clicked");
            
            // Scroll and navigate back
            test.log(Status.INFO, "📜 Performing page scroll operation");
            Actions act = new Actions(driver);
            act.sendKeys(Keys.PAGE_DOWN).perform();
            Thread.sleep(2000);
            
            test.log(Status.INFO, "⬅️ Navigating back to previous page");
            driver.findElement(By.xpath("//button[normalize-space()='Back']")).click();
            Thread.sleep(2000);
            test.log(Status.PASS, "✅ Navigation back completed successfully");
            captureScreenshot("Navigated_Back");
            
            test.log(Status.PASS, "🎉 All test steps completed successfully!");
            
        } catch (Exception e) {
            test.log(Status.FAIL, "❌ Test execution failed with error: " + e.getMessage());
            test.log(Status.FAIL, "📋 Stack trace: " + e.toString());
            captureScreenshotOnFailure();
            Assert.fail("Test execution failed: " + e.getMessage());
        }
    }

    // Enhanced method to test elements with ExtentReports logging
    private void testElementWithReporting(String elementName, String description) {
        try {
            WebElement element = driver.findElement(By.name(elementName));
            boolean isDisplayed = element.isDisplayed();
            boolean isEnabled = element.isEnabled();
            
            if (isDisplayed && isEnabled) {
                test.log(Status.PASS, "✅ " + description + " found and is fully functional");
                test.log(Status.INFO, "📋 Element details - Displayed: " + isDisplayed + ", Enabled: " + isEnabled);
            } else if (isDisplayed) {
                test.log(Status.WARNING, "⚠️ " + description + " found but is disabled");
            } else {
                test.log(Status.WARNING, "⚠️ " + description + " found but not visible");
            }
            
        } catch (Exception e) {
            test.log(Status.FAIL, "❌ " + description + " not found: " + e.getMessage());
        }
    }

    
    // Method to capture screenshot on failure
    private void captureScreenshotOnFailure() {
        try {
            String screenshotPath = captureScreenshot("Failure_Screenshot");
            test.addScreenCaptureFromPath(screenshotPath, "Test Failure Screenshot");
        } catch (Exception e) {
            test.log(Status.WARNING, "⚠️ Could not capture failure screenshot");
        }
    }

    // Screenshot capture utility method
    private String captureScreenshot(String screenshotName) throws IOException {
        File screenshotDir = new File("extent-reports/screenshots");
        if (!screenshotDir.exists()) {
            screenshotDir.mkdirs();
        }
        
        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);
        String screenshotPath = "screenshots/" + screenshotName + "_" + System.currentTimeMillis() + ".png";
        File destFile = new File("extent-reports/" + screenshotPath);
        
        FileUtils.copyFile(sourceFile, destFile);
        return screenshotPath;
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            test.log(Status.INFO, "🔚 Closing browser and ending test session");
            driver.quit();
            System.out.println("🔚 WebDriver session ended");
        }
    }
    
    @AfterClass
    public void finishReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("📊 Extent Report generated successfully!");
            System.out.println("📂 Report location: " + new File("extent-reports/ExtentReport.html").getAbsolutePath());
            System.out.println("🌐 Open the report in your browser to view detailed results");
            
           
        }
    }
}





*/














































    
    
   
  

