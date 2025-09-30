package facultyTest.copy;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SummaryOfPublicationTest 
{
    
    // Helper method for entering text safely
    private static void enterText(WebDriver driver, By locator, String text)
    {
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

            try {
                driver.findElement(By.xpath("//button[@id='submit']")).click();
                Thread.sleep(2000);
            } catch (Exception e) {
                // Already on Academic Details page or different navigation needed
                System.out.println("Navigation step skipped or already on Employment detail page");
            }

            try {
                driver.findElement(By.xpath("//button[@id='submit']")).click();
                Thread.sleep(2000);
            } catch (Exception e) {
                // Already on Academic Details page or different navigation needed
                System.out.println("Navigation step skipped or already current page");
            }

            System.out.println("=== Publication Details Test Started ===");
            
            
         
            
            // ==========================================
            // 5. SUMMARY OF PUBLICATIONS SECTION
            // ==========================================
            System.out.println("Filling Summary of Publications...");
            
            enterText(driver, By.xpath("//input[@id='summary_journal_inter']"), "15");
            enterText(driver, By.xpath("//input[@id='summary_journal']"), "8");
            enterText(driver, By.xpath("//input[@id='summary_conf_inter']"), "25");
            enterText(driver, By.xpath("//input[@id='summary_conf_national']"), "12");
            enterText(driver, By.xpath("//input[@id='patent_publish']"), "3");
            enterText(driver, By.xpath("//input[@id='summary_book']"), "2");
            enterText(driver, By.xpath("//input[@id='summary_book_chapter']"), "5");
            
            Thread.sleep(2000);
            
            // ==========================================
            // 6. BEST PUBLICATIONS (Journal/Conference)
            // ==========================================
            System.out.println("Adding Best Publications...");
            
            // Add first publication
        
            driver.findElement(By.xpath("//button[@id='add_more_jour']")).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='author[]']"), "John Smith, Jane Doe, Robert Johnson");
            enterText(driver, By.xpath("//input[@name='title[]']"), "Advanced Machine Learning Techniques for Computer Vision");
            enterText(driver, By.xpath("//input[@name='journal[]']"), "IEEE Transactions on Pattern Analysis and Machine Intelligence");
            enterText(driver, By.xpath("//input[@name='year[]']"), "2023, Vol. 45, pp. 1234-1256");
            enterText(driver, By.xpath("//input[@name='impact[]']"), "17.861");
            enterText(driver, By.xpath("//input[@name='doi[]']"), "10.1109/TPAMI.2023.1234567");
            
            // Select status
            Select statusDropdown = new Select(driver.findElement(By.xpath("//select[@name='status[]']")));
            statusDropdown.selectByValue("published");
            
            Thread.sleep(2000);
            /*
           //  Add second publication
            driver.findElement(By.xpath("//button[@id='add_more_jour']")).click();
            Thread.sleep(2000);
            
            driver.findElement(By.xpath("//input[@name='author[]'][2]")).sendKeys("Alice Brown, Michael Wilson");
            driver.findElement(By.xpath("//input[@name='title[]'][2]")).sendKeys("Deep Learning for Natural Language Processing");
            driver.findElement(By.xpath("//input[@name='journal[]'][2]")).sendKeys("Journal of Artificial Intelligence Research");
            driver.findElement(By.xpath("//input[@name='year[]'][2]")).sendKeys("2023, Vol. 78, pp. 456-489");
            driver.findElement(By.xpath("//input[@name='impact[]'][2]")).sendKeys("4.712");
            driver.findElement(By.xpath("//input[@name='doi[]'][2]")).sendKeys("10.1613/jair.1.13567");

           
            Select status2 = new Select(driver.findElement(By.xpath("//select[@name='status[]'][2]")));
            status2.selectByValue("accepted");
       */
            Thread.sleep(2000);
            
            // ==========================================
            // 7A. PATENTS SECTION
            // ==========================================
            System.out.println("Adding Patent Details...");
            
        driver.findElement(By.xpath("//button[@id='add_more_patent']")).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='pauthor[]']"), "Dr. John Smith, Dr. Jane Doe");
            enterText(driver, By.xpath("//input[@name='ptitle[]']"), "Intelligent Data Processing System Using Machine Learning");
            enterText(driver, By.xpath("//input[@name='p_country[]']"), "India");
            enterText(driver, By.xpath("//input[@name='p_number[]']"), "IN202341012345");
            enterText(driver, By.xpath("//input[@name='pyear_filed[]']"), "15/03/2023");
            enterText(driver, By.xpath("//input[@name='pyear_published[]']"), "20/09/2023");
            
            Select patentStatus = new Select(driver.findElement(By.xpath("//select[@name='pyear_issued[]']")));
            patentStatus.selectByValue("published");
            
            Thread.sleep(2000);
            
            // ==========================================
            // 7B. BOOKS SECTION
            // ==========================================
            System.out.println("Adding Book Details...");
            
         driver.findElement(By.xpath("//button[@id='add_more_book']")).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='bauthor[]']"), "Dr. Robert Johnson, Dr. Mary Williams");
            enterText(driver, By.xpath("//input[@name='btitle[]']"), "Fundamentals of Artificial Intelligence and Machine Learning");
            enterText(driver, By.xpath("//input[@name='byear[]']"), "2023");
            enterText(driver, By.xpath("//input[@name='bisbn[]']"), "978-81-203-5678-9");
            
            Thread.sleep(2000);
            
            // ==========================================
            // 7C. BOOK CHAPTERS SECTION
            // ==========================================
            System.out.println("Adding Book Chapter Details...");
            
            driver.findElement(By.xpath("//button[@id='add_more_book_chapter']")).click();
            Thread.sleep(2000);
            
            enterText(driver, By.xpath("//input[@name='bc_author[]']"), "Dr. Alice Brown, Dr. Michael Wilson");
            enterText(driver, By.xpath("//input[@name='bc_title[]']"), "Deep Learning Applications in Healthcare");
            enterText(driver, By.xpath("//input[@name='bc_year[]']"), "2023");
            enterText(driver, By.xpath("//input[@name='bc_isbn[]']"), "978-81-204-1234-5");
            
            Thread.sleep(2000);
            
            // ==========================================
            // 8. GOOGLE SCHOLAR LINK
            // ==========================================
            System.out.println("Adding Google Scholar Link...");
            
            enterText(driver, By.xpath("//input[@id='google_link']"), "https://scholar.google.com/citations?user=abcd1234&hl=en");
            
            Thread.sleep(2000);
            
            // ==========================================
            // FORM SUBMISSION
            // ==========================================
            System.out.println("Submitting Publication Details Form...");
            
            // Scroll to submit button
            WebElement submitButton = driver.findElement(By.xpath("//button[@id='submit']"));
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
            Thread.sleep(1000);
            
            // Click submit
            submitButton.click();
            Thread.sleep(3000);
            
            // Verification
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Form submitted. Current URL: " + currentUrl);
            System.out.println("✅ Publication Details Test Completed Successfully!");
           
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
