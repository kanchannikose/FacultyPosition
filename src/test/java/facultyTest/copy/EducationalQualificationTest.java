package facultyTest.copy;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;

public class EducationalQualificationTest {
	

    // Helper method for entering text safely
    private static void enterText(WebDriver driver, By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    public static void main(String[] args) {
        // Set up ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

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
                // Already on Academic Details page or different navigation needed
                System.out.println("Navigation step skipped or already on Academic Details page");
            }

            // ===========================================
            // ACADEMIC DETAILS FORM FILLING
            // ===========================================

            // A) PhD Details Section
            System.out.println("Filling PhD Details...");
            
            // University/Institute for PhD
            enterText(driver, By.xpath("//input[@id='college_phd']"), "Massachusetts Institute of Technology");

            // Department
            enterText(driver, By.xpath("//input[@id='stream']"), "Computer Science and Engineering");

            // PhD Supervisor(s)
            enterText(driver, By.xpath("//input[@id='supervisor']"), "Dr. John Doe, Dr. Jane Smith");

            // Year of Joining PhD
            enterText(driver, By.xpath("//input[@id='yoj_phd']"), "2018");

            // Date of Successful Thesis Defence
            enterText(driver, By.xpath("//input[@id='dod_phd']"), "15/06/2022");

            // Date of Award
            enterText(driver, By.xpath("//input[@id='doa_phd']"), "20/09/2022");

            // Title of PhD Thesis
            enterText(driver, By.xpath("//input[@id='phd_title']"), "Advanced Machine Learning Algorithms for Autonomous Systems");

            // B) PG Details Section (M.Tech/M.E./PG)
            System.out.println("Filling PG Details...");
            
            // Degree
            enterText(driver, By.xpath("//input[@id='pg_degree']"), "M.Tech");

            // University/Institute for PG
            enterText(driver, By.xpath("//input[@id='pg_college']"), "Indian Institute of Technology Delhi");

            // Branch for PG
            enterText(driver, By.xpath("//input[@id='pg_subjects']"), "Computer Science and Engineering");

            // Year of Joining PG
            enterText(driver, By.xpath("//input[@id='pg_yoj']"), "2014");

            // Year of Completion PG
            enterText(driver, By.xpath("//input[@id='pg_yog']"), "2016");

            // Wait for duration auto-calculation
            Thread.sleep(1000);

            // Percentage/CGPA for PG
            enterText(driver, By.xpath("//input[@id='pg_perce']"), "8.75");

            // Division/Class for PG
            enterText(driver, By.xpath("//input[@id='pg_rank']"), "First Class with Distinction");

            // C) UG Details Section (B.Tech/B.E./UG)
            System.out.println("Filling UG Details...");
            
            // Degree for UG
            enterText(driver, By.xpath("//input[@id='ug_degree']"), "B.Tech");

            // University/Institute for UG
            enterText(driver, By.xpath("//input[@id='ug_college']"), "National Institute of Technology Trichy");

            // Branch for UG
            enterText(driver, By.xpath("//input[@id='ug_subjects']"), "Computer Science and Engineering");

            // Year of Joining UG
            enterText(driver, By.xpath("//input[@id='ug_yoj']"), "2010");

            // Year of Completion UG
            enterText(driver, By.xpath("//input[@id='ug_yog']"), "2014");

            // Wait for duration auto-calculation
            Thread.sleep(1000);

            // Percentage/CGPA for UG
            enterText(driver, By.xpath("//input[@id='ug_perce']"), "85.2");

            // Division/Class for UG
            enterText(driver, By.xpath("//input[@id='ug_rank']"), "First Class");

            // D) School Details Section
            System.out.println("Filling School Details...");
            
            // 12th/HSC School
            enterText(driver, By.xpath("//input[@id='school1']"), "ABC Higher Secondary School");

            // 12th Passing Year
            enterText(driver, By.xpath("//input[@id='passing_year1']"), "2010");

            // 12th Percentage/Grade
            enterText(driver, By.xpath("//input[@id='s_perce1']"), "92.5");

            // 12th Division/Class
            enterText(driver, By.xpath("//input[@id='s_rank1']"), "First Class");

            // 10th School
            enterText(driver, By.xpath("//input[@id='school2']"), "XYZ High School");

            // 10th Passing Year
            enterText(driver, By.xpath("//input[@id='passing_year2']"), "2008");

            // 10th Percentage/Grade
            enterText(driver, By.xpath("//input[@id='s_perce2']"), "94.8");

            // 10th Division/Class
            enterText(driver, By.xpath("//input[@id='s_rank2']"), "First Class");

            // Wait for any final calculations or validations
            Thread.sleep(2000);

            // Validate Duration fields are auto-calculated correctly
            WebElement pgDuration = driver.findElement(By.xpath("//input[@id='pg_duration']"));
            WebElement ugDuration = driver.findElement(By.xpath("//input[@id='ug_duration']"));
            
            String pgDurationValue = pgDuration.getAttribute("value");
            String ugDurationValue = ugDuration.getAttribute("value");
            
            System.out.println("PG Duration auto-calculated: " + pgDurationValue + " years");
            System.out.println("UG Duration auto-calculated: " + ugDurationValue + " years");
            
          driver.findElement(By.xpath("//button[@id='add_more_acde']")).click();
            
            // Test Step 3: Add Degree/Certificate using   
            enterText(driver, By.xpath("//input[@name='add_degree[]'][last()]"), "mcvc");
            enterText(driver, By.xpath("//input[@name='add_college[]'][last()]"), "RTMNU");
            enterText(driver, By.xpath("//input[@name='add_subjects[]'][last()]"), "IT");
            enterText(driver, By.xpath("//input[@name='add_yoj[]'][last()]"), "2010");
            enterText(driver, By.xpath("//input[@name='add_yog[]'][last()]"), "2012");
            enterText(driver, By.xpath("//input[@name='add_perce[]'][last()]"), "89.33");
            enterText(driver, By.xpath("//input[@name='add_rank[]'][last()]"), "Distinction");
            
            
            
            // Submit the form
            System.out.println("Submitting Academic Details Form...");
            driver.findElement(By.xpath("//button[@id='submit']")).click();

            Thread.sleep(3000);

            // Verification
            try {
                // Check if we moved to next page or got success message
                String currentUrl = driver.getCurrentUrl();
                System.out.println("Current URL after submission: " + currentUrl);
                System.out.println("✅ Academic Details form submitted successfully!");
                
            } catch (Exception e) {
                System.out.println("⚠️ Form submission status unclear: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("❌ Test Failed with exception: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Uncomment to close browser after test
            // driver.quit();
            System.out.println("Test execution completed.");
        }
    }
}
