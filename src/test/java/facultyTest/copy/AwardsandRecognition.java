package facultyTest.copy;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AwardsandRecognition {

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
        } finally {
           
        }
    }
}

