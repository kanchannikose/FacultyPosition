package facultyTest.copy;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ResearchSupervision {

    // Helper method for entering text with explicit wait
    private static void enterText(WebDriver driver, By locator, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
    
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        
        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            // Step 1: Open URL
            driver.get("http://10.206.3.221/test_cleaned_db");

            // Step 2: Click on login button
            driver.findElement(By.xpath("//a[normalize-space()='Login Here']")).click();

            // Step 3: Enter email-id
            enterText(driver, By.xpath("//input[@placeholder='Your email']"), "gotewi6865@kwifa.com");

            // Step 4: Enter password
            enterText(driver, By.xpath("//input[@placeholder='Enter your password']"), "1234");

            // Step 5: Click on login button
            driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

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
        //  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='add_thesis']"))).click();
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
        //  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='add_pg_thesis']"))).click();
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
        //   wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='add_ug_thesis']"))).click();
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
            // Uncomment to close browser
            // driver.quit();
            System.out.println("=== Test Execution Completed ===");
        }
    }
}

