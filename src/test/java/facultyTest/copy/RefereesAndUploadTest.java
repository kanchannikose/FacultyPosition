package facultyTest.copy;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

public class RefereesAndUploadTest {

    // Helper method for entering text with explicit wait
    private static void enterText(WebDriver driver, By locator, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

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

            System.out.println("=== Starting Referees and Upload Form ===");

            // ==========================================
            // 20. FILE UPLOADS SECTION
            // ==========================================
            System.out.println("Uploading Documents...");

            // Note: Replace with actual file paths
            String pdfFilePath12mb = "C:\\Users\\hp\\Downloads\\11mb.pdf";
            String pdfFilePath150kb ="C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf";
            String pdfFilePath1mb = "C:\\Users\\hp\\Downloads\\1mb (1).pdf";
            String  pdfFilePath8mb = "C:\\Users\\hp\\Downloads\\7mb.pdf";
            String imageFilePath1mb = "C:\\Users\\hp\\Downloads\\Sign1MB.jpeg";

            // Wait for file upload section to be visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("full_5_paper")));

            // Upload 5 Best Research Papers
            WebElement researchPapersUpload = driver.findElement(By.id("full_5_paper"));
            researchPapersUpload.sendKeys(pdfFilePath12mb);

            // Upload PhD Certificate
            WebElement phdUpload = driver.findElement(By.id("phd"));
            phdUpload.sendKeys(pdfFilePath150kb);

            // Upload PG Documents
            WebElement pgUpload = driver.findElement(By.id("post_gr"));
            pgUpload.sendKeys(pdfFilePath150kb);

            // Upload UG Documents
            WebElement ugUpload = driver.findElement(By.id("under_gr"));
            ugUpload.sendKeys(pdfFilePath1mb);

            // Upload 12th/HSC Documents
            WebElement hscUpload = driver.findElement(By.id("higher_sec"));
            hscUpload.sendKeys(pdfFilePath1mb);

            // Upload 10th/SSC Documents
            WebElement sscUpload = driver.findElement(By.id("high_school"));
            sscUpload.sendKeys(pdfFilePath150kb);

            // Upload Pay Slip
            WebElement paySlipUpload = driver.findElement(By.id("pay_slip"));
            paySlipUpload.sendKeys(pdfFilePath150kb);

            // Upload NOC Undertaking
            WebElement nocUpload = driver.findElement(By.id("noc_under"));
            nocUpload.sendKeys(pdfFilePath1mb);

            // Upload Post-PhD Experience
            WebElement postPhdUpload = driver.findElement(By.id("post_phd_10"));
            postPhdUpload.sendKeys(pdfFilePath8mb);

            // Upload Miscellaneous Certificates
            WebElement miscUpload = driver.findElement(By.id("misc_certi"));
            miscUpload.sendKeys(pdfFilePath8mb);

            // Upload Signature (Image file)
            WebElement signatureUpload = driver.findElement(By.id("signature"));
            signatureUpload.sendKeys(imageFilePath1mb);

            Thread.sleep(3000);

        
            // ==========================================
         // 22. REFEREES SECTION
            // ==========================================
            System.out.println("Filling Referee Information...");

            // Wait for referee table to be visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("acde")));

            // Get all referee input fields using Lists
            List<WebElement> refNames = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//input[@name='ref_name[]']")));
            List<WebElement> positions = driver.findElements(By.xpath("//input[@name='position[]']"));
            List<WebElement> associations = driver.findElements(By.xpath("//select[@name='association_referee[]']"));
            List<WebElement> organizations = driver.findElements(By.xpath("//input[@name='org[]']"));
            List<WebElement> emails = driver.findElements(By.xpath("//input[@name='email[]']"));
            List<WebElement> phones = driver.findElements(By.xpath("//input[@name='phone[]']"));

            // Referee data arrays
            String[] refereeNames = {"Dr. Rajesh Kumar", "Dr. Priya Sharma", "Dr. Amit Patel"};
            String[] refereePositions = {"Professor", "Associate Professor", "Senior Scientist"};
            String[] refereeAssociations = {"Thesis Supervisor", "Research Collaborator", "Postdoc Supervisor"};
            String[] refereeOrgs = {"IIT Bombay", "IISC Bangalore", "Microsoft Research India"};
            String[] refereeEmails = {"rajesh.kumar@iitb.ac.in", "priya.sharma@iisc.ac.in", "amit.patel@microsoft.com"};
            String[] refereePhones = {"+91-9876543210", "+91-9876543211", "+91-9876543212"};

            // Fill referee information using list indices
            for (int i = 0; i < Math.min(3, refNames.size()); i++) {
                System.out.println("Filling Referee " + (i + 1) + "...");
                
                // Clear and fill name
                refNames.get(i).clear();
                refNames.get(i).sendKeys(refereeNames[i]);
                
                // Clear and fill position
                positions.get(i).clear();
                positions.get(i).sendKeys(refereePositions[i]);
                
                // Select association
                Select associationSelect = new Select(associations.get(i));
                associationSelect.selectByVisibleText(refereeAssociations[i]);
                
                // Clear and fill organization
                organizations.get(i).clear();
                organizations.get(i).sendKeys(refereeOrgs[i]);
                
                // Clear and fill email
                emails.get(i).clear();
                emails.get(i).sendKeys(refereeEmails[i]);
                
                // Clear and fill phone
                phones.get(i).clear();
                phones.get(i).sendKeys(refereePhones[i]);
                
                Thread.sleep(500); // Brief pause between referees
            }

            Thread.sleep(2000);

            // ==========================================
            // FORM SUBMISSION
            // ==========================================
            System.out.println("Submitting Referees and Upload Form...");

            // Scroll to submit button
            WebElement submitButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id='submit']")));
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
            Thread.sleep(1000);

            // Click submit
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']"))).click();
            Thread.sleep(5000);

            // Verification
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Form submitted. Current URL: " + currentUrl);
            System.out.println("✅ Referees and Upload Test Completed Successfully!");

        } catch (Exception e) {
            System.out.println("❌ Test Failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // driver.quit();
            System.out.println("=== Test Execution Completed ===");
        }
    }
}
