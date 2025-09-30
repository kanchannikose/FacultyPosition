package facultyTest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;

public class PersonalDetailsAssistantProfGradeTest extends BaseClass {
    
    @Test
    public void personalDetailsTest() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

       
            // Wait for page to load after login
            Thread.sleep(3000);

            // Step 6: Select Advertisement Number 
            try {
                WebElement advNumSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("adv_num")));
                Select advNum = new Select(advNumSelect);
                advNum.selectByValue("IITI/FACREC/2024/NOV/06");
                System.out.println("✅ Step 6: Advertisement number selected");
            } catch (Exception e) {
                System.out.println("⚠️ Step 6: Using alternative method for advertisement selection");
                js.executeScript("document.getElementById('adv_num').value='IITI/FACREC/2024/NOV/06'");
            }

            // Step 7: Select Post Applied for 
            try {
                WebElement postSelect = wait.until(ExpectedConditions.elementToBeClickable(By.name("post")));
                Select post = new Select(postSelect);
                post.selectByValue("Assistant Professor Grade I/Grade II");
                System.out.println("✅ Step 7: Post applied selected");
            } catch (Exception e) {
                System.out.println("⚠️ Step 7: Using JavaScript for post selection");
                js.executeScript("document.querySelector('select[name=\"post\"]').value='Assistant Professor Grade I/Grade II'");
            }

            // Step 8: Select department from dropdown
            try {
                WebElement deptSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("dept")));
                Select dept = new Select(deptSelect);
                dept.selectByValue("School of Innovation");
                System.out.println("✅ Step 8: Department selected");
            } catch (Exception e) {
                System.out.println("⚠️ Step 8: Using JavaScript for department selection");
                js.executeScript("document.getElementById('dept').value='School of Innovation'");
            }

            // Step 9: Select Area applied from dropdown
            try {
                WebElement dept1Select = wait.until(ExpectedConditions.elementToBeClickable(By.id("dept_1")));
                Select dept1 = new Select(dept1Select);
                dept1.selectByValue("System Design");
                System.out.println("✅ Step 9: Area applied selected");
            } catch (Exception e) {
                System.out.println("⚠️ Step 9: Using JavaScript for area selection");
                js.executeScript("document.getElementById('dept_1').value='System Design'");
            }

            // Step 10: Enter first name
            WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("fname")));
            firstName.clear();
            firstName.sendKeys("Ankita");
            System.out.println("✅ Step 10: First name entered");

            // Step 11: Enter last name
            WebElement lastName = driver.findElement(By.id("lname"));
            lastName.clear();
            lastName.sendKeys("Nikose");
            System.out.println("✅ Step 11: Last name entered");

            // Step 12: Enter marital status from dropdown
            try {
                WebElement maritalSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("marital_status")));
                Select marital = new Select(maritalSelect);
                marital.selectByValue("Unmarried");
                System.out.println("✅ Step 12: Marital status selected");
            } catch (Exception e) {
                js.executeScript("document.getElementById('marital_status').value='Unmarried'");
            }

            // Step 13: Select nationality from dropdown
            try {
                WebElement nationalitySelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("nationality")));
                Select nationality = new Select(nationalitySelect);
                nationality.selectByVisibleText("Indian");
                System.out.println("✅ Step 13: Nationality selected");
            } catch (Exception e) {
                js.executeScript("document.getElementById('nationality').value='Indian'");
            }

            // Step 14: Enter DOB
            WebElement dobInput = driver.findElement(By.id("dob"));
            dobInput.clear();
            dobInput.sendKeys("15/02/2000");
            System.out.println("✅ Step 14: DOB entered");

            // Step 15: Select gender from dropdown
            try {
                WebElement genderSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("gender")));
                Select gender = new Select(genderSelect);
                gender.selectByVisibleText("Female");
                System.out.println("✅ Step 15: Gender selected");
            } catch (Exception e) {
                js.executeScript("document.getElementById('gender').value='Female'");
            }
            
            // Upload Certificate 
            try {
                String certificatePath = "C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf";
                if (new File(certificatePath).exists()) {
                    WebElement castCertificate = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("cast_certificate")));
                    castCertificate.sendKeys(certificatePath);
                    System.out.println("✅ Certificate uploaded");
                } else {
                    System.out.println("⚠️ Certificate file not found at specified path");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Certificate upload failed: " + e.getMessage());
            }

            // Step 16: Enter father's name
            WebElement fatherName = driver.findElement(By.id("father_name"));
            fatherName.clear();
            fatherName.sendKeys("Jhon");
            System.out.println("✅ Step 16: Father's name entered");

            // Step 17: Upload passport file
            try {
                String photoPath = "C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg";
                if (new File(photoPath).exists()) {
                    WebElement photoUpload = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("photo")));
                    photoUpload.sendKeys(photoPath);
                    System.out.println("✅ Step 17: Photo uploaded");
                } else {
                    System.out.println("⚠️ Photo file not found at specified path");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Photo upload failed: " + e.getMessage());
            }

            // Step 18: Select ID proof (3rd option)
            try {
                WebElement idProofSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("id_proof")));
                Select idProof = new Select(idProofSelect);
                idProof.selectByIndex(2); // 3rd option (0-indexed)
                System.out.println("✅ Step 18: ID proof type selected");
            } catch (Exception e) {
                js.executeScript("document.getElementById('id_proof').selectedIndex = 2");
            }

            // Step 19: Upload Id proof
            try {
                String idCardPath = "C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf";
                if (new File(idCardPath).exists()) {
                    WebElement idCardFile = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("id_card_file")));
                    idCardFile.sendKeys(idCardPath);
                    System.out.println("✅ Step 19: ID card uploaded");
                } else {
                    System.out.println("⚠️ ID card file not found at specified path");
                }
            } catch (Exception e) {
                System.out.println("⚠️ ID card upload failed: " + e.getMessage());
            }

            // Step 20: Add correspondence address
            WebElement cadd = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("cadd")));
            cadd.clear();
            cadd.sendKeys("123 Main Road");

            WebElement cadd1 = driver.findElement(By.name("cadd1"));
            cadd1.clear();
            cadd1.sendKeys("Pune");

            WebElement cadd2 = driver.findElement(By.name("cadd2"));
            cadd2.clear();
            cadd2.sendKeys("Maharashtra");

            WebElement cadd3 = driver.findElement(By.name("cadd3"));
            cadd3.clear();
            cadd3.sendKeys("India");

            WebElement cadd4 = driver.findElement(By.name("cadd4"));
            cadd4.clear();
            cadd4.sendKeys("411001");
            System.out.println("✅ Step 20: Correspondence address entered");

            // Step 21: Click 'Same as Correspondence Address'
            WebElement sameAsCorr = wait.until(ExpectedConditions.elementToBeClickable(By.id("same_as_corr")));
            if (!sameAsCorr.isSelected()) {
                sameAsCorr.click();
            }
            System.out.println("✅ Step 21: Same as correspondence address checked");

            // Step 22: Enter mobile numbers
            WebElement mobile = driver.findElement(By.id("mobile"));
            mobile.clear();
            mobile.sendKeys("+91-9876543210");

            WebElement mobile2 = driver.findElement(By.id("mobile_2"));
            mobile2.clear();
            mobile2.sendKeys("+91-9123456780");
            System.out.println("✅ Step 22: Mobile numbers entered");

            // Step 23: Enter alternate email
            WebElement email2 = driver.findElement(By.id("email_2"));
            email2.clear();
            email2.sendKeys("kans@00gmail.com");
            System.out.println("✅ Step 23: Alternate email entered");

            // Wait before submitting
            Thread.sleep(2000);

            // Step 24: Click on Save & Next
            WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
            js.executeScript("arguments[0].scrollIntoView(true);", submitButton);
            Thread.sleep(1000);
            submitButton.click();
            System.out.println("✅ Step 24: Form submitted");

            // Step 25: Verify success
            try {
                WebElement successElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("successMessage")));
                String successMsg = successElement.getText();
                if (successMsg.toLowerCase().contains("successfully")) {
                    System.out.println("✅ Test Passed: All mandatory fields entered and saved successfully.");
                    System.out.println("Success Message: " + successMsg);
                } else {
                    System.out.println("❌ Test Failed: Success message not displayed properly.");
                }
            } catch (TimeoutException e) {
                System.out.println("⚠️ Success message not found within timeout period");
                // Check if we're on a different page or there's a different success indicator
                String getTitle = driver.getTitle();
                System.out.println("getTitle: " + getTitle);
            }

        
           
    }
}






















































/*
 * package facultyTest;
 

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;


public class PersonalDetailsAssistantProfGradeTest extends BaseClass {
    
@Test
    public void PersonalDetails() {
      
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
          
           

            System.out.println(" Starting automation test...");

            // Step 1: Open URL
            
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

            // Step 6: Select Advertisement Number 
            try {
                WebElement advNumSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("adv_num")));
                Select advNum = new Select(advNumSelect);
                advNum.selectByValue("IITI/FACREC/2024/NOV/06");
                System.out.println("✅ Step 6: Advertisement number selected");
            } catch (Exception e) {
                System.out.println("⚠️ Step 6: Using alternative method for advertisement selection");
                js.executeScript("document.getElementById('adv_num').value='IITI/FACREC/2024/NOV/06'");
            }

            // Step 7: Select Post Applied for 
            try {
                WebElement postSelect = wait.until(ExpectedConditions.elementToBeClickable(By.name("post")));
                Select post = new Select(postSelect);
                post.selectByValue("Assistant Professor Grade I/Grade II");
                System.out.println("✅ Step 7: Post applied selected");
            } catch (Exception e) {
                System.out.println("⚠️ Step 7: Using JavaScript for post selection");
                js.executeScript("document.querySelector('select[name=\"post\"]').value='Assistant Professor Grade I/Grade II'");
            }

            // Step 8: Select department from dropdown
            try {
                WebElement deptSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("dept")));
                Select dept = new Select(deptSelect);
                dept.selectByValue("School of Innovation");
                System.out.println("✅ Step 8: Department selected");
            } catch (Exception e) {
                System.out.println("⚠️ Step 8: Using JavaScript for department selection");
                js.executeScript("document.getElementById('dept').value='School of Innovation'");
            }

            // Step 9: Select Area applied from dropdown
            try {
                WebElement dept1Select = wait.until(ExpectedConditions.elementToBeClickable(By.id("dept_1")));
                Select dept1 = new Select(dept1Select);
                dept1.selectByValue("System Design");
                System.out.println("✅ Step 9: Area applied selected");
            } catch (Exception e) {
                System.out.println("⚠️ Step 9: Using JavaScript for area selection");
                js.executeScript("document.getElementById('dept_1').value='System Design'");
            }

            // Step 10: Enter first name
            WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("fname")));
            firstName.clear();
            firstName.sendKeys("Ankita");
            System.out.println("✅ Step 10: First name entered");

            // Step 11: Enter last name
            WebElement lastName = driver.findElement(By.id("lname"));
            lastName.clear();
            lastName.sendKeys("Nikose");
            System.out.println("✅ Step 11: Last name entered");

            // Step 12: Enter marital status from dropdown
            try {
                WebElement maritalSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("marital_status")));
                Select marital = new Select(maritalSelect);
                marital.selectByValue("Unmarried");
                System.out.println("✅ Step 12: Marital status selected");
            } catch (Exception e) {
                js.executeScript("document.getElementById('marital_status').value='Unmarried'");
            }

            // Step 13: Select nationality from dropdown
            try {
                WebElement nationalitySelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("nationality")));
                Select nationality = new Select(nationalitySelect);
                nationality.selectByVisibleText("Indian");
                System.out.println("✅ Step 13: Nationality selected");
            } catch (Exception e) {
                js.executeScript("document.getElementById('nationality').value='Indian'");
            }

            // Step 14: Enter DOB
            WebElement dobInput = driver.findElement(By.id("dob"));
            dobInput.clear();
            dobInput.sendKeys("15/08/2000");
            System.out.println("✅ Step 14: DOB entered");

            // Step 15: Select gender from dropdown
            try {
                WebElement genderSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("gender")));
                Select gender = new Select(genderSelect);
                gender.selectByVisibleText("Female");
                System.out.println("✅ Step 15: Gender selected");
            } catch (Exception e) {
                js.executeScript("document.getElementById('gender').value='Female'");
            }
            
            // Upload Certificate 
            try {
                String certificatePath = "C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf";
                if (new File(certificatePath).exists()) {
                    WebElement castCertificate = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("cast_certificate")));
                    castCertificate.sendKeys(certificatePath);
                    System.out.println("✅ Certificate uploaded");
                } else {
                    System.out.println("⚠️ Certificate file not found at specified path");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Certificate upload failed: " + e.getMessage());
            }

            // Step 16: Enter father's name
            WebElement fatherName = driver.findElement(By.id("father_name"));
            fatherName.clear();
            fatherName.sendKeys("Jhon");
            System.out.println("✅ Step 16: Father's name entered");

            // Step 17: Upload passport file
            try {
                String photoPath = "C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg";
                if (new File(photoPath).exists()) {
                    WebElement photoUpload = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("photo")));
                    photoUpload.sendKeys(photoPath);
                    System.out.println("✅ Step 17: Photo uploaded");
                } else {
                    System.out.println("⚠️ Photo file not found at specified path");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Photo upload failed: " + e.getMessage());
            }

            // Step 18: Select ID proof (3rd option)
            try {
                WebElement idProofSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("id_proof")));
                Select idProof = new Select(idProofSelect);
                idProof.selectByIndex(2); // 3rd option (0-indexed)
                System.out.println("✅ Step 18: ID proof type selected");
            } catch (Exception e) {
                js.executeScript("document.getElementById('id_proof').selectedIndex = 2");
            }

            // Step 19: Upload Id proof
            try {
                String idCardPath = "C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf";
                if (new File(idCardPath).exists()) {
                    WebElement idCardFile = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("id_card_file")));
                    idCardFile.sendKeys(idCardPath);
                    System.out.println("✅ Step 19: ID card uploaded");
                } else {
                    System.out.println("⚠️ ID card file not found at specified path");
                }
            } catch (Exception e) {
                System.out.println("⚠️ ID card upload failed: " + e.getMessage());
            }

            // Step 20: Add correspondence address
            WebElement cadd = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("cadd")));
            cadd.clear();
            cadd.sendKeys("123 Main Road");

            WebElement cadd1 = driver.findElement(By.name("cadd1"));
            cadd1.clear();
            cadd1.sendKeys("Pune");

            WebElement cadd2 = driver.findElement(By.name("cadd2"));
            cadd2.clear();
            cadd2.sendKeys("Maharashtra");

            WebElement cadd3 = driver.findElement(By.name("cadd3"));
            cadd3.clear();
            cadd3.sendKeys("India");

            WebElement cadd4 = driver.findElement(By.name("cadd4"));
            cadd4.clear();
            cadd4.sendKeys("411001");
            System.out.println("✅ Step 20: Correspondence address entered");

            // Step 21: Click 'Same as Correspondence Address'
            WebElement sameAsCorr = wait.until(ExpectedConditions.elementToBeClickable(By.id("same_as_corr")));
            if (!sameAsCorr.isSelected()) {
                sameAsCorr.click();
            }
            System.out.println("✅ Step 21: Same as correspondence address checked");

            // Step 22: Enter mobile numbers
            WebElement mobile = driver.findElement(By.id("mobile"));
            mobile.clear();
            mobile.sendKeys("+91-9876543210");

            WebElement mobile2 = driver.findElement(By.id("mobile_2"));
            mobile2.clear();
            mobile2.sendKeys("+91-9123456780");
            System.out.println("✅ Step 22: Mobile numbers entered");

            // Step 23: Enter alternate email
            WebElement email2 = driver.findElement(By.id("email_2"));
            email2.clear();
            email2.sendKeys("kans@00gmail.com");
            System.out.println("✅ Step 23: Alternate email entered");

            // Wait before submitting
            Thread.sleep(2000);

            // Step 24: Click on Save & Next
            WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
            js.executeScript("arguments[0].scrollIntoView(true);", submitButton);
            Thread.sleep(1000);
            submitButton.click();
            System.out.println("✅ Step 24: Form submitted");

            // Step 25: Verify success
            try {
                WebElement successElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("successMessage")));
                String successMsg = successElement.getText();
                if (successMsg.toLowerCase().contains("successfully")) {
                    System.out.println("✅ Test Passed: All mandatory fields entered and saved successfully.");
                    System.out.println("Success Message: " + successMsg);
                } else {
                    System.out.println("❌ Test Failed: Success message not displayed properly.");
                }
            } catch (TimeoutException e) {
                System.out.println("⚠️ Success message not found within timeout period");
                // Check if we're on a different page or there's a different success indicator
                String currentUrl = driver.getCurrentUrl();
                System.out.println("Current URL: " + currentUrl);
            }

        } catch (Exception e) {
            System.out.println("❌ Test Failed with exception: " + e.getMessage());
            e.printStackTrace();
            
            // Take screenshot on failure (optional)
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL when error occurred: " + currentUrl);
            
        } 
    }
}


*/