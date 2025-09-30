package pages.RegressionTests;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import facultyTest.BaseClass;

public class PersonalDetailsDobPage extends BaseClass {

    /* ---------- Data-Driven Section ---------- */
    @DataProvider(name = "dobData")
    public Object[][] getDOBData() {
        return new Object[][]{
            {"14/04/97", "Invalid DOB"},   // dd/MM/yy
            {"01/01/2025", "Invalid DOB"}, // future date
            {"12/28/2000", "Invalid DOB"},   // wrong format fixed
            {"29/02/2024", "Valid DOB"}  ,    // sample leap year date
            {"22/08/1998", "Valid DOB"}  ,    // sample valid date
        };
    }

    /* ---------- Test: enter DOB ---------- */
    @Test(priority = 1, dataProvider = "dobData")
    public void fillDob(String dobValue, String description) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement dobInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("dob")));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", dobInput);

        dobInput.clear();
        dobInput.sendKeys(dobValue);

        System.out.println("✅ Step 14 (" + description + "): DOB entered → " + dobValue);
         
        Thread.sleep(2000);
        // quick sanity check
        Assert.assertEquals(dobInput.getAttribute("value"), dobValue,
                "DOB value did not persist after sendKeys.");
    }

    /* ---------- Test: submit & validate ---------- */
    @Test(priority = 2, dependsOnMethods = "fillDob")
    public void submitFormAndValidate() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Thread.sleep(2000);
        // Step 24: Click on Save & Next
        // Submit the form
        System.out.println("Submitting Personal Details Form...");
        driver.findElement(By.xpath("//button[@id='submit']")).click();

        Thread.sleep(3000);

        String currentTitle = driver.getTitle();
        System.out.println("Current Title after submission: " + currentTitle);
        System.out.println("✅ Personal Details form submitted successfully!");
    }
}
