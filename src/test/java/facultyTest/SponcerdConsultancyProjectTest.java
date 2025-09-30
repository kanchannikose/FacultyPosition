package facultyTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SponcerdConsultancyProjectTest extends BaseClass{
    
    // Helper method for entering text safely
    private static void enterText(WebDriver driver, By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(text);
    }
    
    @Test
    public void poncerdConsultancyProject() {
      
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            driver.get(baseUrl);
            System.out.println("✅ Step 1: URL opened successfully");

            // Step 2: Click on login button
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Login Here']")));
            loginButton.click();
            System.out.println("✅ Step 2: Login button clicked");

            // Step 3: Enter email-id
            WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Your email']")));
            emailInput.clear();
            emailInput.sendKeys(emailId);
            System.out.println("✅ Step 3: Email entered");

            // Step 4: Enter password
            WebElement passwordInput = driver.findElement(By.xpath("//input[@placeholder='Enter your password']"));
            passwordInput.clear();
            passwordInput.sendKeys(password);
            System.out.println("✅ Step 4: Password entered");

            // Step 5: Click on login button
            driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

            Thread.sleep(2000);

            // Step 6: Navigate through the form steps (assuming personal details is already filled)
            // If on personal details page, click Save & Next to go to Academic Details
            try {
                driver.findElement(By.xpath("//button[@id='submit']")).click();
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println("Navigation step skipped or already on Academic Details page");
            }

            try {
                driver.findElement(By.xpath("//button[@id='submit']")).click();
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println("Navigation step skipped or already on Educational Qualification page");
            }

            try {
                driver.findElement(By.xpath("//button[@id='submit']")).click();
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println("Navigation step skipped or already on Employment detail page");
            }
            
            try {
                driver.findElement(By.xpath("//button[@id='submit']")).click();
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println("Navigation step skipped or already on Summary of publication  detail page");
            }

            
           
            
            
            
            // Section 12A: Sponsored Projects - Add entry
            driver.findElement(By.id("add_more_s_proj")).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("agency1")));
            driver.findElement(By.id("agency1")).sendKeys("Department of Science & Technology");
            driver.findElement(By.id("stitle1")).sendKeys("AI in Healthcare Systems");
            driver.findElement(By.id("samount1")).sendKeys("5000000");
            driver.findElement(By.id("speriod1")).sendKeys("2022-2025");
            
            // Handle Role dropdown for sponsored projects
            Select roleSelect = new Select(driver.findElement(By.id("s_role1")));
            roleSelect.selectByValue("Principal Investigator");
            
            driver.findElement(By.id("s_status1")).sendKeys("On-going");
            
            // Add second sponsored project
            driver.findElement(By.id("add_more_s_proj")).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("agency2")));
            driver.findElement(By.id("agency2")).sendKeys("ISRO");
            driver.findElement(By.id("stitle2")).sendKeys("Satellite Image Processing");
            driver.findElement(By.id("samount2")).sendKeys("3000000");
            driver.findElement(By.id("speriod2")).sendKeys("2021-2023");
            
            Select roleSelect2 = new Select(driver.findElement(By.id("s_role2")));
            roleSelect2.selectByValue("Co-investigator");
            
            driver.findElement(By.id("s_status2")).sendKeys("Completed");
            
            // Section 12B: Consultancy Projects - Add entry
            driver.findElement(By.id("add_consultancy")).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("c_org1")));
            driver.findElement(By.id("c_org1")).sendKeys("Tech Solutions Pvt Ltd");
            driver.findElement(By.id("ctitle1")).sendKeys("Database Optimization Project");
            driver.findElement(By.id("camount1")).sendKeys("1500000");
            driver.findElement(By.id("cperiod1")).sendKeys("2023-2024");
            
            // Handle Role dropdown for consultancy
            Select consultancyRoleSelect = new Select(driver.findElement(By.id("c_role1")));
            consultancyRoleSelect.selectByValue("Principal Investigator");
            
            driver.findElement(By.id("c_status1")).sendKeys("On-going");
            
            // Submit the form
            driver.findElement(By.xpath("//button[@type='submit'][@name='submit']")).click();
            
            Thread.sleep(3000);
            System.out.println("Form filled and submitted successfully!");
        
            
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Test failed: " + e.getMessage());
        } 
        
        
    }
   
}
