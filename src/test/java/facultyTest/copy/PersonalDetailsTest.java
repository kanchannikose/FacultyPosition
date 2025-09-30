package facultyTest.copy;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PersonalDetailsTest {
    private WebDriver driver;

    // 🔹 Helper method for entering text safely
    private static void enterText(WebDriver driver, By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();       // clear existing value
        element.sendKeys(text); // enter new value
    }

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));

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

            // Step 6: Select Advertisement Number 
            driver.findElement(By.xpath("//select[@id='adv_num']//option[@value='IITI/FACREC/2024/NOV/06']")).click();

            // Step 7: Select Post Applied for 
            driver.findElement(By.xpath("//select[@id='post']//option[@value='Associate Professor']")).click();

            // Step 8: Select department from dropdown
            driver.findElement(By.xpath("//select[@id='dept']//option[@value='School of Innovation']")).click();

            // Step 9: Select Area applied from dropdown
        //    driver.findElement(By.xpath("//select[@id='dept_1']//option[@value='System Design']")).click();

            // Step 10: Enter first name
            enterText(driver, By.xpath("//input[@id='fname']"), "pef");

            // Step 11: Enter last name
            enterText(driver, By.xpath("//input[@id='lname']"), "jb");

            // Step 12: Enter marital status from dropdown
            driver.findElement(By.xpath("//select[@id='marital_status']//option[@value='Unmarried']")).click();

            // Step 13: Select nationality from dropdown
            new Select(driver.findElement(By.id("nationality"))).selectByVisibleText("Indian");

            // Step 14: Enter DOB
            enterText(driver, By.xpath("//input[@id='dob']"), "15/08/2000");

            // Step 15: Select gender from dropdown
            new Select(driver.findElement(By.id("gender"))).selectByVisibleText("Female");
          
            
            
            //Upload Certificate 
         driver.findElement(By.xpath("//input[@id='cast_certificate']")).sendKeys("C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf");



            // Step 16: Enter father's name
            enterText(driver, By.xpath("//input[@id='father_name']"), "Jhon");

            // Step 17: Upload passport file
            driver.findElement(By.xpath("//input[@id='photo']")).sendKeys("C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg");

            // Step 18: Select ID proof
            driver.findElement(By.xpath("//select[@id='id_proof']//option[3]")).click();

            // Step 19: Upload Id proof
            driver.findElement(By.xpath("//input[@id='id_card_file']")).sendKeys("C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf");

            // Step 20: Add correspondence address
            enterText(driver, By.xpath("//textarea[@name='cadd']"), "123 Main Road");
            enterText(driver, By.xpath("//textarea[@name='cadd1']"), "Pune");
            enterText(driver, By.xpath("//textarea[@name='cadd2']"), "Maharashtra");
            enterText(driver, By.xpath("//textarea[@name='cadd3']"), "India");
            enterText(driver, By.xpath("//textarea[@name='cadd4']"), "411001");

            // Step 21: Click 'Same as Correspondence Address'
            driver.findElement(By.xpath("//input[@id='same_as_corr']")).click();

            // Step 22: Enter mobile numbers
            enterText(driver, By.xpath("//input[@id='mobile']"), "+91-9876543210");
            enterText(driver, By.xpath("//input[@id='mobile_2']"), "+91-9123456780");

            // Step 23: Enter alternate email
            enterText(driver, By.xpath("//input[@id='email_2']"), "kans@00gmail.com");

            Thread.sleep(2000);

            // Step 24: Click on Save & Next
            driver.findElement(By.xpath("//button[@id='submit']")).click();
            // Step 25: Verify success
            try {
                WebElement successElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("successMessage")));
                String successMsg = successElement.getText();
                if (successMsg.toLowerCase().contains("successfully")) 
                {
                    System.out.println("✅ Test Passed: All mandatory fields entered and saved successfully.");
                    System.out.println("Success Message: " + successMsg);
                } else
                {
                    System.out.println("❌ Test Failed: Success message not displayed properly.");
                }
            } catch (TimeoutException e) {
                System.out.println("⚠️ Success message not found within timeout period");
                // Check if we're on a different page or there's a different success indicator
                String getTitle = driver.getTitle();
                System.out.println("getTitle: " + getTitle);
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
        
           

        



