

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import com.pages.GoogleSearchPage;
import com.pages.OrangeHRMContactPage;

public class AutomationTest {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            //google navi
            driver.get("https://google.com");
            Thread.sleep(3000);
            GoogleSearchPage google = new GoogleSearchPage(driver);
            google.enterSearchText("Orange HRM demo");
            
            google.navigateBack();
            google.navigateForward(); 

            //website
            driver.navigate().to("https://www.orangehrm.com/");
            Thread.sleep(5000);
            OrangeHRMContactPage hrm = new OrangeHRMContactPage(driver);
            hrm.clickContactSales();

            //screenshot submit
            hrm.fillForm("Vikram Rathode", "1234567890", "Fresher", "India", "11 - 50", "rathodeitsolutions.test@test.com");
            System.out.println("Solve Captcha manually now...");
            Thread.sleep(15000); 
            hrm.takeScreenshot("Form_Step_1");

            
            String originalTab = driver.getWindowHandle(); // Save the first tab ID

            //click contact sales
			hrm.clickContactSales(); 

			//switch to the new tab
			for (String windowHandle : driver.getWindowHandles()) {
    			if (!originalTab.contentEquals(windowHandle)) {
        			driver.switchTo().window(windowHandle);
    			}
			}
			//captcha sleep
			System.out.println("PLEASE MANUALLY SOLVE THE CAPTCHA NOW...");
			Thread.sleep(15000); 

			// submit the form
			hrm.submitForm();
			Thread.sleep(3000);
            
            
            //msg with screenshot captcha again
            hrm.enterMessage("Automated Testing Message");
            Thread.sleep(15000);
            hrm.submitForm();
            hrm.takeScreenshot("Form_Step_2");
            //driver.close(); // Closes contact sales 
            driver.switchTo().window(originalTab); //home page

            //verification
            System.out.println("Current URL after closing tab: " + driver.getCurrentUrl());
            System.out.println("Process finished successfully.");

        } finally {
            Thread.sleep(3000);
            driver.quit();
        }
    }
}