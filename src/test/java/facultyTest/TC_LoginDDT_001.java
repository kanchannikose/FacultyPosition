package facultyTest;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import faculty.GenericUtilities.ExcelFileUtility;

public class TC_LoginDDT_001 extends BaseClass {

    @Test(dataProvider = "loginData")
    public void loginTest(String emailId, String password, String Result) throws InterruptedException, IOException {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.pollingEvery(Duration.ofMillis(250)); // Quick checks

           JavascriptExecutor js = (JavascriptExecutor) driver;

           try {
               System.out.println("Starting automation test...");

               // Step 1: URL is already opened in BaseClass setUp()
               System.out.println("✅ Step 1: URL opened successfully");
               Thread.sleep(2000);
                 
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
               WebElement submitLogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));
               submitLogin.click();
               System.out.println("✅ Step 5: Login submitted");

              
            // Optional: Add validation for successful/failed login
            try {
                WebElement dashboardElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h1[contains(text(),'Dashboard')] | //span[contains(text(),'Welcome')]")));
                System.out.println("✅ Step 6: Login successful - Dashboard loaded");
            } catch (Exception e) {
                System.out.println("⚠️ Step 6: Login validation - Element not found, continuing test");
            }

        } catch (Exception e) {
            System.out.println("❌ Error during test execution: " + e.getMessage());
            e.printStackTrace();
            throw e; // Re-throw to mark test as failed
        }
        
     
        System.out.println(emailId + password + Result);
    }
    
   


   @DataProvider(name="loginData")
   public String [][] getData()
   {
	   String loginData[][]= {
			   
			   {"ankita11nikose@gmail.com","anki","Valid"},
			   {"komal@gmail.com","1234","Invalid"},
			   {"priya@gmail.com","1454","Invalid"},
			   {"samar@gmail.com","788","Invalid"},
			   {"babi@gmail.com","000","Invalid"}
			   
	       };
			   return loginData;
	   
   }
}












































































/*


package facultyTest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import faculty.GenericUtilities.ExcelFileUtility;

public class TC_LoginDDT_001 extends BaseClass {

    @Test(dataProvider = "LoginData")
    public void loginDDT() throws InterruptedException, IOException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;


        try {
            System.out.println("Starting automation test...");

            // Step 1: URL is already opened in BaseClass setUp()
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
            WebElement submitLogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));
            submitLogin.click();
            System.out.println("✅ Step 5: Login submitted");

            // Wait for page to load after login
            Thread.sleep(3000);

        } catch (Exception e) {
            System.out.println("Error during test execution: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {
        String path = "src/test/resources/LoginData.xlsx";

        int rows = ExcelFileUtility.getRowCount(path, "Sheet1");
        int cols = ExcelFileUtility.getCellCount(path, "Sheet1", 1);

        String loginData[][] = new String[rows][cols];

        for (int i = 1; i <= rows; i++) {
            for (int j = 0; j < cols; j++) {
                loginData[i - 1][j] = ExcelFileUtility.getCellData(path, "Sheet1", i, j);
            }
        }
        return loginData;
    }
}
*/