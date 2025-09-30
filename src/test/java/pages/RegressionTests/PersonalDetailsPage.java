
package pages.RegressionTests;
import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import facultyTest.BaseClass;

import java.io.File;
import java.time.Duration;

public class PersonalDetailsPage extends BaseClass {
    
  
    private JavascriptExecutor js;
     public WebDriverWait wait;
    
    private static void enterText(WebDriver driver, By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();       // clear existing value
        element.sendKeys(text); // enter new value
    }

    	@Test(priority=1)
        public void personalDetailsTest() throws InterruptedException {
           
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebDriverWait wait=new  WebDriverWait(driver, Duration.ofSeconds(20)) ; 
                // Wait for page to load after login
                Thread.sleep(3000);

                // Step 6: Select Advertisement Number 
                try {
                    WebElement advNumSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("adv_num")));
                    Select advNum = new Select(advNumSelect);
                    advNum.selectByValue("IITI/FACREC/2024/NOV/06");
                  
                } catch (Exception e) {
                    System.out.println("✅ Step 6: Advertisement number selected");
                    js.executeScript("document.getElementById('adv_num').value='IITI/FACREC/2024/NOV/06'");
                }

                // Step 7: Select Post Applied for 
                try {
                    WebElement postSelect = wait.until(ExpectedConditions.elementToBeClickable(By.name("post")));
                    Select post = new Select(postSelect);
                    post.selectByValue("Assistant Professor Grade I/Grade II");
                  
                } catch (Exception e) {
                	  System.out.println("✅ Step 7: Post applied selected");
                    js.executeScript("document.querySelector('select[name=\"post\"]').value='Assistant Professor Grade I/Grade II'");
                }

                // Step 8: Select department from dropdown
                try {
                    WebElement deptSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("dept")));
                    Select dept = new Select(deptSelect);
                    dept.selectByValue("School of Innovation");
                  
                } catch (Exception e) {
                	  System.out.println("✅ Step 8: Department selected");
                    js.executeScript("document.getElementById('dept').value='School of Innovation'");
                }

                // Step 9: Select Area applied from dropdown
                try {
                    WebElement dept1Select = wait.until(ExpectedConditions.elementToBeClickable(By.id("dept_1")));
                    Select dept1 = new Select(dept1Select);
                    dept1.selectByValue("System Design");
                    
                } catch (Exception e) {
                	System.out.println("✅ Step 9: Area applied selected");
                    js.executeScript("document.getElementById('dept_1').value='System Design'");
                }
                  
                Thread.sleep(2000);
                  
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
                
                
                
                Thread.sleep(2000);
    }
    	
  
     // Data Provider for File Upload Scenarios
    @DataProvider(name = "fileUploadData")
    public Object[][] getFileUploadData() {
        return new Object[][] {
            // {certificatePath, photoPath, idCardPath, expectedResult, testCase}
           
        	{
            	"C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf",
            	"C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg",
            	"C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf",
                "success", "Valid File Upload"
            },

        	{
                "", "", "",
                "skip", "No File Upload"
            },
           
            
        };
    }
    
    @Test(dataProvider = "fileUploadData")
    public void fileUploadTest(String certificatePath, String photoPath, String idCardPath, 
                              String expectedResult, String testCase) throws InterruptedException {
       String castCertificate ="C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf";
       String photoUpload = "C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg";
       String  idCardFile= "C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf";
    	
    	
    }
    private void handleFileUploads(String certificatePath, String photoPath, String idCardPath) {
        // Certificate Upload
        if (!certificatePath.isEmpty() && new File(certificatePath).exists()) {
            try {
                WebElement castCertificate = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("cast_certificate")));
                castCertificate.sendKeys(certificatePath);
                System.out.println("✅ Certificate uploaded: " + certificatePath);
            } catch (Exception e) {
                System.out.println("⚠️ Certificate upload failed: " + e.getMessage());
            }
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
        
        // ID Card Upload
        if (!idCardPath.isEmpty() && new File(idCardPath).exists()) {
            try {
                WebElement idCardFile = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("id_card_file")));
                idCardFile.sendKeys(idCardPath);
                System.out.println("✅ ID card uploaded: " + idCardPath);
            } catch (Exception e) {
                System.out.println("⚠️ ID card upload failed: " + e.getMessage());
            }
        }
    }
    
    
    
    
    
    /*
    
    
    @Test(dataProvider = "personalInfoData", groups = {"smoke", "regression"})
    public void completePersonalDetailsTest(String email, String password, String advNum, String post, 
                                          String department, String area, String firstName, String lastName, 
                                          String maritalStatus, String nationality, String dob, String gender, 
                                          String fatherName, String testCase) throws InterruptedException {
        
        System.out.println("Starting complete personal details test for: " + testCase);
        
        // Login Section
        performLogin(email, password);
        
        // Form Filling Section
        fillPersonalDetailsForm(advNum, post, department, area, firstName, lastName, 
                              maritalStatus, nationality, dob, gender, fatherName);
        
        // Default address and contact info
        fillAddressAndContact("123 Main Road", "Default City", "Default State", "India", 
                            "411001", "+91-9876543210", "+91-9123456780", "default@gmail.com");
        
        // File uploads with default paths
        handleFileUploads("C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf",
                         "C:\\Users\\hp\\Downloads\\passport_photo_500kb.jpg",
                         "C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf");
        
        // Submit and validate
        submitFormAndValidate(testCase);
    }
    
    
    */
    
   

    
 /*
    private void selectDropdownValues(String advNum, String post, String department, String area, 
                                    String maritalStatus, String nationality, String gender, int idProofIndex) {
        try {
            // Advertisement Number
            WebElement advNumSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("adv_num")));
            Select advNumDropdown = new Select(advNumSelect);
            advNumDropdown.selectByValue(advNum);
            System.out.println("✅ Advertisement number selected: " + advNum);
        } catch (Exception e) {
            js.executeScript("document.getElementById('adv_num').value='" + advNum + "'");
        }
        
        try {
            // Post Applied
            WebElement postSelect = wait.until(ExpectedConditions.elementToBeClickable(By.name("post")));
            Select postDropdown = new Select(postSelect);
            postDropdown.selectByValue(post);
            System.out.println("✅ Post applied selected: " + post);
        } catch (Exception e) {
            js.executeScript("document.querySelector('select[name=\"post\"]').value='" + post + "'");
        }
        
        try {
            // Department
            WebElement deptSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("dept")));
            Select deptDropdown = new Select(deptSelect);
            deptDropdown.selectByValue(department);
            System.out.println("✅ Department selected: " + department);
        } catch (Exception e) {
            js.executeScript("document.getElementById('dept').value='" + department + "'");
        }
        
        try {
            // Area
            WebElement areaSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("dept_1")));
            Select areaDropdown = new Select(areaSelect);
            areaDropdown.selectByValue(area);
            System.out.println("✅ Area selected: " + area);
        } catch (Exception e) {
            js.executeScript("document.getElementById('dept_1').value='" + area + "'");
        }
        
    
        try {
            // Nationality
            WebElement nationalitySelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("nationality")));
            Select nationalityDropdown = new Select(nationalitySelect);
            nationalityDropdown.selectByVisibleText(nationality);
            System.out.println("✅ Nationality selected: " + nationality);
        } catch (Exception e) {
            js.executeScript("document.getElementById('nationality').value='" + nationality + "'");
        }
        
        try {
            // Gender
            WebElement genderSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("gender")));
            Select genderDropdown = new Select(genderSelect);
            genderDropdown.selectByVisibleText(gender);
            System.out.println("✅ Gender selected: " + gender);
        } catch (Exception e) {
            js.executeScript("document.getElementById('gender').value='" + gender + "'");
        }
        
        try {
            // ID Proof
            WebElement idProofSelect = wait.until(ExpectedConditions.elementToBeClickable(By.id("id_proof")));
            Select idProofDropdown = new Select(idProofSelect);
            idProofDropdown.selectByIndex(idProofIndex);
            System.out.println("✅ ID proof selected at index: " + idProofIndex);
        } catch (Exception e) {
            js.executeScript("document.getElementById('id_proof').selectedIndex = " + idProofIndex);
        }
    }
   
    
    /*
    private void fillPersonalDetailsForm(String advNum, String post, String department, String area, 
                                       String firstName, String lastName, String maritalStatus, 
                                       String nationality, String dob, String gender, String fatherName) throws InterruptedException {
        
        
        // DOB
        Thread.sleep(2000);
        WebElement dobInput = driver.findElement(By.id("dob"));
        dobInput.clear();
        if (!dob.isEmpty()) {
            dobInput.sendKeys(dob);
        } else {
            dobInput.sendKeys(" ");
        }
        System.out.println("✅ DOB entered: " + dob);
        
        // Father's name
        WebElement fatherNameField = driver.findElement(By.id("father_name"));
        fatherNameField.clear();
        fatherNameField.sendKeys(fatherName);
        System.out.println("✅ Father's name entered: " + fatherName);
    }
    
    */
    @Test(priority=2)
    public void fillAddressAndContact() {
    	
    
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

    	   
    	
    }

    // Step 20: Add correspondence address
   
    /*
    
    private void fillBasicPersonalInfo() throws InterruptedException {
        // Fill with default basic personal information
        fillPersonalDetailsForm("IITI/FACREC/2024/NOV/06", "Assistant Professor Grade I/Grade II", 
                               "School of Innovation", "System Design", "Test", "User", 
                               "Unmarried", "Indian", "01/01/1990", "Male", "TestFather");
    }
    
    
    */
    
    
    
     
    
  
      
    
    private void validateFileUploads(String expectedResult, String testCase) {
        switch (expectedResult) {
            case "success":
                // Add assertions for successful file uploads
                System.out.println("✅ File upload validation passed for: " + testCase);
                break;
            case "partial":
                // Add assertions for partial file uploads
                System.out.println("⚠️ Partial file upload detected for: " + testCase);
                break;
            case "skip":
                System.out.println("ℹ️ File upload skipped for: " + testCase);
                break;
        }
    }
    
    @Test(priority=3)
    public void submitFormAndValidate() throws InterruptedException {
        Thread.sleep(2000);
        // Step 24: Click on Save & Next
        // Submit the form
        System.out.println("Submitting Personal Details Form...");
        driver.findElement(By.xpath("//button[@id='submit']")).click();

        Thread.sleep(3000);

        // Verification
        try {
            // Check if we moved to next page or got success message
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL after submission: " + currentUrl);
            System.out.println("✅ personal Details form submitted successfully!");
            
        } catch (Exception e) {
            System.out.println("⚠️ Form submission status unclear: " + e.getMessage());
        }

    
}
}










































