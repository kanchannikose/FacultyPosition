package facultyTest;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass1 {

    public static String baseUrl = "http://10.206.3.221/test_cleaned_db";
    public static String emailId = "ankita11nikose@gmail.com";
    public static String password = "anki";
    public static WebDriver driver;
   
    @BeforeMethod
   
    public void setUp() throws InterruptedException
    {
    	
              WebDriverManager.chromedriver().setup();
              driver = new ChromeDriver();
     
    	
    	/*
    	 WebDriverManager.firefoxdriver().setup();
         driver = new FirefoxDriver();
         
         */
    	
    
              // Configure driver settings
              driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
              driver.manage().window().maximize();
              
              System.out.println("✅ Browser setup completed");
              driver.get(baseUrl);
              
              

              
    }
                
    /*
    @Parameters("browser")
    @BeforeClass
    public void setUp(String br) {
        System.out.println("Starting browser setup...");
        
        if (br.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (br.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else if (br.equals("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Browser not supported: " + br);
        }
        
        
       
      
    }
    */
    /*
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully");
        }
    }

*/

    
    
    public static String captureSceenshot(String fileName) throws IOException
	  {
		  TakesScreenshot ts= (TakesScreenshot) driver;
		  File src=ts.getScreenshotAs(OutputType.FILE);
		  File trg=new File("./screenshots/"+fileName+".png");
		  FileUtils.copyFile(src, trg);
		  
		  System.out.println("screenshot saved successfully");
		  return trg.getAbsolutePath();
		
		
	  }
}





