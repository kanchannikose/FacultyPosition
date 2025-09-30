package pages.RegressionTests;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


import facultyTest.BaseClass1;

public class LoginPage extends BaseClass1 {
    
    // Data Provider method for login credentials
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
            {"ankita11nikose@gmail.com", "anki","Valid"},
            {"kanchan@gmail.com", "4566", "Invalid"},
            {"hanoh51134@ncien.com", " ","Invalid"},
            {"niks@gmail.com", "1478" ,"Invalid"},
            {"pinki@gamil.com", "2356","Invalid"}

            
        };
    }
    
    @Test(dataProvider = "loginData")
   public  void personalDetailsTest(String email, String password, String testCase) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        System.out.println("Starting automation test for: " + testCase);

        // Step 1: URL is already opened in BaseClass setUp()
        System.out.println("✅ Step 1: URL opened successfully");

        // Step 2: Click on login button
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Login Here']")));
        loginButton.click();
        System.out.println("✅ Step 2: Login button clicked");

        // Step 3: Enter email-id
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Your email']")));
        emailInput.clear();
        emailInput.sendKeys(email);
        System.out.println("✅ Step 3: Email entered: " + email);

        // Step 4: Enter password
        WebElement passwordInput = driver.findElement(By.xpath("//input[@placeholder='Enter your password']"));
        passwordInput.clear();
        passwordInput.sendKeys(password);
        System.out.println("✅ Step 4: Password entered");
      
        // Wait for page to load
        Thread.sleep(3000);
        
        // Step 5: Click on login button
        WebElement submitLogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));
        submitLogin.click();
        System.out.println("✅ Step 5: Login submitted for: " + testCase);

        // Wait for page to load after login
        Thread.sleep(3000);
        
        // Add validation logic here based on expected results
        validateLoginResult(email, password, testCase);
    }
    
    private void validateLoginResult(String email, String password, String testCase) {
        // Add specific validation logic for each test case
        switch(testCase) {
            case "Valid Login":
                // Assert successful login elements are visible
                break;
            case "Invalid Login":
                // Assert error message is displayed
                break;
           
              
        }
    }
}
