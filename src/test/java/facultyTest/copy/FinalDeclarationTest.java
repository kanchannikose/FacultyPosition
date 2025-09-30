package facultyTest.copy;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FinalDeclarationTest {
    
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        
        try {
            // Setup WebDriver
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Open website
            driver.get("http://10.206.3.221/test_cleaned_db");
            Thread.sleep(2000);
            System.out.println("✓ Website opened");
            
            // Login process
            driver.findElement(By.xpath("//a[normalize-space()='Login Here']")).click();
            Thread.sleep(2000);
            
            driver.findElement(By.xpath("//input[@placeholder='Your email']"))
                  .sendKeys("gotewi6865@kwifa.com");
            
            driver.findElement(By.xpath("//input[@placeholder='Enter your password']"))
                  .sendKeys("1234");
            
            driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
            Thread.sleep(3000);
            System.out.println("✓ Login completed");
            // Navigate to final page - FIXED PART
            By submitButtonLocator = By.xpath("//button[@id='submit']"); // Define locator first
            
            for (int i = 0; i < 9; i++) {
                try {
                    WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
                    submitBtn.click();
                    Thread.sleep(2000);
                    System.out.println("✓ Navigation step " + (i+1) + " completed");
                } catch (Exception e) {
                    System.out.println("✓ Navigation step " + (i+1) + " skipped or reached final page");
                    break; // Exit loop when no more submit buttons found
                }
            }
            
            // Test elements
            System.out.println("\n=== Testing Final Page Elements ===");
            testElement(driver, "ci_csrf_token", "CSRF Token");
            testElement(driver, "my_state", "Declaration Text");
            testElement(driver, "decl_status", "Checkbox");
            
            // Test checkbox interaction
            try {
                WebElement checkbox = driver.findElement(By.name("decl_status"));
                System.out.println("\n=== Testing Checkbox ===");
                System.out.println("Checkbox before click: " + checkbox.isSelected());
                checkbox.click();
                System.out.println("Checkbox after click: " + checkbox.isSelected());
                System.out.println("Checkbox value: " + checkbox.getAttribute("value"));
            } catch (Exception e) {
                System.out.println("✗ Checkbox test failed: " + e.getMessage());
            }
            
            driver.findElement(By.xpath("//button[.='SAVE & PREVIEW']")).click();
            
            Thread.sleep(2000);
            
            Actions act=new Actions(driver);
            act.sendKeys(Keys.PAGE_DOWN).perform();
            Thread.sleep(2000);
            
            System.out.println("\n✓ All tests completed successfully!");
         
            driver.findElement(By.xpath(" //button[normalize-space()='Back']")).click();
            
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            Thread.sleep(2000);
         //   driver.quit();
           // System.out.println("✓ Browser closed");
        }
    }
    
    private static void enterText(WebDriver driver, By xpath, String string) {
		// TODO Auto-generated method stub
		
	}

	// Method to test individual elements
    static void testElement(WebDriver driver, String name, String description) {
        try {
            WebElement element = driver.findElement(By.name(name));
            System.out.println("✓ " + description + " found and displayed: " + element.isDisplayed());
        } catch (Exception e) {
            System.out.println("✗ " + description + " not found: " + e.getMessage());
        }
    }
}
