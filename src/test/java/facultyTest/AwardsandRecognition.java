package facultyTest;
import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AwardsandRecognition extends BaseClass {
	
	
    // Helper method for entering text safely
    private static void enterText(WebDriver driver, By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    @Test
    public void Awards_Recogn(){
        WebDriverManager.chromedriver().setup();
       
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            // Step 1: Open URL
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

            // Section 11: Awards and Recognition - Add entry
          driver.findElement(By.id("add_more_award")).click();
           wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='award_nature1']")));
            enterText(driver, By.xpath("//input[@id='award_nature1']"), "Best Research Paper Award");
            enterText(driver, By.xpath("//input[@id='award_org1']"), "International Conference on AI");
            enterText(driver, By.xpath("//input[@id='award_year1']"), "2023");

            // Check if the text field is blank, then click the cross symbol
            if (driver.findElement(By.xpath("//input[@id='mname1']")).getAttribute("value").isEmpty()) {
                driver.findElement(By.xpath("//button[normalize-space()='x']")).click();
            }

            /*
            // Add second award entry
            driver.findElement(By.id("add_more_award")).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("award_nature2")));
            driver.findElement(By.id("award_nature2")).sendKeys("Excellence in Teaching");
            driver.findElement(By.id("award_org2")).sendKeys("University Board");
            driver.findElement(By.id("award_year2")).sendKeys("2022");
            
            */
            
            // Scroll to submit button
            WebElement submitButton = driver.findElement(By.xpath("//button[@id='submit']"));
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
            Thread.sleep(1000);
            
            // Click submit
            submitButton.click();
            Thread.sleep(3000);
            

        } catch (Exception e) {
            e.printStackTrace();
        } 
    }
}

