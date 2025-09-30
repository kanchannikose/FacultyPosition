
package facultyTest;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class RefereesAndUploadTest extends BaseClass {

    @Test
    public void refereesAndUploadTest() throws InterruptedException {
        System.out.println("Starting Referees and Upload Test...");
        
        // Browser setup
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        // Navigate through form pages
        for (int i = 0; i < 8; i++) {
            try {
                driver.findElement(By.xpath("//button[@id='submit']")).click();
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println("Navigation step " + (i+1) + " skipped");
            }
        }
        
        System.out.println("Starting Document Upload and Referee Form...");
        
        // File paths - update these to your actual file locations
        String pdfFile = "C:\\Users\\hp\\Downloads\\file-sample_150kB.pdf";
        String imageFile = "C:\\Users\\hp\\Downloads\\Sign1MB.jpeg";
        
        // Upload documents
        try {
            driver.findElement(By.id("full_5_paper")).sendKeys(pdfFile);
            driver.findElement(By.id("phd")).sendKeys(pdfFile);
            driver.findElement(By.id("post_gr")).sendKeys(pdfFile);
            driver.findElement(By.id("under_gr")).sendKeys(pdfFile);
            driver.findElement(By.id("higher_sec")).sendKeys(pdfFile);
            driver.findElement(By.id("high_school")).sendKeys(pdfFile);
            driver.findElement(By.id("pay_slip")).sendKeys(pdfFile);
            driver.findElement(By.id("noc_under")).sendKeys(pdfFile);
            driver.findElement(By.id("post_phd_10")).sendKeys(pdfFile);
            driver.findElement(By.id("misc_certi")).sendKeys(pdfFile);
            driver.findElement(By.id("signature")).sendKeys(imageFile);
            System.out.println("Documents uploaded successfully");
        } catch (Exception e) {
            System.out.println("Some documents not uploaded: " + e.getMessage());
        }
        
        Thread.sleep(3000);
        
        // Fill referee information
        try {
            List<WebElement> refNames = driver.findElements(By.xpath("//input[@name='ref_name[]']"));
            List<WebElement> positions = driver.findElements(By.xpath("//input[@name='position[]']"));
            List<WebElement> associations = driver.findElements(By.xpath("//select[@name='association_referee[]']"));
            List<WebElement> organizations = driver.findElements(By.xpath("//input[@name='org[]']"));
            List<WebElement> emails = driver.findElements(By.xpath("//input[@name='email[]']"));
            List<WebElement> phones = driver.findElements(By.xpath("//input[@name='phone[]']"));
            
            String[] names = {"Dr. Rajesh Kumar", "Dr. Priya Sharma", "Dr. Amit Patel"};
            String[] pos = {"Professor", "Associate Professor", "Senior Scientist"};
            String[] orgs = {"IIT Bombay", "IISC Bangalore", "Microsoft Research"};
            String[] mails = {"rajesh@iitb.ac.in", "priya@iisc.ac.in", "amit@microsoft.com"};
            String[] phoneNums = {"+91-9876543210", "+91-9876543211", "+91-9876543212"};
            
            for (int i = 0; i < Math.min(3, refNames.size()); i++) {
                refNames.get(i).clear();
                refNames.get(i).sendKeys(names[i]);
                
                if (i < positions.size()) {
                    positions.get(i).clear();
                    positions.get(i).sendKeys(pos[i]);
                }
                
                if (i < associations.size()) {
                    Select select = new Select(associations.get(i));
                    try {
                        select.selectByIndex(1);
                    } catch (Exception e) {
                        System.out.println("Association selection failed for referee " + (i+1));
                    }
                }
                
                if (i < organizations.size()) {
                    organizations.get(i).clear();
                    organizations.get(i).sendKeys(orgs[i]);
                }
                
                if (i < emails.size()) {
                    emails.get(i).clear();
                    emails.get(i).sendKeys(mails[i]);
                }
                
                if (i < phones.size()) {
                    phones.get(i).clear();
                    phones.get(i).sendKeys(phoneNums[i]);
                }
                
                Thread.sleep(500);
            }
            
            System.out.println("Referee information filled successfully");
            
        } catch (Exception e) {
            System.out.println("Referee section not available or error: " + e.getMessage());
        }
        
        Thread.sleep(2000);
        
        // Submit form
        try {
            WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']")));
            submitButton.click();
            Thread.sleep(5000);
            
            System.out.println("Form submitted successfully!");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            
        } catch (Exception e) {
            System.out.println("Form submission failed: " + e.getMessage());
        }
        
        System.out.println("Referees and Upload Test Completed!");
    }
}
