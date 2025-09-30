package facultyTest.copy;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MembershipofProfessionalSocietiesTrainingTest {
    
    // Helper method for entering text safely
    private static void enterText(WebDriver driver, By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(text);
    }
    
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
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

            
           driver.findElement(By.xpath("//button[@id='add_membership']")).click();
            
            // Section 9: Membership of Professional Societies (Initial row)
         // Section 9: Membership of Professional Societies (Initial row)
            enterText(driver, By.xpath("//input[@name='mname[]']"), "IEEE Computer");
            enterText(driver, By.xpath("//input[@name='mstatus[]']"), "Lifetime Member");
            
         // Check if the text field is blank, then click the cross symbol
            if (driver.findElement(By.xpath("//input[@id='mname1']")).getAttribute("value").isEmpty()) {
                driver.findElement(By.xpath("//button[normalize-space()='x']")).click();
            }

           
            
            // Add more membership entries
            driver.findElement(By.id("add_membership")).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("mname2")));
            driver.findElement(By.id("mname2")).sendKeys("ACM Association");
            driver.findElement(By.id("mstatus2")).sendKeys("Annual Member");
            
            // Section 10: Professional Training - Add entry
            driver.findElement(By.id("add_more_prog_trg")).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("trg1")));
            driver.findElement(By.id("trg1")).sendKeys("Machine Learning Workshop");
            driver.findElement(By.id("porg1")).sendKeys("Stanford University");
            driver.findElement(By.id("pyear1")).sendKeys("2023");
            driver.findElement(By.id("pduration1")).sendKeys("3 months");
            
            // Add second training entry
            driver.findElement(By.id("add_more_prog_trg")).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("trg2")));
            driver.findElement(By.id("trg2")).sendKeys("Data Science Certification");
            driver.findElement(By.id("porg2")).sendKeys("MIT");
            driver.findElement(By.id("pyear2")).sendKeys("2022");
            driver.findElement(By.id("pduration2")).sendKeys("6 months");
            
          
            
            
            
            
            
            
            
            
            
            
            
            
            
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
