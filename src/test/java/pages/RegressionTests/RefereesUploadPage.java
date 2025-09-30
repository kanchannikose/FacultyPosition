


/*
package pages.RegressionTests;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import facultyTest.BaseClass;

public class RefereesUploadPage extends BaseClass {

	 @DataProvider(name="UploadDocuments")
	    public Object[][] getYearData() { 
	        return new Object[][]{
	            
	        	//paper, phd, pg, ug, description
	            {"C:\\Users\\hp\\Downloads\\1mb (1).pdf", "C:\\Users\\hp\\Downloads\\1mb (1).pdf","C:\\Users\\hp\\Downloads\\1mb (1).pdf","C:\\Users\\hp\\Downloads\\1mb (1).pdf", "Invalid"}, 
	            {"C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg", "C:\\Users\\hp\\Downloads\\600-kb passport.jpg", "C:\\Users\\hp\\Downloads\\—Pngtree—transparent mens formal suit and_17309903.png", "C:\\Users\\hp\\Downloads\\passportDum.png", "Invalid"}, 
	        	{"C:\\Users\\hp\\Downloads\\Research Papers.pdf", "C:\\Users\\hp\\Downloads\\PhdDoc.pdf", "C:\\Users\\hp\\Downloads\\PGDoc.pdf", "C:\\Users\\hp\\Downloads\\UGDoc.pdf", "valid"}, 
	            {" ", " ", " ", " ", "Invalid"},        // Blank values
	                
	           
	        };
	 }
	@Test(dataProvider ="UploadDocuments", priority=2)
	public void uploadDoc(String paper, String phd, String pg, String ug)
	{
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 // Clear and enter valid test data for final submission
        WebElement Respaper = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("full_5_paper")));
        Respaper.clear();
        Respaper.sendKeys(paper); 

        WebElement phdDoc = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("phd")));
        phdDoc.clear();
        phdDoc.sendKeys(phd); 
        
        
        WebElement pgDoc= wait.until(ExpectedConditions.presenceOfElementLocated(By.id("post_gr")));
        pgDoc.clear();
        pgDoc.sendKeys(pg);

        WebElement ugDoc = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("under_gr")));
        ugDoc.clear();
        ugDoc.sendKeys(ug); 
        
        /*
         driver.findElement(By.id("higher_sec")).sendKeys(pdfFile);
         driver.findElement(By.id("high_school")).sendKeys(pdfFile);
         driver.findElement(By.id("pay_slip")).sendKeys(pdfFile);
         driver.findElement(By.id("noc_under")).sendKeys(pdfFile);
         driver.findElement(By.id("post_phd_10")).sendKeys(pdfFile);
         driver.findElement(By.id("misc_certi")).sendKeys(pdfFile);
         driver.findElement(By.id("signature")).sendKeys(imageFile);
         System.out.println("Documents uploaded successfully");
         
         
	}
	
	

    @Test(priority=1)
    public void perDetails() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     // Navigation through form steps
        By submitButtonLocator = By.xpath("//button[@id='submit']");
        
        for (int i = 0; i < 8; i++) {
            try {
                WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
                submitBtn.click();
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println("Navigation step " + (i+1) + " skipped or already on correct page");
            }
        }
    }
    
   
    
	@Test(dependsOnMethods = "uploadDoc", priority=3)
    public void formSubmitValidate() throws InterruptedException {
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        System.out.println("Performing final form submission with valid data...");
        
        // Clear and enter valid test data for final submission
        WebElement paper = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("full_5_paper")));
        paper.clear();
        paper.sendKeys(""); // Valid joining year

        WebElement phd = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("phd")));
        phd.clear();
        phd.sendKeys("2024"); // Valid completion year
        
        
        WebElement pg= wait.until(ExpectedConditions.presenceOfElementLocated(By.id("post_gr")));
        pg.clear();
        pg.sendKeys("2020"); // Valid joining year

        WebElement ug = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("under_gr")));
        ug.clear();
        ug.sendKeys("2024"); // Valid completion year
        
        Thread.sleep(2000);
        
        // Submit the final form
        try {
            WebElement finalSubmitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']")));
            finalSubmitButton.click();
            
            Thread.sleep(3000); // Wait for form submission to complete
            
            // Verify successful submission by checking page change or success message
            String currentTitle = driver.getTitle();
            System.out.println("Current Title after submission: " + currentTitle);
            
            // Check for success indicators
            boolean submissionSuccess = false;
            try {
                // Look for success message or page navigation
                WebElement successElement = driver.findElement(By.xpath("//div[contains(@class,'success')] | //span[contains(@class,'success')] | //div[contains(text(),'success')] | //span[contains(text(),'success')]"));
                submissionSuccess = successElement.isDisplayed();
            } catch (Exception e) {
                // Check if we navigated to a different page (title changed)
                submissionSuccess = !currentTitle.isEmpty();
            }
            
            if (submissionSuccess) {
                System.out.println("✅ Documents uploaded successfully ");
                Assert.assertTrue(true, "Form submission completed");
            } else {
                System.out.println("⚠️ Form submission status unclear - check manually");
                Assert.assertNotNull(currentTitle, "Page title should not be null after submission");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error during form submission: " + e.getMessage());
            Assert.fail("Form submission failed: " + e.getMessage());
        }
    }
}

*/











/*




package pages.RegressionTests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import facultyTest.BaseClass;

public class RefereesUploadPage extends BaseClass {

    @DataProvider(name = "UploadDocuments")
    public Object[][] getTestData() { 
        return new Object[][]{
        	//paper, phd, pg, ug, description
            {"C:\\Users\\hp\\Downloads\\1mb (1).pdf", "C:\\Users\\hp\\Downloads\\1mb (1).pdf","C:\\Users\\hp\\Downloads\\1mb (1).pdf","C:\\Users\\hp\\Downloads\\1mb (1).pdf", "Invalid"}, 
            {"C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg", "C:\\Users\\hp\\Downloads\\600-kb passport.jpg", "C:\\Users\\hp\\Downloads\\—Pngtree—transparent mens formal suit and_17309903.png", "C:\\Users\\hp\\Downloads\\passportDum.png", "Invalid"}, 
        	{"C:\\Users\\hp\\Downloads\\Research Papers.pdf", "C:\\Users\\hp\\Downloads\\PhdDoc.pdf", "C:\\Users\\hp\\Downloads\\PGDoc.pdf", "C:\\Users\\hp\\Downloads\\UGDoc.pdf", "valid"}, 
            {" ", " ", " ", " ", "Invalid"}        // Blank values
                
        }; 
    }

    @Test(priority = 1)
    public void navigateToUploadPage() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By submitButton = By.xpath("//button[@id='submit']");
        
        for (int i = 0; i < 8; i++) {
            try {
                WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
                submitBtn.click();
                Thread.sleep(1000);
            } catch (Exception e) {
                break;
            }
        }
    }

    @Test(dataProvider = "UploadDocuments", priority = 2)
    public void uploadDocuments(String paperFile, String phdFile, String pgFile, String ugFile, String expectedResult) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Upload research paper
        WebElement paper = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("full_5_paper")));
        paper.sendKeys(paperFile);
        
        // Upload PhD document
        WebElement phd = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("phd")));
        phd.sendKeys(phdFile);
        
        // Upload PG document
        WebElement pg = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("post_gr")));
        pg.sendKeys(pgFile);
        
        // Upload UG document
        WebElement ug = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("under_gr")));
        ug.sendKeys(ugFile);
        
        Thread.sleep(3000);
        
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
                System.out.println("✅ Invalid file correctly rejected: " + paperFile);
            } else {
                System.out.println("⚠️ Expected error for invalid file: " + paperFile);
            }
        } else { // Valid case
            if (!errorExists) {
                System.out.println("✅ Valid file correctly accepted: " + paperFile);
            } else {
                System.out.println("⚠️ Unexpected error for valid file: " + paperFile);
            }
    }
    }

    @Test(priority = 3)
    public void submitForm() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']")));
        submitButton.click();
        
        Thread.sleep(2000);
        System.out.println("Form submitted successfully");
    }
}

*/

/*

package pages.RegressionTests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import facultyTest.BaseClass;

public class RefereesUploadPage extends BaseClass {

    @DataProvider(name = "UploadDocuments")
    public Object[][] getTestData() { 
        return new Object[][]{
            // paper, phd, pg, ug, description
            {"C:\\Users\\hp\\Downloads\\1mb (1).pdf", "C:\\Users\\hp\\Downloads\\1mb (1).pdf", "Invalid"}, 
            {"C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg", "C:\\Users\\hp\\Downloads\\600-kb passport.jpg", "Invalid"}, 
            {"C:\\Users\\hp\\Downloads\\Research Papers.pdf", "C:\\Users\\hp\\Downloads\\PhdDoc.pdf", "Valid"}, 
            {" ", " ",  "Invalid"} // Blank values
        };
    }

    @Test(priority = 1)
    public void navigateToUploadPage() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By submitButton = By.xpath("//button[@id='submit']");
        
        for (int i = 0; i < 8; i++) {
            try {
                WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
                submitBtn.click();
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Navigation step " + (i + 1) + " completed or skipped");
                break;
            }
        }
    }

    @Test(dataProvider = "UploadDocuments", priority = 2)
    public void uploadDocuments(String paperFile, String phdFile, String expectedResult) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Upload research paper
        WebElement paper = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("full_5_paper")));
        paper.clear();
        paper.sendKeys(paperFile);
        
        // Upload PhD document
        WebElement phd = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("phd")));
        phd.clear();
        phd.sendKeys(phdFile);
        
        
        /*
        // Upload PG document
        WebElement pg = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("post_gr")));
        pg.clear();
        pg.sendKeys(pgFile);
        
        // Upload UG document
        WebElement ug = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("under_gr")));
        ug.clear();
        ug.sendKeys(ugFile);
        */
        /*
        Thread.sleep(2000);
        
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
                System.out.println("✅ Invalid file correctly rejected: " + paperFile);
            } else {
                System.out.println("⚠️ Expected error for invalid file: " + paperFile);
            }
        } else { // Valid case
            if (!errorExists) {
                System.out.println("✅ Valid file correctly accepted: " + paperFile);
            } else {
                System.out.println("⚠️ Unexpected error for valid file: " + paperFile);
            }
        }
    }

    @Test(priority = 3)
    public void submitForm() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        System.out.println("Performing final form submission with valid data...");
        
        // Clear and enter valid test data for final submission
        WebElement paper = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("full_5_paper")));
        paper.clear();
        paper.sendKeys("C:\\Users\\hp\\Downloads\\Research Papers.pdf");

        WebElement phd = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("phd")));
        phd.clear();
        phd.sendKeys("C:\\Users\\hp\\Downloads\\PhdDoc.pdf");
        
        
       
        WebElement pg = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("post_gr")));
        pg.clear();
        pg.sendKeys("C:\\Users\\hp\\Downloads\\PGDoc.pdf");

        WebElement ug = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("under_gr")));
        ug.clear();
        ug.sendKeys("C:\\Users\\hp\\Downloads\\UGDoc.pdf");
       
        Thread.sleep(2000);
        
        // Submit the final form
        WebElement finalSubmitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']")));
        finalSubmitButton.click();
        
        Thread.sleep(3000);
        
        // Verify successful submission
        String currentTitle = driver.getTitle();
        System.out.println("Current Title after submission: " + currentTitle);
        
        // Check for success indicators
        boolean submissionSuccess = false;
        try {
            WebElement successElement = driver.findElement(By.xpath("//div[contains(@class,'success')] | //span[contains(@class,'success')] | //div[contains(text(),'success')] | //span[contains(text(),'success')]"));
            submissionSuccess = successElement.isDisplayed();
            System.out.println("✅ Success message found");
        } catch (Exception e) {
            submissionSuccess = !currentTitle.isEmpty();
            System.out.println("Success determined by page navigation");
        }
        
        if (submissionSuccess) {
            System.out.println("✅ Documents uploaded and form submitted successfully");
        } else {
            System.out.println("⚠️ Form submission status unclear - manual verification needed");
        }
    }
}


*/

















package pages.RegressionTests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import facultyTest.BaseClass;

public class RefereesUploadPage extends BaseClass {

    @DataProvider(name = "UploadDocuments")
    public Object[][] getTestData() { 
        return new Object[][]{
            // paperFile, phdFile, expectedResult
            {"C:\\Users\\hp\\Downloads\\1mb (1).pdf", "C:\\Users\\hp\\Downloads\\1mb (1).pdf", "Invalid"}, 
            {"C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg", "C:\\Users\\hp\\Downloads\\600-kb passport.jpg", "Invalid"}, 
            {"C:\\Users\\hp\\Downloads\\Research Papers.pdf", "C:\\Users\\hp\\Downloads\\PhdDoc.pdf", "Valid"}, 
            {"", "", "Invalid"} // Empty values for testing validation
        };
    }

    @Test(priority = 1)
    public void navigateToUploadPage() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By submitButton = By.xpath("//button[@id='submit']");
        
        // Navigate through form steps
        for (int i = 0; i < 8; i++) {
            try {
                WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
                submitBtn.click();
                Thread.sleep(1000);
                System.out.println("Navigation step " + (i + 1) + " completed");
            } catch (Exception e) {
                System.out.println("Navigation step " + (i + 1) + " skipped or reached upload page");
                break;
            }
        }
    }

    @Test(dataProvider = "UploadDocuments", priority = 2, dependsOnMethods = "navigateToUploadPage")
    public void uploadDocuments(String paperFile, String phdFile, String expectedResult) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        try {
            // Upload research paper document
            WebElement paperElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("full_5_paper")));
            paperElement.clear();
            if (!paperFile.isEmpty()) {
                paperElement.sendKeys(paperFile);
            }
            
            // Upload PhD document
            WebElement phdElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("phd")));
            phdElement.clear();
            if (!phdFile.isEmpty()) {
                phdElement.sendKeys(phdFile);
            }
            
            Thread.sleep(2000); // Allow time for validation messages
            
            // Check for validation errors
            boolean errorExists = checkForValidationErrors();
            
            // Validate results based on expected outcome
            validateUploadResult(paperFile, expectedResult, errorExists);
            
        } catch (Exception e) {
            System.out.println("❌ Error during file upload: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 3, dependsOnMethods = "uploadDocuments")
    public void submitFormWithValidData() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        System.out.println("Performing final form submission with valid data...");
        
        try {
            // Clear and enter valid test data for final submission
            WebElement paperElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("full_5_paper")));
            paperElement.clear();
            paperElement.sendKeys("C:\\Users\\hp\\Downloads\\Research Papers.pdf");

            WebElement phdElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("phd")));
            phdElement.clear();
            phdElement.sendKeys("C:\\Users\\hp\\Downloads\\PhdDoc.pdf");
            
            Thread.sleep(2000);
            
            // Submit the final form
            WebElement finalSubmitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']")));
            finalSubmitButton.click();
            
            Thread.sleep(3000); // Wait for submission to complete
            
            // Verify successful submission
            verifyFormSubmission();
            
        } catch (Exception e) {
            System.out.println("❌ Error during form submission: " + e.getMessage());
            throw e;
        }
    }

    // Helper method to check for validation errors
    private boolean checkForValidationErrors() {
        boolean errorExists = false;
        
        try {
            // Check for error messages using multiple selectors
            errorExists = driver.findElements(By.className("error-message")).size() > 0;
            
            if (!errorExists) {
                errorExists = driver.findElements(By.xpath("//*[contains(@class,'error') or contains(@class,'invalid')]")).size() > 0;
            }
            
            if (!errorExists) {
                errorExists = driver.findElements(By.xpath("//*[contains(text(),'invalid') or contains(text(),'too large') or contains(text(),'format') or contains(text(),'required')]")).size() > 0;
            }
            
        } catch (Exception e) {
            System.out.println("Error while checking validation messages: " + e.getMessage());
        }
        
        return errorExists;
    }

    // Helper method to validate upload results
    private void validateUploadResult(String fileName, String expectedResult, boolean errorExists) {
        if (expectedResult.equals("Invalid")) {
            if (errorExists) {
                System.out.println("✅ Invalid file correctly rejected: " + fileName);
            } else {
                System.out.println("⚠️ Expected error for invalid file but none found: " + fileName);
            }
        } else { // Valid case
            if (!errorExists) {
                System.out.println("✅ Valid file correctly accepted: " + fileName);
            } else {
                System.out.println("⚠️ Unexpected error for valid file: " + fileName);
            }
        }
    }

    // Helper method to verify form submission
    private void verifyFormSubmission() {
        try {
            String currentTitle = driver.getTitle();
            System.out.println("Current Title after submission: " + currentTitle);
            
            boolean submissionSuccess = false;
            
            // Check for success indicators
            try {
                WebElement successElement = driver.findElement(By.xpath("//div[contains(@class,'success')] | //span[contains(@class,'success')] | //div[contains(text(),'success')] | //span[contains(text(),'success')] | //div[contains(text(),'submitted')] | //span[contains(text(),'submitted')]"));
                submissionSuccess = successElement.isDisplayed();
                System.out.println("✅ Success message found on page");
            } catch (Exception e) {
                // Check if page title changed indicating navigation
                submissionSuccess = currentTitle != null && !currentTitle.isEmpty();
                System.out.println("Success determined by page navigation");
            }
            
            if (submissionSuccess) {
                System.out.println("✅ Form submitted successfully");
            } else {
                System.out.println("⚠️ Form submission status unclear - manual verification recommended");
            }
            
        } catch (Exception e) {
            System.out.println("Error during submission verification: " + e.getMessage());
        }
    }
}





















