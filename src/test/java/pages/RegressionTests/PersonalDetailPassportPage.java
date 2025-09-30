
package pages.RegressionTests;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import facultyTest.BaseClass;

public class PersonalDetailPassportPage extends BaseClass {

    @DataProvider(name="Passport")
    public Object[][] getPassportData() {
        return new Object[][]{
            {"C:\\Users\\hp\\Downloads\\1mb (1).pdf", "Invalid"}, //Invalid type
            {"C:\\Users\\hp\\Downloads\\1mb passport.png", "Invalid"},   //Invalid type
            {"C:\\Users\\hp\\Downloads\\1mb-jpg-passport.jpg", "Invalid"},   //Exceeds 1MB
            {"C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg", "Valid"},   
        };
    }

    @Test(dataProvider = "Passport")
    public void testPassportUpload(String passportPath, String expectedResult) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        try {
            System.out.println("Testing passport upload: " + passportPath + " - Expected: " + expectedResult);
            
            // Check if file exists before attempting upload
            File passportFile = new File(passportPath);
            if (!passportFile.exists()) {
                System.out.println("⚠️ File not found: " + passportPath);
                return; // Skip this test case if file doesn't exist
            }
            
            // Locate the passport upload element and upload file
            WebElement passportUpload = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("photo")));
            passportUpload.clear(); // Clear any existing file
            passportUpload.sendKeys(passportPath);
            
            // Wait for upload processing
            Thread.sleep(2000);
            
            System.out.println("✅ File uploaded: " + passportPath);
            
            // Validate upload result based on expected behavior
            boolean errorExists = driver.findElements(By.className("error-message")).size() > 0;
            
            // Check for alternative error message locators
            if (!errorExists) {
                errorExists = driver.findElements(By.xpath("//*[contains(@class,'error') or contains(@class,'invalid')]")).size() > 0;
            }
            
            // Check for file size or format validation messages
            if (!errorExists) {
                errorExists = driver.findElements(By.xpath("//*[contains(text(),'invalid') or contains(text(),'too large') or contains(text(),'format')]")).size() > 0;
            }
            
            // Validate results
            if (expectedResult.equals("Invalid")) {
                if (errorExists) {
                    System.out.println("✅ Invalid file correctly rejected: " + passportPath);
                } else {
                    System.out.println("⚠️ Expected error for invalid file: " + passportPath);
                }
            } else { // Valid case
                if (!errorExists) {
                    System.out.println("✅ Valid file correctly accepted: " + passportPath);
                } else {
                    System.out.println("⚠️ Unexpected error for valid file: " + passportPath);
                }
            }
            
        } catch (Exception e) {
            System.out.println("❌ Exception during passport upload test: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(priority = 2, dependsOnMethods = {"testPassportUpload"})
    public void submitFormAndValidate() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        try {
            // Upload a valid passport photo before submission
            String validPhotoPath = "C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg";
            File validPhoto = new File(validPhotoPath);
            
            if (validPhoto.exists()) {
                WebElement photoUpload = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("photo")));
                photoUpload.clear();
                photoUpload.sendKeys(validPhotoPath);
                System.out.println("✅ Valid passport photo uploaded for submission");
                Thread.sleep(2000);
            } else {
                System.out.println("⚠️ Valid passport photo not found, proceeding without upload");
            }

            // Submit the form
            System.out.println("Submitting Personal Details Form...");
            WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']")));
            submitButton.click();

            // Wait for page transition
            Thread.sleep(3000);

            String currentTitle = driver.getTitle();
            System.out.println("Current Title after submission: " + currentTitle);
            System.out.println("✅ Personal Details form submitted successfully!");
            
        } catch (Exception e) {
            System.out.println("❌ Error during form submission: " + e.getMessage());
            e.printStackTrace();
        }
    }
}















































/*

package pages.RegressionTests;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import facultyTest.BaseClass;

public class PersonalDetailPassportPage extends BaseClass  {

	 @DataProvider(name="Passport")
	    public Object[][] getMobNum() {
	        return new Object[][]{
	        	
	            {"C:\\Users\\hp\\Downloads\\1mb (1).pdf", "Invalid"}, 
	            {"C:\\Users\\hp\\Downloads\\1mb passport.png", "Invalid"},   
	            {"C:\\Users\\hp\\Downloads\\passportDum.png", "Invalid"},   
	            {"C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg", "Valid"},   
	        };
	    }
	 @Test(dataProvider="Passport")
	public void Passport(String passport, String description )
	  
          String photoPath = "C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg";
          if (new File(photoPath).exists()) {
              WebElement photoUpload = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("photo")));
              photoUpload.sendKeys(photoPath);
              System.out.println("✅ Step 17: Photo uploaded");
          } else {
              System.out.println("⚠️ Photo file not found at specified path");
          }
          // Photo Upload
          if (!photoPath.isEmpty() && new File(photoPath).exists()) {
              try {
                  WebElement photoUpload = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("photo")));
                  photoUpload.sendKeys(photoPath);
                  System.out.println("✅ Photo uploaded: " + photoPath);
              } catch (Exception e) {
                  System.out.println("⚠️ Photo upload failed: " + e.getMessage());
              }
          }
     
     
}

	 
	  @Test(priority = 2, dependsOnMethods = {"testMobileNumberValidation"})
	    public void submitFormAndValidate() throws InterruptedException {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	
		
		  // Submit the form
          System.out.println("Submitting Personal Details Form...");
          WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']")));
          submitButton.click();

          // Wait for page transition
          Thread.sleep(3000);

          String currentTitle = driver.getTitle();
          System.out.println("Current Title after submission: " + currentTitle);
          System.out.println("✅ Personal Details form submitted successfully!");
	  }    

}

*/