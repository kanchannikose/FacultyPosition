

package facultyTest;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class EmploymentDetailsTest extends BaseClass {
	 // Helper method for entering text safely
    private static void enterText(WebDriver driver, By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();
        
        element.sendKeys(text);
	 }
    @Test
    public void employmentDetailsTest() throws InterruptedException {
        System.out.println("Starting Employment Details Test...");
        
        // Setup browser
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Navigate to Employment Details page
        driver.findElement(By.xpath("//button[@id='submit']")).click(); // Personal Details
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@id='submit']")).click(); // Academic Details  
        Thread.sleep(2000);
        
        System.out.println("Filling Employment Details Form...");
        
        // Present Employment Details
        driver.findElement(By.xpath("//input[@id='pres_emp_position']")).sendKeys("Senior Software Engineer");
        driver.findElement(By.xpath("//input[@id='pres_emp_employer']")).sendKeys("Tech Solutions Pvt Ltd");
        
        Select statusDropdown = new Select(driver.findElement(By.xpath("//select[@id='pres_status']")));
        statusDropdown.selectByValue("Private");
        // A) Present Employment Section
        enterText(driver, By.xpath("//input[@id='pres_emp_position']"), "Senior Software Engineer");
        enterText(driver, By.xpath("//input[@id='pres_emp_employer']"), "Tech Solutions Pvt Ltd");
        
        // Status dropdown
        Select statusDropdown1 = new Select(driver.findElement(By.xpath("//select[@id='pres_status']")));
        statusDropdown1.selectByValue("Private");
        
        enterText(driver, By.xpath("//input[@id='pres_emp_doj']"), "15/01/2020");
        enterText(driver, By.xpath("//input[@id='pres_emp_dol']"), "Ongoing");
        
        Thread.sleep(2000); // Wait for duration calculation
        
        // B) Employment History - Add Details
     //   driver.findElement(By.xpath("//button[@id='add_more_exp']")).click();
        Thread.sleep(2000);
        
        enterText(driver, By.xpath("//input[@name='position[]']"), "Software Engineer");
        enterText(driver, By.xpath("//input[@name='employer[]']"), "Previous Company Ltd");
        enterText(driver, By.xpath("//input[@name='doj[]']"), "10/06/2018");
        enterText(driver, By.xpath("//input[@name='dol[]']"), "14/01/2020");
        
        Thread.sleep(2000);
        
        // C) Teaching Experience - Add Details
      //  driver.findElement(By.xpath("//button[@id='add_more_t_exp']")).click();
        Thread.sleep(2000);
        
        enterText(driver, By.xpath("//input[@name='te_position[]']"), "Lecturer");
        enterText(driver, By.xpath("//input[@name='te_employer[]']"), "ABC Engineering College");
        enterText(driver, By.xpath("//input[@name='te_course[]']"), "Data Structures");
        enterText(driver, By.xpath("//input[@name='te_ug_pg[]']"), "UG");
        enterText(driver, By.xpath("//input[@name='te_no_stu[]']"), "120");
        enterText(driver, By.xpath("//input[@name='te_doj[]']"), "01/07/2017");
        enterText(driver, By.xpath("//input[@name='te_dol[]']"), "31/05/2018");
        
        Thread.sleep(2000);
        
        // D) Research Experience - Add Details
     //   driver.findElement(By.xpath("//button[@id='add_more_r_exp']")).click();
        Thread.sleep(2000);
        
        enterText(driver, By.xpath("//input[@name='r_exp_position[]']"), "Research Associate");
        enterText(driver, By.xpath("//input[@name='r_exp_institute[]']"), "Indian Institute of Science");
        enterText(driver, By.xpath("//input[@name='r_exp_supervisor[]']"), "Dr. Rajesh Kumar");
        enterText(driver, By.xpath("//input[@name='r_exp_doj[]']"), "15/08/2016");
        enterText(driver, By.xpath("//input[@name='r_exp_dol[]']"), "30/06/2017");
        
        Thread.sleep(2000);
        
        // E) Industrial Experience - Add Details
      //  driver.findElement(By.xpath("//button[@id='add_more_ind_exp']")).click();
        Thread.sleep(2000);
        
        enterText(driver, By.xpath("//input[@name='org[]']"), "Infosys Technologies");
        enterText(driver, By.xpath("//input[@name='work[]']"), "Software Developer");
        enterText(driver, By.xpath("//input[@name='ind_doj[]']"), "01/07/2014");
        enterText(driver, By.xpath("//input[@name='ind_dol[]']"), "31/07/2016");
        
        Thread.sleep(2000);
        
        // F) Specialization Areas
        WebElement specializationArea = driver.findElement(By.xpath("//textarea[@name='area_spl']"));
        specializationArea.clear();
        specializationArea.sendKeys("Machine Learning, Data Mining, Artificial Intelligence");
        
        WebElement researchArea = driver.findElement(By.xpath("//textarea[@name='area_rese']"));
        researchArea.clear();
        researchArea.sendKeys("Deep Learning for Medical Image Analysis");
        Thread.sleep(2000);
        
        // G) Experience Declaration------------------->   for radio 
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement teachExpRadio = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='teach_exp' and @value='Yes']")));
        teachExpRadio.click();
        
        Thread.sleep(2000);
        
        // Submit Form
        driver.findElement(By.xpath("//button[@id='submit']")).click();
        Thread.sleep(3000);
        
        System.out.println("Employment Details Test Completed Successfully!");
    }
}
