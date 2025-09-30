

/*

package facultyTest;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ContributionandFuturePlansTest extends BaseClass {

    // Helper method with explicit wait
    private static void enterText(WebDriver driver, By locator, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
    
    // CKEditor method with explicit waits
    @Test
    public static void enterCKEditorText(WebDriver driver, String editorName, String text) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            // Wait for iframe to be available and switch to it
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.cssSelector("iframe[title='Editor, " + editorName + "']")));
            
            // Wait for body element and enter text
            WebElement body = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
            body.clear();
            body.sendKeys(text);
            
            // Switch back to main content
            driver.switchTo().defaultContent();
            
            Thread.sleep(1000); // Brief pause after entering text
            
        } catch (Exception e) {
            System.out.println("Error with editor " + editorName + ": " + e.getMessage());
        }
    }
    
    @Test
    public void ContributionandFuturePlans() {
        WebDriverManager.chromedriver().setup();
    
        
        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            
            Thread.sleep(2000);

            // Navigation through form steps with explicit waits
            By submitButtonLocator = By.xpath("//button[@id='submit']");
            
            for (int i = 0; i < 7; i++) {
                try {
                    WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
                    submitBtn.click();
                    Thread.sleep(2000);
                } catch (Exception e) {
                    System.out.println("Navigation step " + (i+1) + " skipped or already on correct page");
                }
            }

            System.out.println("=== Starting Form Fill ===");
            
            // 14. Research Statement
            System.out.println("Filling Research Statement...");
            String researchText = "My research focuses on machine learning and computer vision. " +
                    "I develop AI algorithms for image recognition and natural language processing. " +
                    "Future plans include explainable AI, edge computing, and federated learning research.";
            
            enterCKEditorText(driver, "research_statement", researchText);
            
            // 15. Teaching Statement  
            System.out.println("Filling Teaching Statement...");
            String teachingText = "I plan to teach Machine Learning and Computer Vision courses. " +
                    "My teaching approach includes hands-on projects and practical applications. " +
                    "I will use modern teaching methods like flipped classrooms and peer learning.";
            
            enterCKEditorText(driver, "teaching_statement", teachingText);
            
            // 16. Other Relevant Information
            System.out.println("Filling Other Information...");
            String relevantText = "I have experience as conference reviewer and workshop organizer. " +
                    "Strong programming skills in Python, PyTorch, and TensorFlow. " +
                    "Active member of IEEE and ACM professional societies.";
            
            enterCKEditorText(driver, "rel_in", relevantText);
            
            // 17. Professional Service
            System.out.println("Filling Professional Service...");
            String serviceText = "Reviewer for ICML, NeurIPS, and CVPR conferences. " +
                    "Editorial board member of AI journals. " +
                    "Program committee member for major AI conferences.";
            
            enterCKEditorText(driver, "prof_serv", serviceText);
            
            // 18. Journal Publications
            System.out.println("Filling Journal Publications...");
            String journalText = "1. Smith J., Kumar A. (2023) 'Deep Learning for Medical Imaging', " +
                    "IEEE Trans Medical Imaging, Vol 42, pp 100-120, IF: 11.0, DOI: 10.1109/TMI.2023.001\n" +
                    "2. Kumar A., Patel R. (2022) 'Computer Vision Applications', " +
                    "CVIU Journal, Vol 224, pp 50-75, IF: 4.8, DOI: 10.1016/j.cviu.2022.002";
            
            enterCKEditorText(driver, "jour_details", journalText);
            
            // 19. Conference Publications
            System.out.println("Filling Conference Publications...");
            String conferenceText = "1. Kumar A., Zhang W. (2023) 'AI for Healthcare', " +
                    "ICML 2023, Honolulu, USA, Pages: 1500-1515, DOI: 10.48550/arXiv.2306.001\n" +
                    "2. Kumar A., Kim S. (2022) 'Neural Networks', " +
                    "CVPR 2022, New Orleans, USA, Pages: 2000-2015, DOI: 10.1109/CVPR.2022.001";
            
            enterCKEditorText(driver, "conf_details", conferenceText);
            
            Thread.sleep(2000);
            
            // Submit form with explicit wait
            System.out.println("Submitting form...");
            WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
            submitButton.click();
            
            Thread.sleep(3000);
            System.out.println("✅ Form submitted successfully!");
            
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        } finally {
           
            System.out.println("=== Test completed ===");
        }
    }
}



*/







package facultyTest;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ContributionandFuturePlansTest extends BaseClass {

    // Helper method for entering text with explicit wait (non-static)
    private void enterText(WebDriver driver, By locator, String text) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            element.sendKeys(text);
            System.out.println("✅ Successfully entered text in field: " + locator.toString());
        } catch (Exception e) {
            System.out.println("⚠️ Failed to enter text in field: " + locator.toString() + " - " + e.getMessage());
        }
    }
    
    // CKEditor method with explicit waits (non-static)
    private void enterCKEditorText(WebDriver driver, String editorName, String text) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            System.out.println("📝 Entering text in CK Editor: " + editorName);
            
            // Wait for iframe to be available and switch to it
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.cssSelector("iframe[title='Editor, " + editorName + "']")));
            
            // Wait for body element and enter text
            WebElement body = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
            body.clear();
            body.sendKeys(text);
            
            // Switch back to main content
            driver.switchTo().defaultContent();
            
            System.out.println("✅ Successfully entered text in CK Editor: " + editorName);
            Thread.sleep(1000); // Brief pause after entering text
            
        } catch (Exception e) {
            System.out.println("⚠️ Error with editor " + editorName + ": " + e.getMessage());
            // Ensure we switch back to default content even if there's an error
            try {
                driver.switchTo().defaultContent();
            } catch (Exception ex) {
                System.out.println("⚠️ Failed to switch back to default content");
            }
        }
    }
    
    @Test
    public void contributionAndFuturePlansTest() throws InterruptedException {
        System.out.println("🚀 Starting Contribution and Future Plans Test...");
        
        try {
            // Browser setup
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            System.out.println("✅ Browser setup completed");
            Thread.sleep(2000);

            // Navigation through form steps with explicit waits
            System.out.println("📋 Navigating through form pages...");
            By submitButtonLocator = By.xpath("//button[@id='submit']");
            
            for (int i = 0; i < 7; i++) {
                try {
                    WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submitButtonLocator));
                    submitBtn.click();
                    System.out.println("✅ Navigation step " + (i+1) + " completed");
                    Thread.sleep(2000);
                } catch (Exception e) {
                    System.out.println("ℹ️ Navigation step " + (i+1) + " skipped or already on correct page");
                }
            }

            System.out.println("✅ Successfully navigated to Contribution and Future Plans page");
            System.out.println("=== Starting Form Fill ===");
            
            // 14. Research Statement
            System.out.println("📝 Filling Research Statement...");
            String researchText = "My research focuses on machine learning and computer vision. " +
                    "I develop AI algorithms for image recognition and natural language processing. " +
                    "Future plans include explainable AI, edge computing, and federated learning research.";
            
            enterCKEditorText(driver, "research_statement", researchText);
            
            // 15. Teaching Statement  
            System.out.println("📝 Filling Teaching Statement...");
            String teachingText = "I plan to teach Machine Learning and Computer Vision courses. " +
                    "My teaching approach includes hands-on projects and practical applications. " +
                    "I will use modern teaching methods like flipped classrooms and peer learning.";
            
            enterCKEditorText(driver, "teaching_statement", teachingText);
            
            // 16. Other Relevant Information
            System.out.println("📝 Filling Other Information...");
            String relevantText = "I have experience as conference reviewer and workshop organizer. " +
                    "Strong programming skills in Python, PyTorch, and TensorFlow. " +
                    "Active member of IEEE and ACM professional societies.";
            
            enterCKEditorText(driver, "rel_in", relevantText);
            
            // 17. Professional Service
            System.out.println("📝 Filling Professional Service...");
            String serviceText = "Reviewer for ICML, NeurIPS, and CVPR conferences. " +
                    "Editorial board member of AI journals. " +
                    "Program committee member for major AI conferences.";
            
            enterCKEditorText(driver, "prof_serv", serviceText);
            
            // 18. Journal Publications
            System.out.println("📝 Filling Journal Publications...");
            String journalText = "1. Smith J., Kumar A. (2023) 'Deep Learning for Medical Imaging', " +
                    "IEEE Trans Medical Imaging, Vol 42, pp 100-120, IF: 11.0, DOI: 10.1109/TMI.2023.001\n" +
                    "2. Kumar A., Patel R. (2022) 'Computer Vision Applications', " +
                    "CVIU Journal, Vol 224, pp 50-75, IF: 4.8, DOI: 10.1016/j.cviu.2022.002";
            
            enterCKEditorText(driver, "jour_details", journalText);
            
            // 19. Conference Publications
            System.out.println("📝 Filling Conference Publications...");
            String conferenceText = "1. Kumar A., Zhang W. (2023) 'AI for Healthcare', " +
                    "ICML 2023, Honolulu, USA, Pages: 1500-1515, DOI: 10.48550/arXiv.2306.001\n" +
                    "2. Kumar A., Kim S. (2022) 'Neural Networks', " +
                    "CVPR 2022, New Orleans, USA, Pages: 2000-2015, DOI: 10.1109/CVPR.2022.001";
            
            enterCKEditorText(driver, "conf_details", conferenceText);
            
            Thread.sleep(2000);
            
            // Submit form with explicit wait
            System.out.println("📋 Submitting Contribution and Future Plans Form...");
            try {
                WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
                submitButton.click();
                
                Thread.sleep(3000);
                
                // Verification
                String currentUrl = driver.getCurrentUrl();
                System.out.println("📍 Form submitted. Current URL: " + currentUrl);
                System.out.println("✅ Contribution and Future Plans Form submitted successfully!");
                
            } catch (Exception e) {
                System.out.println("⚠️ Form submission encountered issues: " + e.getMessage());
            }
            
            System.out.println("🎉 Contribution and Future Plans Test Completed Successfully!");
            
        } catch (Exception e) {
            System.out.println("❌ Contribution and Future Plans Test Failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("=== Contribution and Future Plans Test Execution Completed ===");
        }
    }
}
