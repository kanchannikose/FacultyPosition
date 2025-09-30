package facultyTest.copy;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;

public class EmploymentDetailsTest {
    
    // Helper method for entering text safely
    private static void enterText(WebDriver driver, By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(text);
    }
    
    public static void main(String[] args) {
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

            try {
                driver.findElement(By.xpath("//button[@id='submit']")).click();
                Thread.sleep(2000);
            } catch (Exception e) {
                // Already on Academic Details page or different navigation needed
                System.out.println("Navigation step skipped or already on Educational Qualification page");
            }

            
            
            
         
            // A) Present Employment Section
            enterText(driver, By.xpath("//input[@id='pres_emp_position']"), "Senior Software Engineer");
            enterText(driver, By.xpath("//input[@id='pres_emp_employer']"), "Tech Solutions Pvt Ltd");
            
            // Status dropdown
            Select statusDropdown = new Select(driver.findElement(By.xpath("//select[@id='pres_status']")));
            statusDropdown.selectByValue("Private");
            
            enterText(driver, By.xpath("//input[@id='pres_emp_doj']"), "15/01/2020");
            enterText(driver, By.xpath("//input[@id='pres_emp_dol']"), "Ongoing");
            
            Thread.sleep(2000); // Wait for duration calculation
            
            // B) Employment History - Add Details
           driver.findElement(By.xpath("//button[@id='add_more_exp']")).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='position[]']"), "Software Engineer");
            enterText(driver, By.xpath("//input[@name='employer[]']"), "Previous Company Ltd");
            enterText(driver, By.xpath("//input[@name='doj[]']"), "10/06/2018");
            enterText(driver, By.xpath("//input[@name='dol[]']"), "14/01/2020");
            
            Thread.sleep(2000);
            
            // C) Teaching Experience - Add Details
            driver.findElement(By.xpath("//button[@id='add_more_t_exp']")).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='te_position[]']"), "Lecturer");
            enterText(driver, By.xpath("//input[@name='te_employer[]']"), "ABC Engineering College");
            enterText(driver, By.xpath("//input[@name='te_course[]']"), "Data Structures");
            enterText(driver, By.xpath("//input[@name='te_ug_pg[]']"), "UG");
            enterText(driver, By.xpath("//input[@name='te_no_stu[]']"), "120");
            enterText(driver, By.xpath("//input[@name='te_doj[]']"), "01/07/2017");
            enterText(driver, By.xpath("//input[@name='te_dol[]']"), "31/05/2018");
            
            Thread.sleep(2000);
            
            // D) Research Experience - Add Details
            driver.findElement(By.xpath("//button[@id='add_more_r_exp']")).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='r_exp_position[]']"), "Research Associate");
            enterText(driver, By.xpath("//input[@name='r_exp_institute[]']"), "Indian Institute of Science");
            enterText(driver, By.xpath("//input[@name='r_exp_supervisor[]']"), "Dr. Rajesh Kumar");
            enterText(driver, By.xpath("//input[@name='r_exp_doj[]']"), "15/08/2016");
            enterText(driver, By.xpath("//input[@name='r_exp_dol[]']"), "30/06/2017");
            
            Thread.sleep(2000);
            
            // E) Industrial Experience - Add Details
         driver.findElement(By.xpath("//button[@id='add_more_ind_exp']")).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='org[]']"), "Infosys Technologies");
            enterText(driver, By.xpath("//input[@name='work[]']"), "Software Developer");
            enterText(driver, By.xpath("//input[@name='ind_doj[]']"), "01/07/2014");
            enterText(driver, By.xpath("//input[@name='ind_dol[]']"), "31/07/2016");
            
            Thread.sleep(2000);
            
            // F) Specialization Areas
            WebElement specializationArea = driver.findElement(By.xpath("//textarea[@name='area_spl']"));
            specializationArea.clear();
            specializationArea.sendKeys("Machine Learning, Data Mining, Artificial Intelligence");
            
            WebElement researchArea = driver.findElement(By.xpath("//textarea[@name='area_rese']"));
            researchArea.clear();
            researchArea.sendKeys("Deep Learning for Medical Image Analysis");
            
            // G) Experience Declaration
            driver.findElement(By.xpath("//input[@name='teach_exp' and @value='Yes']")).click();
            
            Thread.sleep(2000);
            
            // H) Submit Form
            driver.findElement(By.xpath("//button[@id='submit']")).click();
            
            Thread.sleep(3000);
            System.out.println("✅ Employment Details Test Completed Successfully!");
            
        } catch (Exception e) {
            System.out.println("❌ Test Failed: " + e.getMessage());
        } finally {
            // driver.quit(); // Uncomment to close browser
        }
    }
}
