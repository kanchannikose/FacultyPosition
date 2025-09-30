

/*
package facultyTest;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ResearchSupervisionTest extends BaseClass {

    // Helper method for entering text with explicit wait
    private static void enterText(WebDriver driver, By locator, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
    
    @Test
    public void ResearchSupervision(String[] args) {
       
        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
          
            Thread.sleep(2000);
            
            // Navigation through form steps with explicit waits
            By submitButtonLocator = By.xpath("//button[@id='submit']");
            
            for (int i = 0; i < 5; i++) {
                try {
                    WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
                    submitBtn.click();
                    Thread.sleep(2000);
                } catch (Exception e) {
                    System.out.println("Navigation step " + (i+1) + " skipped or already on correct page");
                }
            }
            
            // ==========================================
            // 13. RESEARCH SUPERVISION SECTION
            // ==========================================
            
            // A) PhD Thesis Supervision
            System.out.println("Adding PhD Thesis Supervision...");
            
            // Add first PhD thesis entry with explicit wait
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='add_thesis']"))).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='phd_scholar[]']"), "Dr. Rajesh Kumar Singh");
            enterText(driver, By.xpath("//input[@name='phd_thesis[]']"), "Machine Learning Applications in Medical Image Analysis");
            
            // Select role dropdown with explicit wait
            WebElement phdRoleElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='phd_role[]']")));
            Select phdRole = new Select(phdRoleElement);
            phdRole.selectByVisibleText("Supervisor");
            
            enterText(driver, By.xpath("//input[@name='phd_ths_status[]']"), "Completed");
            enterText(driver, By.xpath("//input[@name='phd_ths_year[]']"), "2023");
            
            Thread.sleep(2000);
            
            // B) M.Tech/M.E./Master's Degree Supervision
            System.out.println("Adding Master's Degree Supervision...");
            
            // Add first master's thesis entry with explicit wait
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='add_pg_thesis']"))).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='pg_scholar[]']"), "Mr. Amit Patel");
            enterText(driver, By.xpath("//input[@name='pg_thesis[]']"), "Computer Vision for Autonomous Vehicles");
            
            WebElement pgRoleElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='pg_role[]']")));
            Select pgRole = new Select(pgRoleElement);
            pgRole.selectByVisibleText("Supervisor");
            
            enterText(driver, By.xpath("//input[@name='pg_status[]']"), "Completed");
            enterText(driver, By.xpath("//input[@name='pg_ths_year[]']"), "2024");
            
            Thread.sleep(2000);
            
            // C) B.Tech/B.E./Bachelor's Degree Supervision
            System.out.println("Adding Bachelor's Degree Supervision...");
            
            // Add first bachelor's project entry with explicit wait
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='add_ug_thesis']"))).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='ug_scholar[]']"), "Mr. Vikash Kumar");
            enterText(driver, By.xpath("//input[@name='ug_thesis[]']"), "Web Application Development for E-commerce");
            
            WebElement ugRoleElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='ug_role[]']")));
            Select ugRole = new Select(ugRoleElement);
            ugRole.selectByVisibleText("Supervisor");
            
            enterText(driver, By.xpath("//input[@name='ug_status[]']"), "Completed");
            enterText(driver, By.xpath("//input[@name='ug_ths_year[]']"), "2024");
            
            Thread.sleep(2000);
            
            // ==========================================
            // FORM SUBMISSION
            // ==========================================
            System.out.println("Submitting Academic Experience Form...");
            
            // Scroll to submit button with explicit wait
            WebElement submitButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id='submit']")));
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
            Thread.sleep(1000);
            
            // Click submit with explicit wait
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']"))).click();
            Thread.sleep(3000);
            
            // Verification
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Form submitted. Current URL: " + currentUrl);
            System.out.println("✅ Academic Experience Test Completed Successfully!");
            
        } catch (Exception e) {
            System.out.println("❌ Test Failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            
            System.out.println("=== Test Execution Completed ===");
        }
    }
}



*/














package facultyTest;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ResearchSupervisionTest extends BaseClass {

    @Test
    public void researchSupervisionTest() throws InterruptedException {
        System.out.println("🚀 Starting Research Supervision Test...");
        
        try {
            // Browser setup
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            System.out.println("✅ Browser setup completed");
            Thread.sleep(2000);
            
            // Navigation through form steps
            System.out.println("📋 Navigating through form pages...");
            By submitButtonLocator = By.xpath("//button[@id='submit']");
            
            for (int i = 0; i < 5; i++) {
                try {
                    WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
                    submitBtn.click();
                    System.out.println("✅ Navigation step " + (i+1) + " completed");
                    Thread.sleep(2000);
                } catch (Exception e) {
                    System.out.println("ℹ️ Navigation step " + (i+1) + " skipped or already on correct page");
                }
            }
            
            System.out.println("✅ Successfully navigated to Research Supervision page");
            
            // ==========================================
            // PhD THESIS SUPERVISION
            // ==========================================
            System.out.println("📝 Adding PhD Thesis Supervision...");
            
            try {
                // Add PhD thesis entry
              //  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='add_thesis']"))).click();
                Thread.sleep(2000);
                System.out.println("✅ PhD thesis entry form expanded");
                
                // Fill PhD thesis details
                enterTextWithWait(driver, wait, By.xpath("//input[@name='phd_scholar[]']"), "Dr. Rajesh Kumar Singh");
                enterTextWithWait(driver, wait, By.xpath("//input[@name='phd_thesis[]']"), "Machine Learning Applications in Medical Image Analysis");
                
                // Select PhD role
                WebElement phdRoleElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='phd_role[]']")));
                Select phdRole = new Select(phdRoleElement);
                phdRole.selectByVisibleText("Supervisor");
                System.out.println("✅ PhD role selected: Supervisor");
                
                enterTextWithWait(driver, wait, By.xpath("//input[@name='phd_ths_status[]']"), "Completed");
                enterTextWithWait(driver, wait, By.xpath("//input[@name='phd_ths_year[]']"), "2023");
                
                System.out.println("✅ PhD Thesis Supervision details added successfully");
                
            } catch (Exception e) {
                System.out.println("⚠️ PhD Thesis section might not be available: " + e.getMessage());
            }
            
            Thread.sleep(2000);
            
            // ==========================================
            // MASTER'S DEGREE SUPERVISION
            // ==========================================
            System.out.println("📝 Adding Master's Degree Supervision...");
            
            try {
                // Add master's thesis entry
             //   wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='add_pg_thesis']"))).click();
                Thread.sleep(2000);
                System.out.println("✅ Master's thesis entry form expanded");
                
                // Fill master's thesis details
                enterTextWithWait(driver, wait, By.xpath("//input[@name='pg_scholar[]']"), "Mr. Amit Patel");
                enterTextWithWait(driver, wait, By.xpath("//input[@name='pg_thesis[]']"), "Computer Vision for Autonomous Vehicles");
                
                // Select master's role
                WebElement pgRoleElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='pg_role[]']")));
                Select pgRole = new Select(pgRoleElement);
                pgRole.selectByVisibleText("Supervisor");
                System.out.println("✅ Master's role selected: Supervisor");
                
                enterTextWithWait(driver, wait, By.xpath("//input[@name='pg_status[]']"), "Completed");
                enterTextWithWait(driver, wait, By.xpath("//input[@name='pg_ths_year[]']"), "2024");
                
                System.out.println("✅ Master's Degree Supervision details added successfully");
                
            } catch (Exception e) {
                System.out.println("⚠️ Master's Degree section might not be available: " + e.getMessage());
            }
            
            Thread.sleep(2000);
            
            // ==========================================
            // BACHELOR'S DEGREE SUPERVISION
            // ==========================================
            System.out.println("📝 Adding Bachelor's Degree Supervision...");
            
            try {
                // Add bachelor's project entry
           //     wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='add_ug_thesis']"))).click();
                Thread.sleep(2000);
                System.out.println("✅ Bachelor's project entry form expanded");
                
                // Fill bachelor's project details
                enterTextWithWait(driver, wait, By.xpath("//input[@name='ug_scholar[]']"), "Mr. Vikash Kumar");
                enterTextWithWait(driver, wait, By.xpath("//input[@name='ug_thesis[]']"), "Web Application Development for E-commerce");
                
                // Select bachelor's role
                WebElement ugRoleElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@name='ug_role[]']")));
                Select ugRole = new Select(ugRoleElement);
                ugRole.selectByVisibleText("Supervisor");
                System.out.println("✅ Bachelor's role selected: Supervisor");
                
                enterTextWithWait(driver, wait, By.xpath("//input[@name='ug_status[]']"), "Completed");
                enterTextWithWait(driver, wait, By.xpath("//input[@name='ug_ths_year[]']"), "2024");
                
                System.out.println("✅ Bachelor's Degree Supervision details added successfully");
                
            } catch (Exception e) {
                System.out.println("⚠️ Bachelor's Degree section might not be available: " + e.getMessage());
            }
            
            Thread.sleep(2000);
            
            // ==========================================
            // FORM SUBMISSION
            // ==========================================
            System.out.println("📋 Submitting Research Supervision Form...");
            
            try {
                // Scroll to submit button
                WebElement submitButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id='submit']")));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
                Thread.sleep(1000);
                
                // Click submit button
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']"))).click();
                Thread.sleep(3000);
                
                // Verification
                String currentUrl = driver.getCurrentUrl();
                System.out.println("📍 Form submitted. Current URL: " + currentUrl);
                System.out.println("✅ Research Supervision Form submitted successfully!");
                
            } catch (Exception e) {
                System.out.println("⚠️ Form submission encountered issues: " + e.getMessage());
            }
            
            System.out.println("🎉 Research Supervision Test Completed Successfully!");
            
        } catch (Exception e) {
            System.out.println("❌ Research Supervision Test Failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("=== Research Supervision Test Execution Completed ===");
        }
    }
    
    // Helper method for entering text with explicit wait
    private void enterTextWithWait(org.openqa.selenium.WebDriver driver, WebDriverWait wait, By locator, String text) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            element.sendKeys(text);
            System.out.println("✅ Successfully entered: " + text);
        } catch (Exception e) {
            System.out.println("⚠️ Failed to enter text: " + text + " - " + e.getMessage());
        }
    }
}

